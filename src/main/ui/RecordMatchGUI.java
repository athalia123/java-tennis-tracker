package ui;

import model.*;
import persistence.*;
import exceptions.*;

import javax.swing.*;
import javax.swing.border.MatteBorder;
import javax.swing.table.DefaultTableModel;
// import javax.swing.table.TableColumn;
// import javax.swing.table.TableColumnModel;

import java.awt.*;
import java.awt.image.BufferedImage;
// import java.awt.font.TextAttribute;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
// import java.util.Map;

// GUI for recording a match
public class RecordMatchGUI extends JPanel implements ActionListener {
    private Match match;
    private JPanel titleContainer;
    private JLabel title;
    private JPanel tableContainer;
    private JPanel chooseWinnerPanel;
    private ButtonGroup chooseWinnerOptions;
    private JPanel recordStatsPanel;
    private ButtonGroup serveStatsOptions;
    private JCheckBox aceCheckBox;
    private JPanel buttonPanelBottom;
    private JButton buttonNextPoint;
    private JButton buttonExit;

    private final MatteBorder blackBorder = BorderFactory.createMatteBorder(1,1,1,1,
                                                          Color.BLACK);
    private final Component emptySpace = Box.createVerticalGlue();
    private Game game;
    private String p1Name;
    private String p2Name;
    private ImageIcon tennisBallIcon;
    private TennisAppGUI parentFrame;
    private String selectedWinner;


    // EFFECT: initializes a record match GUI
    public RecordMatchGUI(Match match, TennisAppGUI parent) {
        super();
        setLayout(new BoxLayout(this, BoxLayout.PAGE_AXIS));        
        this.match = match;
        this.parentFrame = parent;
        game = match.getGameInstance();
        p1Name = match.getPlayer1();
        // selectedWinner = p1Name;
        p2Name = match.getPlayer2();
        tennisBallIcon = tennisBallImageIcon();

        addTitleContainer();
        displayMatchState();
        chooseWinner();
        recordStats();
        horizontalButtonPanelBottom();

        titleContainer.setMaximumSize(new Dimension(getMaximumSize().width, title.getMinimumSize().height + 3));
        chooseWinnerPanel.setMaximumSize(new Dimension(getMaximumSize().width, 
                chooseWinnerPanel.getMinimumSize().height + 1));
        add(emptySpace);
        blackBorders();
    }

