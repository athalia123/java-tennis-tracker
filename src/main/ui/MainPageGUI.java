package ui;

import model.*;
import exceptions.*;

import javax.swing.*;
import javax.swing.border.MatteBorder;
import java.awt.*;
import java.awt.font.TextAttribute;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Map;

public class MainPageGUI extends JPanel implements ActionListener {
    private JLabel title;
    private JPanel titleContainer;
    private JPanel buttonPanelTop;
    private final String[] options 
    = {"display all","display finished", "display ongoing", "display singles", "display doubles"};
    private String chosenFilter;
    private String selectedMatch;
    private JPanel radioPanel;
    private JPanel outerRadioPanel;
    private JRadioButton lastClicked;
    private ImageIcon smallIcon;
    private ButtonGroup matchListButtons;
    private JPanel buttonPanelBottom;
    private JButton buttonSeeStats;
    private JButton buttonRecordMatch;
    private JButton buttonRemoveMatch;
    private final MatteBorder blackBorder = BorderFactory.createMatteBorder(1,1,1,1,
                                                          Color.BLACK);
    private Matches matches;
    private final Component emptySpace = Box.createVerticalGlue();
    private TennisAppGUI parentFrame;
    
    // EFFECT: initialize the GUI for the main page with given matches, and parent frame
    public MainPageGUI(Matches matches, TennisAppGUI parentFrame) {
        this.matches = matches;
        this.parentFrame = parentFrame;
        // options = {"display all","display finished", "display ongoing", "display singles", "display doubles"};
        chosenFilter = options[0];
        setLayout(new BoxLayout(this, BoxLayout.PAGE_AXIS));

        // // !!! dummy printing
        // for (Match m : matches.getMatches()) {
        //     System.out.println(matches.getMatches().get(0).getPlayer2());    
        // }
        
        addTitleContainer();
        horizontalButtonPanelTop();
        showMatchList();
        horizontalButtonPanelBottom();
        
        titleContainer.setMaximumSize(new Dimension(getMaximumSize().width, title.getMinimumSize().height + 3));
        buttonPanelTop.setMaximumSize(new Dimension(getMaximumSize().width, 40));
        outerRadioPanel.setMaximumSize(new Dimension(getMaximumSize().width, radioPanel.getSize().height));
        add(emptySpace);
        blackBorders();
        displayInstructions();
    }

    // MODIFIES: this
    // EFFECT: give the following containers a visible black border
    private void blackBorders() {
        // title.setBorder(blackBorder);
        titleContainer.setBorder(blackBorder);
        buttonPanelTop.setBorder(blackBorder);
        radioPanel.setBorder(blackBorder);
        outerRadioPanel.setBorder(blackBorder);
        emptySpace.setBackground(Color.BLACK);
    }   

    // MODIFIES: this
    // EFFECT: updates to newest matches
    public void updateMatches(Matches matches) {
        this.matches = matches;
        System.out.println("match updates");
    }


    // ACTUAL PANEL CONTENT

    // EFFECT: display a panel for instructions to use the application
    private void displayInstructions() {
        JPanel instructions = new JPanel();
        instructions.setLayout(new BoxLayout(instructions, BoxLayout.Y_AXIS));

        instructions.add(new JLabel("Welcome to the tennis match tracker!"));
        instructions.add(new JLabel("Click on a tennis match to see its statistics, record the match or remove it from the list"));
        instructions.add(new JLabel("Matches with the tennis ball icon indicate that it is finished"));

        JOptionPane.showMessageDialog(null, 
                instructions, 
                "Tennis Match Tracker Guide", 
                JOptionPane.PLAIN_MESSAGE);
    }

    // MODIFIES: this
    // EFFECT: make a title container with the title label inside, adds it to this panel
    private void addTitleContainer() {
        titleContainer = new JPanel();
        title = new JLabel("Tennis Matches");
        title.setFont(new Font("Arial", Font.BOLD, 24));
        titleContainer.add(title, BorderLayout.CENTER);
        add(titleContainer, BorderLayout.CENTER);
    }

    // EFFECT: a horizontal panel for creating a new match and selected a filter for matches displayed
    private void horizontalButtonPanelTop() {
        buttonPanelTop = new JPanel();
        JPanel innerPanel = new JPanel();
        buttonPanelTop.setLayout(new BoxLayout(buttonPanelTop, BoxLayout.LINE_AXIS));

        JButton button = newMatchButton();
        innerPanel.add(button, BorderLayout.CENTER);
        innerPanel.add(Box.createHorizontalStrut(30));
        
        
        JComboBox<String> filter = new JComboBox<>(options);
        filter.addActionListener(this);
        innerPanel.add(filter);
        // button  = new JButton("another button");
        // innerPanel.add(button, BorderLayout.CENTER);
        
        buttonPanelTop.add(innerPanel);
        add(buttonPanelTop);
    }

