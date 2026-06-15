package com.thevillage.view;

import com.thevillage.model.Tiket;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import javax.swing.table.DefaultTableModel;

public class TiketPanel extends javax.swing.JPanel {
    public TiketPanel() { initComponents(); initCustomLogic(); }


    public String getIdTiket(){return txtIdTiket.getText();} public String getIdEvent(){return txtIdEvent.getText();} public String getIdKategoriTiket(){return txtIdKategori.getText();}
    public String getNamaTiket(){return txtNamaTiket.getText();} public String getHargaTiket(){return txtHarga.getText();} public String getJenisTiket(){return cbJenis.getSelectedItem().toString();}
    public String getQty(){return txtQty.getText();} public String getTanggalExp(){return txtTanggalExp.getText();}
    public void clearForm(){txtIdTiket.setText("");txtIdEvent.setText("1");txtIdKategori.setText("1");txtNamaTiket.setText("");txtHarga.setText("0");cbJenis.setSelectedIndex(0);txtQty.setText("100");txtTanggalExp.setText("2026-08-01");}
    public void setTabelData(ArrayList<Tiket> list){DefaultTableModel m=(DefaultTableModel)tabelTiket.getModel();m.setRowCount(0);for(Tiket t:list){m.addRow(new Object[]{t.getIdTiket(),t.getIdEvent(),t.getIdKategoriTiket(),t.getNamaTiket(),t.hitungHarga(),t.getJenisTiket(),t.getQty(),t.getTanggalExp()});}}
    public void addSimpanListener(ActionListener l){btnSimpan.addActionListener(l);} public void addUpdateListener(ActionListener l){btnUpdate.addActionListener(l);} public void addDeleteListener(ActionListener l){btnDelete.addActionListener(l);} public void addClearListener(ActionListener l){btnClear.addActionListener(l);} 

