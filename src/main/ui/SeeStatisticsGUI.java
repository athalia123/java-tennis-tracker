package ui;

import model.*;

import javax.swing.*;
import java.awt.*;

import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableColumn;

import java.util.Map;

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

    // EFFECT: initialize the see statistics GUI with all the elements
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

    // MODIFIES: this
    // EFFECT: create title label, add title container
    private void displayTitle() {
        titleContainer = new JPanel();
        titleContainer.add(new JLabel("Match Statistics"));
        add(titleContainer);
    }

    // MODIFIES: this
    // EFFECT: create table to display statistics
    private void displayStats() {
        tableContainer = new JPanel();
        tableContainer.setLayout(new BoxLayout(tableContainer, BoxLayout.Y_AXIS));

        String gameScore = "(" + p1Score + "-" + p2Score + ")";

        String[] colNames = {p1Name, gameScore, p2Name};
        Object[][] data = tableData();
        JTable table = generateTable(data, colNames);
        
        tableContainer.add(table.getTableHeader(), BorderLayout.PAGE_START);
        tableContainer.add(table, BorderLayout.CENTER);

        add(tableContainer);
    }

    // EFFECT: return Jtable with data
    private JTable generateTable(Object[][] data, String[] colNames) {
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
        DefaultTableCellRenderer centerRenderer = new DefaultTableCellRenderer();
        centerRenderer.setHorizontalAlignment(JLabel.CENTER);
        JTable table = new JTable(tableModel);
        table.setOpaque(false);
        table.setDefaultRenderer(String.class, centerRenderer); 
        table.setDefaultRenderer(Integer.class, centerRenderer); 

        TableColumn nameColumn = table.getColumnModel().getColumn(1);
        nameColumn.setPreferredWidth(100);

        return table;
    }

    // EFFECT: generate String array version of player statistics to display on table
    private Object[] playerStats(Map<String, Integer> statsMap) {
        int aces = statsMap.get(Statistics.ACE);
        int doubleFaults = statsMap.get(Statistics.DOUBLE_FAULT);
        int serve1st = statsMap.get(Statistics.SERVE_1ST_WON);
        int serve2nd = statsMap.get(Statistics.SERVE_2ND_WON);

        Object[] statList = {aces, doubleFaults, serve1st, serve2nd};
        return statList;
    }

    // EFFECT: generate table data
    private Object[][] tableData() {
        Object[] p1StatList = playerStats(p1Stats.generateStats());
        Object[] p2StatList = playerStats(p2Stats.generateStats());
        Object[] statLabels = {"Aces", "Double Faults", "1st Serve Wins%", "2nd Serve Wins%"};

        Object[][] data = new Object[4][3];
        
        for (int i = 0; i < 4; i++) {
            Object[] row = {p1StatList[i], statLabels[i], p2StatList[i]}; 
            data[i] = row;
        }

        return data;
    }

    
}