    // EFFECt: button to create a new match
    private JButton newMatchButton() {
        JButton newMatchButton  = new JButton("create new Match");
        newMatchButton.setActionCommand("create new match");
        newMatchButton.addActionListener(this);

        return newMatchButton;
    }

    // EFFECT: show list of matches with radio buttons for each match
    private void showMatchList() {
        JRadioButton matchButton;
        matchListButtons = new ButtonGroup();
        // Put the radio buttons in a column in a panel
        outerRadioPanel = new JPanel();
        radioPanel = new JPanel();
        radioPanel.setLayout(new BoxLayout(radioPanel, BoxLayout.Y_AXIS));

        smallIcon = tennisBallImageIcon();

        Integer counter = 0;
        for (Match m : matches.getMatches()) {
            if (handleFilter(m)) {
                matchButton = createMatchItem(m);
            
                radioPanel.add(matchButton);
                matchButton.setActionCommand(counter.toString());
                // radioPanel.add(new JLabel(m.getPlayer1() + " WORKS"));
                matchListButtons.add(matchButton);
                matchButton.addActionListener(this);
                counter++;
            }
        }

        if (counter == 0) {
            outerRadioPanel.add(new JLabel("NO MATCHES TO DISPLAY"));
        }
        
        outerRadioPanel.add(radioPanel);
        add(outerRadioPanel, BorderLayout.WEST);
        // radioPanel.setPreferredSize(new Dimension(buttonPanel.getSize().width, ));
        // radioPanel.setMinimumSize(new Dimension(200, 200));
    }

    // EFFECT: initialize a small tennis ball image icon
    private ImageIcon tennisBallImageIcon() {
        ImageIcon originalIcon = new ImageIcon("./images/tennis-ball.png");
        Image image = originalIcon.getImage(); // Get the image from the icon
        Image scaledImage = image.getScaledInstance(16, 16, Image.SCALE_SMOOTH); // Scale to 16x16 pixels
        return new ImageIcon(scaledImage); // Create a new ImageIcon with the scaled image
    }

    // EFFECT: return a radio button to represent a match
    private JRadioButton createMatchItem(Match m) {
        String radioString = m.getMatchType() + " | " + m.getPlayer1() + " vs. " + m.getPlayer2();
        radioString = radioString + " (" + m.getP1GameScore() + "-" + m.getP2GameScore() + ")" 
                        + " | first-to-" + m.getGames();
        if (!m.getFinishedStatus()) {
            return new JRadioButton(radioString, smallIcon);  
        } else {
            return new JRadioButton(radioString);
        }
    }

    // EFFECT: create a horizontal button panel for buttons to see statistics and record a match
    private void horizontalButtonPanelBottom() {
        buttonPanelBottom = new JPanel();
        JPanel innerPanel = new JPanel();
        buttonPanelTop.setLayout(new BoxLayout(buttonPanelTop, BoxLayout.LINE_AXIS));

        JButton button = seeStatsButton();
        innerPanel.add(button, BorderLayout.CENTER);
        innerPanel.add(Box.createHorizontalStrut(20));
        
        button = recordMatchButton();
        innerPanel.add(button, BorderLayout.CENTER);
        innerPanel.add(Box.createHorizontalStrut(20));

        button = removeMatchButton();
        innerPanel.add(button, BorderLayout.CENTER);
        
        buttonPanelBottom.add(innerPanel);
        add(buttonPanelBottom);
    }

    // EFFECT: return a button that when clicked shows the match statistics for the selected match
    private JButton seeStatsButton() {
        buttonSeeStats = new JButton("See match statistics");
        JButton button = buttonSeeStats;
        button.addActionListener(this);
        button.setEnabled(false);
        return button;
    }

    // EFFECT: return a button that when clicked goes to a different page to record the match selected
    private JButton recordMatchButton() {
        buttonRecordMatch = new JButton("Record match");
        JButton button = buttonRecordMatch;
        button.addActionListener(this);
        button.setEnabled(false);
        return button;
    }

    // EFFECT: return a button that when clicked removes the match selected
    private JButton removeMatchButton() {
        buttonRemoveMatch = new JButton("Remove Match");
        JButton button = buttonRemoveMatch;
        button.addActionListener(this);
        button.setEnabled(false);
        return button;
    }

    // EFFECT: returns true if chosenFilter is "display all"
    //         return whether match is finished if chosenFilter is "display finished"
    //         returns opposite of whether match is finished if chosenFilter is "display ongoing"
    //         returns whether match is singles if chosenFilter is "display singles"
    //         return whether match is doubles if chosenFilter is "display doubles"
    private boolean handleFilter(Match m) {
        if (checkFilter(0)) {
            return true;
        } else if (checkFilter(1)) {
            return m.getFinishedStatus();
        } else if (checkFilter(2)) {
            return !m.getFinishedStatus();
        } else if (checkFilter(3)) {
            return m.getMatchType().equals("singles");
        } else if (checkFilter(4)) {
            return m.getMatchType().equals("doubles");
        } else {
            return false;
        }
    }

