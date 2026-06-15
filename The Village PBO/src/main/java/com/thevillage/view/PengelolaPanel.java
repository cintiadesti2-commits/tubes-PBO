package com.thevillage.view;

import com.thevillage.model.Pengelola;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import javax.swing.table.DefaultTableModel;

public class PengelolaPanel extends javax.swing.JPanel {
    public PengelolaPanel() { initComponents(); initCustomLogic(); }
    public String getNama(){return txtNama.getText();} public String getEmail(){return txtEmail.getText();} public String getRoleAdmin(){return cbRole.getSelectedItem().toString();}
    public int getSelectedRow(){return tabelPengelola.getSelectedRow();}
    public void clearForm(){txtNama.setText("");txtEmail.setText("");cbRole.setSelectedIndex(0);} 
    public void setTabelData(ArrayList<Pengelola> list){DefaultTableModel m=(DefaultTableModel)tabelPengelola.getModel();m.setRowCount(0);for(Pengelola p:list){m.addRow(new Object[]{p.getNama(),p.getEmail(),p.getRoleAdmin(),p.getDeskripsiRole()});}}
    public void addTambahListener(ActionListener l){btnTambah.addActionListener(l);} public void addHapusListener(ActionListener l){btnHapus.addActionListener(l);} public void addClearListener(ActionListener l){btnClear.addActionListener(l);} 

private void initCustomLogic() {
    setBackground(TheVillageStyle.COLOR_BACKGROUND);
    TheVillageStyle.styleTitle(lblTitle, 24);
    TheVillageStyle.styleMuted(lblSub);
    TheVillageStyle.styleCard(cardForm);
    TheVillageStyle.styleField(txtNama);
    TheVillageStyle.styleField(txtEmail);
    TheVillageStyle.styleCombo(cbRole);
    TheVillageStyle.styleAccentButton(btnTambah);
    TheVillageStyle.styleDangerButton(btnHapus);
    TheVillageStyle.styleSecondaryButton(btnClear);
    TheVillageStyle.styleTable(tabelPengelola, jScrollPane1);
}

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents(){
        lblTitle=new javax.swing.JLabel(); lblSub=new javax.swing.JLabel(); cardForm=new javax.swing.JPanel(); lblNama=new javax.swing.JLabel(); txtNama=new javax.swing.JTextField(); lblEmail=new javax.swing.JLabel(); txtEmail=new javax.swing.JTextField(); lblRole=new javax.swing.JLabel(); cbRole=new javax.swing.JComboBox<>(); btnTambah=new javax.swing.JButton(); btnHapus=new javax.swing.JButton(); btnClear=new javax.swing.JButton(); jScrollPane1=new javax.swing.JScrollPane(); tabelPengelola=new javax.swing.JTable();
        setLayout(null); setBackground(new java.awt.Color(226,230,235));
        lblTitle.setText("Tim Pengelola"); lblTitle.setFont(new java.awt.Font("Dialog",1,24)); add(lblTitle); lblTitle.setBounds(30,30,300,30);
        lblSub.setText("Tambahkan admin permission sesuai jobdesk."); add(lblSub); lblSub.setBounds(30,65,500,22);
        cardForm.setLayout(null); cardForm.setBackground(java.awt.Color.WHITE); cardForm.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(225,225,225))); add(cardForm); cardForm.setBounds(30,105,760,140);
        lblNama.setText("Nama"); cardForm.add(lblNama); lblNama.setBounds(20,20,80,20); cardForm.add(txtNama); txtNama.setBounds(100,20,180,25);
        lblEmail.setText("Email"); cardForm.add(lblEmail); lblEmail.setBounds(300,20,80,20); cardForm.add(txtEmail); txtEmail.setBounds(380,20,200,25);
        lblRole.setText("Role"); cardForm.add(lblRole); lblRole.setBounds(20,65,80,20); cbRole.setModel(new javax.swing.DefaultComboBoxModel<>(new String[]{"TICKET_ADMIN","PAYMENT_ADMIN","TRAFFIC_ADMIN","CONTENT_ADMIN","VIEWER"})); cardForm.add(cbRole); cbRole.setBounds(100,65,180,30);
        btnTambah.setText("Tambah"); btnTambah.setBackground(new java.awt.Color(96,57,29)); btnTambah.setForeground(java.awt.Color.WHITE); cardForm.add(btnTambah); btnTambah.setBounds(380,65,90,30); btnHapus.setText("Hapus"); cardForm.add(btnHapus); btnHapus.setBounds(480,65,90,30); btnClear.setText("Clear"); cardForm.add(btnClear); btnClear.setBounds(580,65,90,30);
        tabelPengelola.setModel(new javax.swing.table.DefaultTableModel(new Object[][]{},new String[]{"Nama","Email","Role","Deskripsi"})); jScrollPane1.setViewportView(tabelPengelola); add(jScrollPane1); jScrollPane1.setBounds(30,270,760,320);
    }// </editor-fold>//GEN-END:initComponents
    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnClear,btnHapus,btnTambah; private javax.swing.JComboBox<String> cbRole; private javax.swing.JPanel cardForm; private javax.swing.JScrollPane jScrollPane1; private javax.swing.JLabel lblEmail,lblNama,lblRole,lblSub,lblTitle; private javax.swing.JTable tabelPengelola; private javax.swing.JTextField txtEmail,txtNama;
    // End of variables declaration//GEN-END:variables
}
