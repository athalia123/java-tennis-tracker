package ui;

import model.*;
import persistence.*;
import exceptions.*;

import javax.swing.*;
import javax.swing.border.MatteBorder;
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


    // EFFECT: initializes a record match GUI
    public RecordMatchGUI(Match match) {
        super();
        setLayout(new BoxLayout(this, BoxLayout.PAGE_AXIS));        
        this.match = match;

        addTitleContainer();
        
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
}
