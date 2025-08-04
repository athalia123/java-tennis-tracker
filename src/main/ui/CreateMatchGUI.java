package ui;

import model.*;
import exceptions.*;

import javax.swing.*;
import javax.swing.text.NumberFormatter;

import java.text.NumberFormat;

public class CreateMatchGUI extends JPanel  {
    JPanel input;
    JTextField p1Field;
    JTextField p2Field;
    ButtonGroup matchTypeOption;
    JComboBox<Integer> games;
    JFormattedTextField maxAdsField;
    ButtonGroup maxAdsOption;

    Matches matches;
    
    // MODIFIES: this
    // EFFECT: GUI for creating a new match and adding it to matches
    //         throws CancelledActionException if Cancel option was selected
    public CreateMatchGUI(Matches matches) throws CancelledActionException {
        super();
        setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));
        this.matches = matches;

        p1Field = new JTextField(15);
        p2Field = new JTextField(15);
        JPanel matchTypePanel = matchTypeRadio();
        games = createGameOptions();
        JPanel maxAdsPanel = maxAdsRadio();
        
        // add(new JLabel("Create a new match! (Please fill in all values)"));
        addInputRow("p1", p1Field);
        addInputRow("p2", p2Field);
        addInputRow("match type", matchTypePanel);
        addInputRow("number of games", games);
        addInputRow("max Advantages", maxAdsPanel);
        
        int result = JOptionPane.showConfirmDialog(null, 
                this, 
                "Create a new match!", 
                JOptionPane.OK_CANCEL_OPTION);

        if (result == JOptionPane.OK_OPTION) {
            createMatchAction();
            
        } else {
            throw new CancelledActionException();
        }
    }

    // EFFECT: create a new match from the field input values
    private void createMatchAction() {
        String p1 = p1Field.getText();
        String p2 = p2Field.getText();
        String matchType = matchTypeOption.getSelection().getActionCommand();
        int gamesValue = (Integer) games.getSelectedItem();
        int maxAd = selectedMaxAd(maxAdsOption.getSelection().getActionCommand());

        System.out.println("player 1: " + p1);
        System.out.println("player 2: " + p2);
        System.out.println("match type: " + matchType);
        System.out.println("games: " + gamesValue);
        System.out.println("max Advantages: " + maxAd);

        // save fields to a new match, and add it to matches
        Match match = new Match(p1Field.getText(), p2Field.getText(), matchType);
        match.setGames(gamesValue);
        match.setMaxAdvantages(maxAd);
        matches.addNewMatch(match);
    }


    // EFFECT: if free was selected, return value in maxAds text field
    //         if infinite was selected, return 1000
    //         if sudden death was selected, return 0
    private int selectedMaxAd(String radioSelection) {
        if (radioSelection.equals("free")) {
            return (Integer) maxAdsField.getValue();
        } else if (radioSelection.equals("infinite")) {
            return 1000;
        } else {
            return 0;
        }

    }

    // MODIFIES: this
    // EFFECT: create a panel to select maximum allowed advantages
    private JPanel maxAdsRadio() {
        JPanel panel = new JPanel();
        maxAdsOption = new ButtonGroup();

        maxAdsField = createMaxAdsField();
        maxAdsField.setValue(1);
        maxAdsField.setColumns(10);

        JRadioButton free = new JRadioButton("");
        free.setActionCommand("free");
        free.setSelected(true);
        JRadioButton infinite = new JRadioButton("∞");
        infinite.setActionCommand("infinite");
        JRadioButton suddenDeath = new JRadioButton("sudden death");
        suddenDeath.setActionCommand("sudden death");

        maxAdsOption.add(free);
        maxAdsOption.add(infinite);
        maxAdsOption.add(suddenDeath);

        panel.add(free);
        panel.add(maxAdsField);
        panel.add(infinite);
        panel.add(suddenDeath);


        return panel;
    }

    // EFFECT: return maxAds integer input field
    private JFormattedTextField createMaxAdsField() {
        NumberFormat format = NumberFormat.getInstance();
        NumberFormatter formatter = new NumberFormatter(format);
        formatter.setValueClass(Integer.class);
        formatter.setMinimum(1);
        formatter.setMaximum(Integer.MAX_VALUE);
        formatter.setAllowsInvalid(true);
        return new JFormattedTextField(formatter);
    }

    // EFFECT: create a combo box to select number of games
    private JComboBox<Integer> createGameOptions() {
        Integer[] numbers = {1, 2, 3, 4, 5, 6, 7, 8};
        
        return new JComboBox<>(numbers);
    }

    // MODIFIES: this
    // EFFECT: make radio panel of match type options, return the panel object
    private JPanel matchTypeRadio() {
        JPanel panel = new JPanel();
        matchTypeOption = new ButtonGroup();

        JRadioButton singles = new JRadioButton("singles");
        singles.setActionCommand("singles");
        singles.setSelected(true);    
        JRadioButton doubles = new JRadioButton("doubles");
        doubles.setActionCommand("doubles");

        matchTypeOption.add(singles);
        matchTypeOption.add(doubles);

        panel.add(singles);
        panel.add(doubles);
        
        return panel;
    }
   
    // MODIFIES: this
    // EFFECT: create a new panel with given lable and input component, then add it to this GUI panel
    private void addInputRow(String label, JComponent component) {
        input = new JPanel();
        input.add(new JLabel(label + ":"));
        input.add(component);
        add(input);
    }

}
