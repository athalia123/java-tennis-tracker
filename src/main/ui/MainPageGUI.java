package ui;

import model.Matches;
// import model.Match;
import persistence.*;
// import exceptions.IllegalInputException;


import javax.swing.*;
import javax.swing.border.MatteBorder;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class MainPageGUI extends JPanel implements ActionListener {
	private JLabel title;
    private JPanel titleContainer;
    private JPanel buttonPanel;
    private static final MatteBorder blackBorder = BorderFactory.createMatteBorder(1,1,1,1,
                                                          Color.BLACK);
    private Matches matches;
    
    public MainPageGUI(Matches matches) {
        this.matches = matches;
        setLayout(new BoxLayout(this, BoxLayout.PAGE_AXIS));

        addTitleContainer();
        hButtonPanel();
        newMatchButton();
        showMatchList();

        // buttonPanel.setMaximumSize(new Dimension(getPreferredSize().width, 40));
        titleContainer.setMaximumSize(new Dimension(getPreferredSize().width, title.getPreferredSize().height + 3));
        add(Box.createVerticalGlue());
        // blackBorders();
    }

    // MODIFIES: this
    // EFFECT: give the following containers a visible black border
    private void blackBorders() {
        title.setBorder(blackBorder);
        titleContainer.setBorder(blackBorder);
        buttonPanel.setBorder(blackBorder);
    }   

    // MODIFIES: this
    // EFFECT: updates to newest matches
    public void updateMatches(Matches matches) {
        this.matches = matches;
    }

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
        buttonPanel.setLayout(new BoxLayout(buttonPanel, BoxLayout.X_AXIS));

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
        newMatchButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
                System.out.println("new match button clicked");
                new CreateMatchGUI(matches);
			}
		});

        return newMatchButton;
    }

    // EFFECT: show list of matches with radio buttons for each match
    private void showMatchList() {

        JRadioButton matchButton = new JRadioButton("FIRST match");        
        matchButton.setActionCommand("match");
        matchButton.setSelected(true);

        // ButtonGroup group = new ButtonGroup();
        // group.add(matchButton);

        matchButton.addActionListener(this);

        //Put the radio buttons in a column in a panel.
        JPanel radioPanel = new JPanel(new GridLayout(0, 1));
        radioPanel.add(matchButton);

        add(radioPanel, BorderLayout.NORTH);
    }

    /** Listens to buttons in this panel */
    // listens for the filter, then changes the matches displayed
    public void actionPerformed(ActionEvent e) {
        JRadioButton source = (JRadioButton) e.getSource();
        if (source.isSelected()) {
            System.out.println(e.getActionCommand() + " Clicked");
        } else {
            System.out.println("meh" + " Clicked");
        }
        
    }

}
