package com.thevillage.view;

public class OverviewPanel extends javax.swing.JPanel {

    public OverviewPanel() {
        initComponents();
        initCustomLogic();
    }

    public void setStats(int users, int events, int organizers, int pending) {
        lblUsersValue.setText(String.valueOf(users));
        lblEventsValue.setText(String.valueOf(events));
        lblOrganizerValue.setText(String.valueOf(organizers));
        lblPendingValue.setText(String.valueOf(pending));
    }

    private void initCustomLogic() {
        setBackground(TheVillageStyle.COLOR_BACKGROUND);
        TheVillageStyle.styleTitle(lblTitle, 24);
        TheVillageStyle.styleMuted(lblSub);
        TheVillageStyle.styleCard(cardUsers);
        TheVillageStyle.styleCard(cardEvents);
        TheVillageStyle.styleCard(cardOrganizer);
        TheVillageStyle.styleCard(cardPending);
        TheVillageStyle.styleCard(panelChart);
        TheVillageStyle.styleCard(panelTable);
        TheVillageStyle.styleTitle(lblUsersValue, 28);
        TheVillageStyle.styleTitle(lblEventsValue, 28);
        TheVillageStyle.styleTitle(lblOrganizerValue, 28);
        TheVillageStyle.styleTitle(lblPendingValue, 28);
        TheVillageStyle.styleMuted(lblUsersTitle);
        TheVillageStyle.styleMuted(lblEventsTitle);
        TheVillageStyle.styleMuted(lblOrganizerTitle);
        TheVillageStyle.styleMuted(lblPendingTitle);
        TheVillageStyle.styleTable(tabelOverview, jScrollPane1);
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        lblTitle = new javax.swing.JLabel();
        lblSub = new javax.swing.JLabel();
        cardUsers = new javax.swing.JPanel();
        lblUsersTitle = new javax.swing.JLabel();
        lblUsersValue = new javax.swing.JLabel();
        cardEvents = new javax.swing.JPanel();
        lblEventsTitle = new javax.swing.JLabel();
        lblEventsValue = new javax.swing.JLabel();
        cardOrganizer = new javax.swing.JPanel();
        lblOrganizerTitle = new javax.swing.JLabel();
        lblOrganizerValue = new javax.swing.JLabel();
        cardPending = new javax.swing.JPanel();
        lblPendingTitle = new javax.swing.JLabel();
        lblPendingValue = new javax.swing.JLabel();
        panelChart = new javax.swing.JPanel();
        lblChart = new javax.swing.JLabel();
        lblCircle = new javax.swing.JLabel();
        panelTable = new javax.swing.JPanel();
        lblTableTitle = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        tabelOverview = new javax.swing.JTable();

        setBackground(new java.awt.Color(226, 230, 235));
        setLayout(null);

        lblTitle.setText("Welcome back, Penyelenggara!");
        add(lblTitle);
        lblTitle.setBounds(30, 30, 500, 32);

        lblSub.setText("Kelola platform The Village dengan lebih mudah.");
        add(lblSub);
        lblSub.setBounds(30, 65, 500, 22);

        cardUsers.setBackground(new java.awt.Color(255, 252, 247));
        cardUsers.setLayout(null);

        lblUsersTitle.setText("Total Users");
        cardUsers.add(lblUsersTitle);
        lblUsersTitle.setBounds(20, 18, 120, 20);

        lblUsersValue.setFont(new java.awt.Font("Dialog", 1, 14)); // NOI18N
        lblUsersValue.setText("0");
        cardUsers.add(lblUsersValue);
        lblUsersValue.setBounds(20, 42, 120, 35);

        add(cardUsers);
        cardUsers.setBounds(30, 110, 170, 95);

        cardEvents.setBackground(new java.awt.Color(255, 252, 247));
        cardEvents.setLayout(null);

        lblEventsTitle.setText("Total Events");
        cardEvents.add(lblEventsTitle);
        lblEventsTitle.setBounds(20, 18, 120, 20);

        lblEventsValue.setFont(new java.awt.Font("Dialog", 1, 14)); // NOI18N
        lblEventsValue.setText("0");
        cardEvents.add(lblEventsValue);
        lblEventsValue.setBounds(20, 42, 120, 35);

        add(cardEvents);
        cardEvents.setBounds(220, 110, 170, 95);

        cardOrganizer.setBackground(new java.awt.Color(255, 252, 247));
        cardOrganizer.setLayout(null);

        lblOrganizerTitle.setText("Penyelenggara");
        cardOrganizer.add(lblOrganizerTitle);
        lblOrganizerTitle.setBounds(20, 18, 120, 20);

        lblOrganizerValue.setFont(new java.awt.Font("Dialog", 1, 14)); // NOI18N
        lblOrganizerValue.setText("0");
        cardOrganizer.add(lblOrganizerValue);
        lblOrganizerValue.setBounds(20, 42, 120, 35);

        add(cardOrganizer);
        cardOrganizer.setBounds(410, 110, 170, 95);

        cardPending.setBackground(new java.awt.Color(255, 252, 247));
        cardPending.setLayout(null);

        lblPendingTitle.setText("Event Pending");
        cardPending.add(lblPendingTitle);
        lblPendingTitle.setBounds(20, 18, 120, 20);

        lblPendingValue.setText("0");
        cardPending.add(lblPendingValue);
        lblPendingValue.setBounds(20, 42, 120, 35);

        add(cardPending);
        cardPending.setBounds(600, 110, 170, 95);

        panelChart.setBackground(new java.awt.Color(255, 252, 247));
        panelChart.setLayout(null);

        lblChart.setFont(new java.awt.Font("Dialog", 1, 14)); // NOI18N
        lblChart.setText("Komposisi Event");
        panelChart.add(lblChart);
        lblChart.setBounds(25, 20, 220, 25);

        lblCircle.setFont(new java.awt.Font("Dialog", 1, 14)); // NOI18N
        lblCircle.setText("Event  |  Team  |  Produk");
        panelChart.add(lblCircle);
        lblCircle.setBounds(25, 120, 310, 80);

        add(panelChart);
        panelChart.setBounds(30, 235, 360, 330);

        panelTable.setBackground(new java.awt.Color(255, 252, 247));
        panelTable.setLayout(null);

        lblTableTitle.setFont(new java.awt.Font("Dialog", 1, 14)); // NOI18N
        lblTableTitle.setText("User supplied data");
        panelTable.add(lblTableTitle);
        lblTableTitle.setBounds(20, 20, 250, 25);

        jScrollPane1.setBackground(new java.awt.Color(255, 252, 247));

        tabelOverview.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Status", "Issues", "%"
            }
        ));
        jScrollPane1.setViewportView(tabelOverview);

        panelTable.add(jScrollPane1);
        jScrollPane1.setBounds(20, 65, 320, 220);

        add(panelTable);
        panelTable.setBounds(420, 235, 360, 330);
    }// </editor-fold>//GEN-END:initComponents

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JPanel cardEvents;
    private javax.swing.JPanel cardOrganizer;
    private javax.swing.JPanel cardPending;
    private javax.swing.JPanel cardUsers;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel lblChart;
    private javax.swing.JLabel lblCircle;
    private javax.swing.JLabel lblEventsTitle;
    private javax.swing.JLabel lblEventsValue;
    private javax.swing.JLabel lblOrganizerTitle;
    private javax.swing.JLabel lblOrganizerValue;
    private javax.swing.JLabel lblPendingTitle;
    private javax.swing.JLabel lblPendingValue;
    private javax.swing.JLabel lblSub;
    private javax.swing.JLabel lblTableTitle;
    private javax.swing.JLabel lblTitle;
    private javax.swing.JLabel lblUsersTitle;
    private javax.swing.JLabel lblUsersValue;
    private javax.swing.JPanel panelChart;
    private javax.swing.JPanel panelTable;
    private javax.swing.JTable tabelOverview;
    // End of variables declaration//GEN-END:variables
}
