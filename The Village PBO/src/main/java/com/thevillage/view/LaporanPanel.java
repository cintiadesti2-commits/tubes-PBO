package com.thevillage.view;

import com.thevillage.model.LaporanEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import javax.swing.table.DefaultTableModel;

public class LaporanPanel extends javax.swing.JPanel {
    public LaporanPanel() { initComponents(); initCustomLogic(); }
    public void setTabelData(ArrayList<LaporanEvent> list){DefaultTableModel m=(DefaultTableModel)tabelLaporan.getModel();m.setRowCount(0);for(LaporanEvent l:list){m.addRow(new Object[]{l.getIdEvent(),l.getNamaEvent(),l.getJumlahTransaksi(),l.getTotalPendapatan(),l.getRataRating(),l.getJumlahFeedback()});}}
    public void addRefreshListener(ActionListener l){btnRefresh.addActionListener(l);} 

private void initCustomLogic() {
    setBackground(TheVillageStyle.COLOR_BACKGROUND);
    TheVillageStyle.styleTitle(lblTitle, 24);
    TheVillageStyle.styleSecondaryButton(btnRefresh);
    TheVillageStyle.styleTable(tabelLaporan, jScrollPane1);
}

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents(){lblTitle=new javax.swing.JLabel(); btnRefresh=new javax.swing.JButton(); jScrollPane1=new javax.swing.JScrollPane(); tabelLaporan=new javax.swing.JTable(); setLayout(null); setBackground(new java.awt.Color(226,230,235)); lblTitle.setText("Laporan Event"); lblTitle.setFont(new java.awt.Font("Dialog",1,24)); add(lblTitle); lblTitle.setBounds(30,30,300,30); btnRefresh.setText("Refresh Laporan"); add(btnRefresh); btnRefresh.setBounds(30,80,150,30); tabelLaporan.setModel(new javax.swing.table.DefaultTableModel(new Object[][]{},new String[]{"ID Event","Nama Event","Transaksi","Pendapatan","Rating","Feedback"})); jScrollPane1.setViewportView(tabelLaporan); add(jScrollPane1); jScrollPane1.setBounds(30,130,800,450);}
    // </editor-fold>//GEN-END:initComponents
    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnRefresh; private javax.swing.JScrollPane jScrollPane1; private javax.swing.JLabel lblTitle; private javax.swing.JTable tabelLaporan;
    // End of variables declaration//GEN-END:variables
}
