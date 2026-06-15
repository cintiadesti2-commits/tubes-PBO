package com.thevillage.view;

import com.thevillage.model.Event;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import javax.swing.table.DefaultTableModel;

public class VerifikasiPanel extends javax.swing.JPanel {
    public VerifikasiPanel() { initComponents(); initCustomLogic(); }
    public String getSelectedIdEvent(){int row=tabelVerifikasi.getSelectedRow(); if(row==-1){return "";} return tabelVerifikasi.getValueAt(row,0).toString();}
    public void setTabelData(ArrayList<Event> list){DefaultTableModel m=(DefaultTableModel)tabelVerifikasi.getModel();m.setRowCount(0);for(Event e:list){m.addRow(new Object[]{e.getIdEvent(),e.getNamaEvent(),e.getTanggalMulai(),e.getStatusEvent()});}}
    public void addApproveListener(ActionListener l){btnApprove.addActionListener(l);} public void addRejectListener(ActionListener l){btnReject.addActionListener(l);} public void addRefreshListener(ActionListener l){btnRefresh.addActionListener(l);} 

private void initCustomLogic() {
    setBackground(TheVillageStyle.COLOR_BACKGROUND);
    TheVillageStyle.styleTitle(lblTitle, 24);
    TheVillageStyle.styleSuccessButton(btnApprove);
    TheVillageStyle.styleDangerButton(btnReject);
    TheVillageStyle.styleSecondaryButton(btnRefresh);
    TheVillageStyle.styleTable(tabelVerifikasi, jScrollPane1);
}

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents(){lblTitle=new javax.swing.JLabel(); btnApprove=new javax.swing.JButton(); btnReject=new javax.swing.JButton(); btnRefresh=new javax.swing.JButton(); jScrollPane1=new javax.swing.JScrollPane(); tabelVerifikasi=new javax.swing.JTable(); setLayout(null); setBackground(new java.awt.Color(226,230,235)); lblTitle.setText("Verifikasi Event"); lblTitle.setFont(new java.awt.Font("Dialog",1,24)); add(lblTitle); lblTitle.setBounds(30,30,300,30); btnApprove.setText("Approve"); btnApprove.setBackground(new java.awt.Color(96,57,29)); btnApprove.setForeground(java.awt.Color.WHITE); add(btnApprove); btnApprove.setBounds(30,85,100,30); btnReject.setText("Reject"); add(btnReject); btnReject.setBounds(140,85,100,30); btnRefresh.setText("Refresh"); add(btnRefresh); btnRefresh.setBounds(250,85,100,30); tabelVerifikasi.setModel(new javax.swing.table.DefaultTableModel(new Object[][]{},new String[]{"ID Event","Nama Event","Tanggal Mulai","Status"})); jScrollPane1.setViewportView(tabelVerifikasi); add(jScrollPane1); jScrollPane1.setBounds(30,140,800,430);}
    // </editor-fold>//GEN-END:initComponents
    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnApprove,btnRefresh,btnReject; private javax.swing.JScrollPane jScrollPane1; private javax.swing.JLabel lblTitle; private javax.swing.JTable tabelVerifikasi;
    // End of variables declaration//GEN-END:variables
}