     // MODIFIES: this
    // EFFECT: give the following containers a visible black border
    private void blackBorders() {
        titleContainer.setBorder(blackBorder);
        tableContainer.setBorder(blackBorder);
        chooseWinnerPanel.setBorder(blackBorder);
        buttonPanelBottom.setBorder(blackBorder);
    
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
        tableContainer = new JPanel();
        tableContainer.setLayout(new BoxLayout(tableContainer, BoxLayout.PAGE_AXIS));

        String[] colNames = {"serving", "player", "score", "points"};
        Object[][] data = matchData(game.isServer(p1Name));
        
        DefaultTableModel tableModel = new DefaultTableModel(data, colNames) {   
            //  Returning the Class of each column will allow different
            //  renderers to be used based on Class
            public Class getColumnClass(int column) {
                return getValueAt(0, column).getClass();
            }

            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        JTable table = new JTable(tableModel);
        table.setOpaque(false);
        // change column width
        // TableColumnModel columnModel = table.getColumnModel();
        // TableColumn column = columnModel.getColumn(0);
        // column.setPreferredWidth(20);


        // tableContainer.add(new JScrollPane(table));
        tableContainer.add(table);

        add(tableContainer);
    }

    // MODIFIES: this
    // EFFECT: display radio panel to choose a winner
    private void chooseWinner() {
        chooseWinnerPanel = new JPanel();
        JPanel innerPanel = new JPanel();
        innerPanel.setLayout(new BoxLayout(innerPanel, BoxLayout.PAGE_AXIS));

        JRadioButton p1Win = new JRadioButton(p1Name);
        p1Win.setActionCommand(p1Name);
        // p1Win.setSelected(true);
        JRadioButton p2Win = new JRadioButton(p2Name);
        p2Win.setActionCommand(p2Name);
        
        p1Win.addActionListener(this);
        p2Win.addActionListener(this);

        chooseWinnerOptions = new ButtonGroup();
        chooseWinnerOptions.add(p1Win);
        chooseWinnerOptions.add(p2Win);

        innerPanel.add(new JLabel("Select point winner: "));
        innerPanel.add(p1Win);
        innerPanel.add(p2Win);
        chooseWinnerPanel.add(innerPanel, BorderLayout.CENTER);
        add(chooseWinnerPanel);
    }

    // MODIFIES: this
    // EFFECT: display panel to record statistics for the point
    private void recordStats() {
        recordStatsPanel = new JPanel();
        JPanel innerPanel = new JPanel();
        innerPanel.setLayout(new BoxLayout(innerPanel, BoxLayout.PAGE_AXIS));        

        JLabel text = new JLabel("Select events to record: ");
        aceCheckBox = new JCheckBox("Ace");

        JRadioButton serve1st = new JRadioButton("1st serve in");
        serve1st.setActionCommand(Statistics.SERVE_1ST_IN);
        serve1st.setSelected(true);
        JRadioButton serve2nd = new JRadioButton("2nd serve in");
        serve2nd.setActionCommand(Statistics.SERVE_2ND_IN);
        JRadioButton doubleFault = new JRadioButton("double fault");
        doubleFault.setActionCommand(Statistics.DOUBLE_FAULT);

        serveStatsOptions = new ButtonGroup();
        serveStatsOptions.add(serve1st);
        serveStatsOptions.add(serve2nd);
        serveStatsOptions.add(doubleFault);

        innerPanel.add(text);
        innerPanel.add(aceCheckBox);
        innerPanel.add(serve1st);
        innerPanel.add(serve2nd);
        innerPanel.add(doubleFault);

        recordStatsPanel.add(innerPanel, BorderLayout.CENTER);
        add(recordStatsPanel);
    }

    // EFFECT: create a horizontal button panel for buttons to go to next point or exit
    private void horizontalButtonPanelBottom() {
        buttonPanelBottom = new JPanel();
        JPanel innerPanel = new JPanel();
        buttonPanelBottom.setLayout(new BoxLayout(buttonPanelBottom, BoxLayout.LINE_AXIS));

        JButton button = nextPointButton();
        innerPanel.add(button, BorderLayout.CENTER);
        innerPanel.add(Box.createHorizontalStrut(20));
        
        button = exitButton();
        innerPanel.add(button, BorderLayout.CENTER);
        // innerPanel.add(Box.createHorizontalStrut(20));
        
        buttonPanelBottom.add(innerPanel);
        add(buttonPanelBottom);
    }

    // MODIFIES: this
    // EFFECT: create next point button
    private JButton nextPointButton() {
        buttonNextPoint = new JButton("Confirm, next point");
        JButton button = buttonNextPoint;
        button.addActionListener(this);
        button.setEnabled(false);
        return button;

    }

    // MODIFIES: this
    // EFFECT: create an exit button
    private JButton exitButton() {
        buttonExit = new JButton("Exit record match");
        JButton button = buttonExit;
        button.setActionCommand("exit record match");
        button.addActionListener(this);
        return button;
    }

    // EFFECT: listens for an action
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() instanceof JRadioButton) {
            selectedWinner = chooseWinnerOptions.getSelection().getActionCommand();
            buttonNextPoint.setActionCommand(selectedWinner);
            buttonNextPoint.setEnabled(true);
        } else {
            System.out.println("next point");
            if (e.getActionCommand().equals("exit record match")) {
                parentFrame.nextPoint(match, true);
            } else {
                setWinner(selectedWinner);
                parentFrame.nextPoint(match, false);
            }
        }
    }

    // MODIFIES: this
    // EFFECT: set the winner for the point, and all appropriate actions to Match and Game depending on outcome
    private void setWinner(String winner) {
        if (game.isServer(winner)) {
            game.serverWin();
            addServeStats(winner, true);
        } else {
            game.receiverWin();
            String loser;
            if (winner.equals(p1Name)) {
                loser = p2Name;
            } else {
                loser = p1Name;
            }
            addServeStats(loser, false);
        }


        if (game.getWinner() != null) {
            System.out.println(winner + " won the game");
            match.updateGameScore();
            game.resetToNewGame();
        } else {
            System.out.println(p1Name + ": " + game.getPlayerPoints(p1Name));
            System.out.println(p2Name + ": " + game.getPlayerPoints(p2Name));
        }

    }

    // MODIFIES: this
    // EFFECT: adds the new statistics to the player statistcs
    private void addServeStats(String server, boolean won) {
        boolean ace = false;
        if (aceCheckBox.isSelected()) {
            ace = true;
        }
        String serve = serveStatsOptions.getSelection().getActionCommand();

        System.out.println("ace was " + ace);
        System.out.println("serve was " + serve);
        System.out.println("server " + server + " won (" + won + ")");

        if (server.equals(p1Name)) {
            match.getP1Statistics().addServeStats(ace, serve, won);
        } else {
            match.getP2Statistics().addServeStats(ace, serve, won);
        }
    }

    // EFFECT: returns match data depending on if player 1 is serving
    private Object[][] matchData(boolean p1Server) {
        ImageIcon empty = new ImageIcon(createEmptyImage(16, 16));
        String p1Points = String.valueOf(game.getPlayerPoints(p1Name));
        String p2Points = String.valueOf(game.getPlayerPoints(p2Name));
        
        if (game.getAdvantage() != null) {
            String advantage = game.getAdvantage().getName();
            if (advantage.equals(p1Name)) {
                p1Points = "Ad";
            } else {
                p2Points = "Ad";
            }
        }
        
        if (p1Server) {
            Object[][] data = {
                {tennisBallIcon, p1Name, match.getP1GameScore(), p1Points}, 
                {empty, p2Name, match.getP2GameScore(), p2Points}};
            return data;
        } else {
            Object[][] data = {
                {empty, p1Name, match.getP1GameScore(), p1Points}, 
                {tennisBallIcon, p2Name, match.getP2GameScore(), p2Points}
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