    // EFFECT: returns whether chosenFilter equals to options[index]
    private boolean checkFilter(int index) {
        return chosenFilter.equals(options[index]);
    }

    // EFFECT: listens for an action;
    //          create the new match GUI if command is "create new match",
    //          set the chosenFilter from the selected item if source of the action is a JComboBox
    //          remove the selected match if source of action is a JButton and is buttonRemoveMatch
    //          otherwise do matchSelection actions
    public void actionPerformed(ActionEvent e) {
        if (e.getActionCommand().equals("create new match")) {
            System.out.println("new match button clicked");
            try {
                new CreateMatchGUI(matches);
                // action completed, reset the panels
                resetMatchList();
            } catch (CancelledActionException cae) {
                // don't do anything
            }
        } else if (e.getSource() instanceof JComboBox) {
            JComboBox source = (JComboBox) e.getSource();
            String selection = (String) source.getSelectedItem();
            chosenFilter = selection;
            // if (selection.equals(options[0])) {
            //     System.out.println(selection);
            // } else if (selection.equals(options[1])) {
            //     System.out.println(selection);
            // } else if (selection.equals(options[2])) {
            //     System.out.println(selection);
            // }
            resetMatchList();
        } else if (e.getSource() instanceof JButton && e.getSource() == buttonRemoveMatch) {
            JButton source = (JButton) e.getSource();
            removeMatchAction(e);
            System.out.println(source.getText() + " Clicked");

        } else if (e.getSource() == buttonRecordMatch) {
            int matchIndex = Integer.parseInt(selectedMatch);
            parentFrame.recordMatch(matches.getMatches().get(matchIndex));

        } else if (e.getSource() == buttonSeeStats) {
            int matchIndex = Integer.parseInt(selectedMatch);
            System.out.println("See stats button clicked");
            seeStatistics(matches.getMatches().get(matchIndex));
            

        } else {
            JRadioButton source = (JRadioButton) e.getSource();
            if (source.isSelected()) {
                matchSelectionActions(e, source);
                System.out.println("Match " + selectedMatch + " Clicked");
            }
        }
    }

    // MODIFIES: this
    // EFFECT: convert action command to an integer, set it as selectedMatch, 
    //         remove the match at selectedMatch index in matches, then reset the match list
    private void removeMatchAction(ActionEvent e) {
        int selectedMatch = Integer.parseInt(e.getActionCommand());
        matches.removeMatch(selectedMatch);
        resetMatchList();
    }

    // EFFECT: set a new selectedMatch, enable the recordMatch and removeMatch buttons,
    //         set their action commands to selectedMatch,
    //         change the underline state of the source and last clicked button,
    //         set the source button as the new lastClicked button
    private void matchSelectionActions(ActionEvent e, JRadioButton source) { 
        selectedMatch = e.getActionCommand();
        
        int matchIndex = Integer.parseInt(selectedMatch);
        if (matches.getMatches().get(matchIndex).getFinishedStatus()) {
            buttonRecordMatch.setEnabled(false);
        } else {
            buttonRecordMatch.setEnabled(true);
        }

        buttonSeeStats.setEnabled(true);
        buttonRecordMatch.setActionCommand(selectedMatch);
        buttonRemoveMatch.setEnabled(true);
        buttonRemoveMatch.setActionCommand(selectedMatch);
        toggleButtonUnderline(lastClicked, false);
        toggleButtonUnderline(source, true);
        lastClicked = source;
    }

    // MODIFIES: this
    // EFFECT: adds underline to the selected button, and removes underline from previous selected button
    private void toggleButtonUnderline(JRadioButton button, boolean newState) {
        try {
            Font btnFont = button.getFont();
            Map<TextAttribute, Object> attributes = (Map<TextAttribute, Object>) btnFont.getAttributes();
            if (newState) {
                attributes.put(TextAttribute.UNDERLINE, TextAttribute.UNDERLINE_ON);
            } else {
                attributes.put(TextAttribute.UNDERLINE, null);
            }
            btnFont = btnFont.deriveFont(attributes);
            button.setFont(btnFont);
        } catch (NullPointerException npe) {
            // don't do anything
        }
    }

    // EFFECT: create see statistics pop up page
    private void seeStatistics(Match match) {
        new SeeStatisticsGUI(match);
    }

    // EFFECT: resets the radioPanel to show the new matches, 
    //         by removing it and the panels below it and adding it back to this panel, then repainting
    public void resetMatchList() {
        remove(outerRadioPanel);
        remove(buttonPanelBottom);
        remove(emptySpace);

        showMatchList();
        horizontalButtonPanelBottom();
        add(emptySpace);
        outerRadioPanel.setMaximumSize(new Dimension(getMaximumSize().width, radioPanel.getSize().height));

        revalidate();
        repaint();
        blackBorders();
    }

}
