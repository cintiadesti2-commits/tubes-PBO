package com.thevillage.view;

public class TransactionHistoryPanel extends javax.swing.JPanel {
    public TransactionHistoryPanel() { initComponents(); initCustomLogic(); }
    public void setTabelData(java.util.ArrayList<com.thevillage.model.Transaksi> list){javax.swing.table.DefaultTableModel m=(javax.swing.table.DefaultTableModel)tabelHistory.getModel();m.setRowCount(0);for(com.thevillage.model.Transaksi t:list){m.addRow(new Object[]{t.getIdTransaksi(),t.getIdUser(),t.getTanggalTransaksi(),t.getStatusPembayaran(),t.getTotalHarga(),t.getIsPaid()});}}
public void addRefreshListener(java.awt.event.ActionListener l){btnRefresh.addActionListener(l);}


private void initCustomLogic() {
    setBackground(TheVillageStyle.COLOR_BACKGROUND);
    TheVillageStyle.styleTitle(lblTitle, 24);
    TheVillageStyle.styleMuted(lblSub);
    TheVillageStyle.styleSecondaryButton(btnRefresh);
    TheVillageStyle.styleTable(tabelHistory, jScrollPane1);
}

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents(){
        lblTitle=new javax.swing.JLabel(); lblSub=new javax.swing.JLabel(); btnRefresh=new javax.swing.JButton(); jScrollPane1=new javax.swing.JScrollPane(); tabelHistory=new javax.swing.JTable();
        setLayout(null); setBackground(new java.awt.Color(226,230,235)); lblTitle.setText("Transaction History"); lblTitle.setFont(new java.awt.Font("Dialog",1,24)); add(lblTitle); lblTitle.setBounds(30,30,400,30); lblSub.setText("Data pembayaran dan riwayat transaksi The Village."); add(lblSub); lblSub.setBounds(30,65,500,22);
        btnRefresh.setText("Refresh History"); add(btnRefresh); btnRefresh.setBounds(30,90,150,30);
        tabelHistory.setModel(new javax.swing.table.DefaultTableModel(new Object[][]{},new String[]{"ID","User","Tanggal","Status","Total","Paid"})); jScrollPane1.setViewportView(tabelHistory); add(jScrollPane1); jScrollPane1.setBounds(30,140,800,380);
    }// </editor-fold>//GEN-END:initComponents
    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnRefresh; private javax.swing.JScrollPane jScrollPane1; private javax.swing.JLabel lblTitle,lblSub; private javax.swing.JTable tabelHistory;
    // End of variables declaration//GEN-END:variables
}