    private void tabelTiketMouseClicked(java.awt.event.MouseEvent evt){int r=tabelTiket.getSelectedRow();if(r!=-1){txtIdTiket.setText(tabelTiket.getValueAt(r,0).toString());txtIdEvent.setText(tabelTiket.getValueAt(r,1).toString());txtIdKategori.setText(tabelTiket.getValueAt(r,2).toString());txtNamaTiket.setText(tabelTiket.getValueAt(r,3).toString());txtHarga.setText(tabelTiket.getValueAt(r,4).toString());cbJenis.setSelectedItem(tabelTiket.getValueAt(r,5).toString());txtQty.setText(tabelTiket.getValueAt(r,6).toString());txtTanggalExp.setText(tabelTiket.getValueAt(r,7).toString());}}



private void initCustomLogic() {
    setBackground(TheVillageStyle.COLOR_BACKGROUND);
    TheVillageStyle.styleTitle(lblTitle, 24);
    TheVillageStyle.styleField(txtIdTiket);
    TheVillageStyle.styleField(txtIdEvent);
    TheVillageStyle.styleField(txtIdKategori);
    TheVillageStyle.styleField(txtNamaTiket);
    TheVillageStyle.styleField(txtHarga);
    TheVillageStyle.styleField(txtQty);
    TheVillageStyle.styleField(txtTanggalExp);
    TheVillageStyle.styleCombo(cbJenis);
    TheVillageStyle.styleAccentButton(btnSimpan);
    TheVillageStyle.styleSecondaryButton(btnUpdate);
    TheVillageStyle.styleDangerButton(btnDelete);
    TheVillageStyle.styleSecondaryButton(btnClear);
    TheVillageStyle.styleTable(tabelTiket, jScrollPane1);
}

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        lblTitle=new javax.swing.JLabel(); lblIdTiket=new javax.swing.JLabel(); txtIdTiket=new javax.swing.JTextField(); lblIdEvent=new javax.swing.JLabel(); txtIdEvent=new javax.swing.JTextField(); lblIdKategori=new javax.swing.JLabel(); txtIdKategori=new javax.swing.JTextField(); lblNamaTiket=new javax.swing.JLabel(); txtNamaTiket=new javax.swing.JTextField(); lblHarga=new javax.swing.JLabel(); txtHarga=new javax.swing.JTextField(); lblJenis=new javax.swing.JLabel(); cbJenis=new javax.swing.JComboBox<>(); lblQty=new javax.swing.JLabel(); txtQty=new javax.swing.JTextField(); lblTanggalExp=new javax.swing.JLabel(); txtTanggalExp=new javax.swing.JTextField(); btnSimpan=new javax.swing.JButton(); btnUpdate=new javax.swing.JButton(); btnDelete=new javax.swing.JButton(); btnClear=new javax.swing.JButton(); jScrollPane1=new javax.swing.JScrollPane(); tabelTiket=new javax.swing.JTable();
        setLayout(null); setBackground(new java.awt.Color(226,230,235));
        lblTitle.setText("Kelola Tiket Event"); lblTitle.setFont(new java.awt.Font("Dialog",1,24)); add(lblTitle); lblTitle.setBounds(30,25,300,30);
        lblIdTiket.setText("ID Tiket"); add(lblIdTiket); lblIdTiket.setBounds(30,80,110,20); txtIdTiket.setEditable(false); add(txtIdTiket); txtIdTiket.setBounds(150,80,170,25);
        lblIdEvent.setText("ID Event"); add(lblIdEvent); lblIdEvent.setBounds(30,115,110,20); txtIdEvent.setText("1"); add(txtIdEvent); txtIdEvent.setBounds(150,115,170,25);
        lblIdKategori.setText("ID Kategori"); add(lblIdKategori); lblIdKategori.setBounds(30,150,110,20); txtIdKategori.setText("1"); add(txtIdKategori); txtIdKategori.setBounds(150,150,170,25);
        lblNamaTiket.setText("Nama Tiket"); add(lblNamaTiket); lblNamaTiket.setBounds(30,185,110,20); add(txtNamaTiket); txtNamaTiket.setBounds(150,185,170,25);
        lblHarga.setText("Harga"); add(lblHarga); lblHarga.setBounds(360,80,110,20); txtHarga.setText("0"); add(txtHarga); txtHarga.setBounds(480,80,170,25);
        lblJenis.setText("Jenis"); add(lblJenis); lblJenis.setBounds(360,115,110,20); cbJenis.setModel(new javax.swing.DefaultComboBoxModel<>(new String[]{"GRATIS","BERBAYAR"})); add(cbJenis); cbJenis.setBounds(480,115,170,25);
        lblQty.setText("Qty"); add(lblQty); lblQty.setBounds(360,150,110,20); txtQty.setText("100"); add(txtQty); txtQty.setBounds(480,150,170,25);
        lblTanggalExp.setText("Tanggal Exp"); add(lblTanggalExp); lblTanggalExp.setBounds(360,185,110,20); txtTanggalExp.setText("2026-08-01"); add(txtTanggalExp); txtTanggalExp.setBounds(480,185,170,25);
        btnSimpan.setText("Simpan"); btnSimpan.setBackground(new java.awt.Color(96,57,29)); btnSimpan.setForeground(java.awt.Color.WHITE); add(btnSimpan); btnSimpan.setBounds(150,230,90,30); btnUpdate.setText("Ubah"); add(btnUpdate); btnUpdate.setBounds(250,230,80,30); btnDelete.setText("Hapus"); add(btnDelete); btnDelete.setBounds(340,230,80,30); btnClear.setText("Clear"); add(btnClear); btnClear.setBounds(430,230,80,30);
        tabelTiket.setModel(new javax.swing.table.DefaultTableModel(new Object[][]{},new String[]{"ID","Event","Kategori","Nama","Harga","Jenis","Qty","Exp"})); tabelTiket.addMouseListener(new java.awt.event.MouseAdapter(){public void mouseClicked(java.awt.event.MouseEvent evt){tabelTiketMouseClicked(evt);}}); jScrollPane1.setViewportView(tabelTiket); add(jScrollPane1); jScrollPane1.setBounds(30,285,800,300);

    }// </editor-fold>//GEN-END:initComponents

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnClear,btnDelete,btnSimpan,btnUpdate;
    private javax.swing.JComboBox<String> cbJenis;
    private javax.swing.JLabel lblHarga,lblIdEvent,lblIdKategori,lblIdTiket,lblJenis,lblNamaTiket,lblQty,lblTanggalExp,lblTitle;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable tabelTiket;
    private javax.swing.JTextField txtHarga,txtIdEvent,txtIdKategori,txtIdTiket,txtNamaTiket,txtQty,txtTanggalExp;
    // End of variables declaration//GEN-END:variables
}
