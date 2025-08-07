package ui;

import model.*;

import javax.swing.*;
import java.awt.*;
import javax.swing.table.DefaultTableModel;

public class SeeStatisticsGUI extends JPanel {
    Match match;
    JPanel titleContainer;
    JPanel tableContainer;
    String p1Name;
    String p2Name;
    Statistics p1Stats;
    Statistics p2Stats;
    int p1Score;
    int p2Score;


    public SeeStatisticsGUI(Match match) {
        super();
        setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));

        this.match = match;
        p1Name = match.getPlayer1();
        p2Name = match.getPlayer2();
        p1Score = match.getP1GameScore();
        p2Score = match.getP2GameScore();
        p1Stats = match.getP1Statistics();
        p2Stats = match.getP2Statistics();

        displayTitle();
        displayStats();

    
        JOptionPane.showMessageDialog(null, 
                this, 
                "Selected Match Statistics", 
                JOptionPane.PLAIN_MESSAGE);
    }

    // EFFECT: create title label, add title container
    private void displayTitle() {
        titleContainer = new JPanel();
        titleContainer.add(new JLabel("Match Statistics"));
        add(titleContainer);
    }

    // EFFECT: create table to display statistics
    private void displayStats() {
        tableContainer = new JPanel();
        tableContainer.setLayout(new BoxLayout(tableContainer, BoxLayout.Y_AXIS));

        String[] colNames = {"serving"};
        Object[][] data = {{"hello"}, {"working"}};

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
        
        // tableContainer.setLayout(new BorderLayout()); // Use a layout manager
        tableContainer.add(table.getTableHeader(), BorderLayout.PAGE_START);
        tableContainer.add(table, BorderLayout.CENTER);


        add(tableContainer);
    }

    
}
