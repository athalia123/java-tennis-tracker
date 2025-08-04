package ui;

import model.*;
import persistence.*;
import exceptions.*;

import javax.swing.*;
import javax.swing.border.MatteBorder;
import javax.swing.table.DefaultTableModel;

import java.awt.*;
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


    // EFFECT: initializes a record match GUI
    public RecordMatchGUI(Match match) {
        super();
        setLayout(new BoxLayout(this, BoxLayout.PAGE_AXIS));        
        this.match = match;
        game = match.getGameInstance();
        p1Name = match.getPlayer1();
        p2Name = match.getPlayer2();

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

        
        String[] colNames = {"player", "score", "points"};
        Object[][] data = {
            {p1Name, match.getP1GameScore(), game.getPlayerPoints(p1Name)}, 
            {p2Name, match.getP2GameScore(), game.getPlayerPoints(p2Name)}
        };

        DefaultTableModel tableModel = new DefaultTableModel(data, colNames) {   
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        JTable table = new JTable(tableModel);

        String server = game.getServer().getName();

        // tableContainer.add(new JScrollPane(table));
        tableContainer.add(table);
        tableContainer.add(new JLabel(server));

        add(tableContainer);
    }

}
