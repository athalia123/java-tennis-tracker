package ui;

import model.*;
import persistence.*;
import exceptions.*;

import javax.swing.*;
import javax.swing.border.MatteBorder;
import javax.swing.table.DefaultTableModel;

import java.awt.*;
import java.awt.image.BufferedImage;
import java.awt.font.TextAttribute;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Map;

// GUI for recording a match
public class RecordMatchGUI extends JPanel {
    private Match match;
    private JPanel titleContainer;
    private JLabel title;

    private final MatteBorder blackBorder = BorderFactory.createMatteBorder(1,1,1,1,
                                                          Color.BLACK);
    private final Component emptySpace = Box.createVerticalGlue();
    private Game game;
    private String p1Name;
    private String p2Name;
    private ImageIcon tennisBallIcon;


    // EFFECT: initializes a record match GUI
    public RecordMatchGUI(Match match) {
        super();
        setLayout(new BoxLayout(this, BoxLayout.PAGE_AXIS));        
        this.match = match;
        game = match.getGameInstance();
        p1Name = match.getPlayer1();
        p2Name = match.getPlayer2();
        tennisBallIcon = tennisBallImageIcon();

        addTitleContainer();
        displayMatchState();

        titleContainer.setMaximumSize(new Dimension(getMaximumSize().width, title.getMinimumSize().height + 3));
        add(emptySpace);
        blackBorders();
    }

     // MODIFIES: this
    // EFFECT: give the following containers a visible black border
    private void blackBorders() {
        titleContainer.setBorder(blackBorder);
    }

    // MODIFIES: this
    // EFFECT: make a title container with the title label inside, adds it to this panel
    private void addTitleContainer() {
        titleContainer = new JPanel();
        title = new JLabel("Record Match");
        title.setFont(new Font("Arial", Font.BOLD, 20));
        titleContainer.add(title, BorderLayout.CENTER);
        add(titleContainer, BorderLayout.CENTER);
    }

    // MODIFIES: this
    // EFFECT: display table showing current match state
    private void displayMatchState() {
        JPanel tableContainer = new JPanel();
        tableContainer.setLayout(new BoxLayout(tableContainer, BoxLayout.PAGE_AXIS));

        String[] colNames = {"serving", "player", "score", "points"};
        Object[][] data = matchData(game.isServer(p1Name));
        
        DefaultTableModel tableModel = new DefaultTableModel(data, colNames) {   
            //  Returning the Class of each column will allow different
            //  renderers to be used based on Class
            public Class getColumnClass(int column)
            {
                return getValueAt(0, column).getClass();
            }

            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        JTable table = new JTable(tableModel);
        table.setOpaque(false);

        // tableContainer.add(new JScrollPane(table));
        tableContainer.add(table);

        add(tableContainer);
    }

    // EFFECT: returns match data depending on if player 1 is serving
    private Object[][] matchData(boolean p1Server) {
        ImageIcon empty = new ImageIcon(createEmptyImage(16, 16));
        
        if (p1Server) {
            Object[][] data = {
                {tennisBallIcon, p1Name, match.getP1GameScore(), game.getPlayerPoints(p1Name)}, 
                {empty, p2Name, match.getP2GameScore(), game.getPlayerPoints(p2Name)}
            };
            return data;
        } else {
            Object[][] data = {
                {empty, p1Name, match.getP1GameScore(), game.getPlayerPoints(p1Name)}, 
                {tennisBallIcon, p2Name, match.getP2GameScore(), game.getPlayerPoints(p2Name)}
            };
            return data;
        }
        
    }

    // EFFECT: create empty image
    public BufferedImage createEmptyImage(int width, int height) {
        // Create a BufferedImage with the specified width, height, and image type.
        // BufferedImage.TYPE_INT_ARGB supports transparency.
        BufferedImage emptyImage = new BufferedImage(width, height, BufferedImage.TYPE_INT_ARGB);
        return emptyImage;
    }

    // EFFECT: initialize a small tennis ball image icon
    private ImageIcon tennisBallImageIcon() {
        ImageIcon originalIcon = new ImageIcon("./images/tennis-ball.png");
        Image image = originalIcon.getImage(); // Get the image from the icon
        Image scaledImage = image.getScaledInstance(16, 16, Image.SCALE_SMOOTH); // Scale to 16x16 pixels
        return new ImageIcon(scaledImage); // Create a new ImageIcon with the scaled image
    }
}
