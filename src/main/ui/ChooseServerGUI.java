package ui;

import model.*;
import exceptions.*;

import javax.swing.*;

public class ChooseServerGUI extends JPanel {
    Match match;
    ButtonGroup chooseServerOption;

    // EFFECT: initializes the choose server GUI
    public ChooseServerGUI(Match match) throws CancelledActionException {
        super();
        setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));
        this.match = match;

        JLabel title = new JLabel("Start a new match by choosing a initial server");
        add(title);

        chooseServerRadio();

        int result = JOptionPane.showConfirmDialog(null, 
                this, 
                "Choose a server!", 
                JOptionPane.OK_CANCEL_OPTION);

        if (result == JOptionPane.OK_OPTION) {
            System.out.println("Server chosen");
            int server = Integer.parseInt(chooseServerOption.getSelection().getActionCommand());
            System.out.println("Server " + server + " chosen");
            match.newGame(server);
        } else {
            throw new CancelledActionException();
        }
    }

    // MODIFIES: this
    // EFFECT: choose server radio buttons
    private void chooseServerRadio() {
        JRadioButton p1Button = new JRadioButton(match.getPlayer1());
        p1Button.setActionCommand("1");
        p1Button.setSelected(true);
        JRadioButton p2Button = new JRadioButton(match.getPlayer2());
        p2Button.setActionCommand("2");

        add(p1Button);
        add(p2Button);

        chooseServerOption = new ButtonGroup();
        chooseServerOption.add(p1Button);
        chooseServerOption.add(p2Button);
    }
}
