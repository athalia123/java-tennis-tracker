package ui;

import model.*;
import persistence.*;
import exceptions.*;


import javax.swing.*;
import javax.swing.border.MatteBorder;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class MainPageGUI extends JPanel implements ActionListener {
	private JLabel title;
    private JPanel titleContainer;
    private JPanel buttonPanel;
    private JPanel radioPanel;
    private static final MatteBorder blackBorder = BorderFactory.createMatteBorder(1,1,1,1,
                                                          Color.BLACK);
    private Matches matches;
    private static final Component emptySpace = Box.createVerticalGlue();
    
    public MainPageGUI(Matches matches) {
        this.matches = matches;
        setLayout(new BoxLayout(this, BoxLayout.PAGE_AXIS));

        // dummy printing
        for (Match m : matches.getMatches()) {
            System.out.println(matches.getMatches().get(0).getPlayer2());    
        }
        
        addTitleContainer();
        hButtonPanel();
        // newMatchButton();
        showMatchList();

        
        titleContainer.setMaximumSize(new Dimension(getPreferredSize().width, title.getPreferredSize().height + 3));
        buttonPanel.setMinimumSize(new Dimension(getPreferredSize().width, 40));
        // radioPanel.setMinimumSize(new Dimension(getPreferredSize().width, radioPanel.getPreferredSize().height));
        add(emptySpace);
        blackBorders();
    }

    // MODIFIES: this
    // EFFECT: give the following containers a visible black border
    private void blackBorders() {
        title.setBorder(blackBorder);
        titleContainer.setBorder(blackBorder);
        buttonPanel.setBorder(blackBorder);
        radioPanel.setBorder(blackBorder);
    }   

    // MODIFIES: this
    // EFFECT: updates to newest matches
    public void updateMatches(Matches matches) {
        this.matches = matches;
        System.out.println("match updates");
    }


    // ACTUAL PANEL CONTENT

    // MODIFIES: this
    // EFFECT: make a title container with the title label inside, adds it to this panel
    private void addTitleContainer() {
        titleContainer = new JPanel();
        title = new JLabel("Tennis Matches");
        title.setFont(new Font("Arial", Font.BOLD, 24));
        titleContainer.add(title, BorderLayout.CENTER);
        add(titleContainer, BorderLayout.NORTH);
    }

    // EFFECT: a horizontal panel for creating a new match and selected a filter for matches displayed
    private void hButtonPanel() {
        buttonPanel = new JPanel();
        buttonPanel.setLayout(new BoxLayout(buttonPanel, BoxLayout.LINE_AXIS));

        JButton button = newMatchButton();
        buttonPanel.add(button);
        buttonPanel.add(Box.createHorizontalStrut(30));

        button  = new JButton("another button");
        buttonPanel.add(button);
        
        add(buttonPanel);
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
        // Put the radio buttons in a column in a panel
        radioPanel = new JPanel();
        radioPanel.setLayout(new BoxLayout(radioPanel, BoxLayout.Y_AXIS));
        
        for (Match m : matches.getMatches()) {
            String radioString = "1. " + m.getPlayer1();
            matchButton = new JRadioButton(radioString);  
            radioPanel.add(matchButton);
            radioPanel.add(new JLabel( m.getPlayer1() + " WORKS"));      
        }
        
        matchButton = new JRadioButton("FIRST match");
        matchButton.setActionCommand("match");
        matchButton.setSelected(true);

        // ButtonGroup group = new ButtonGroup();
        // group.add(matchButton);

        matchButton.addActionListener(this); 
    
        radioPanel.add(matchButton);
        radioPanel.add(new JLabel("AB"));
        radioPanel.add(new JLabel("XX"));
        radioPanel.add(new JLabel("RPS"));
        radioPanel.add(new JLabel("RPS"));

        // matchButton.setBorder(blackBorder);

        add(radioPanel, BorderLayout.CENTER);
        // radioPanel.setPreferredSize(new Dimension(buttonPanel.getSize().width, ));
        radioPanel.setMinimumSize(new Dimension(200, 200));
    
    }

    /** Listens to buttons in this panel */
    // EFFECT: listens for an action;
    //          create the new match GUI if command is "create new match",
    //          otherwise filter matches displayed depending on the filter selected 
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
        } else {
            JRadioButton source = (JRadioButton) e.getSource();
            if (source.isSelected()) {
                System.out.println(e.getActionCommand() + " Clicked");
            } else {
                System.out.println("meh" + " Clicked");
            }
        }
    }

    // EFFECT: resets the radioPanel to show the new matches
    private void resetMatchList() {
        remove(radioPanel);
        remove(emptySpace);

        showMatchList();
        add(emptySpace);

        revalidate();
        repaint();
        blackBorders();
    }

}
