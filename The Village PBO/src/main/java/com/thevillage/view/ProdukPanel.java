package com.thevillage.view;

import com.thevillage.model.Produk;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import javax.swing.table.DefaultTableModel;

public class ProdukPanel extends javax.swing.JPanel {
    public ProdukPanel() { initComponents(); initCustomLogic(); }


    public String getIdProduk(){return txtIdProduk.getText();} public String getIdEvent(){return txtIdEvent.getText();} public String getNamaProduk(){return txtNamaProduk.getText();} public String getHargaProduk(){return txtHarga.getText();} public String getStok(){return txtStok.getText();} public String getDeskripsi(){return txtDeskripsi.getText();}
    public void clearForm(){txtIdProduk.setText("");txtIdEvent.setText("1");txtNamaProduk.setText("");txtHarga.setText("0");txtStok.setText("10");txtDeskripsi.setText("");}
    public void setTabelData(ArrayList<Produk> list){DefaultTableModel m=(DefaultTableModel)tabelProduk.getModel();m.setRowCount(0);for(Produk p:list){m.addRow(new Object[]{p.getIdProduk(),p.getIdEvent(),p.getNamaProduk(),p.getHargaProduk(),p.getStok(),p.getDeskripsi()});}}
    public void addSimpanListener(ActionListener l){btnSimpan.addActionListener(l);} public void addUpdateListener(ActionListener l){btnUpdate.addActionListener(l);} public void addDeleteListener(ActionListener l){btnDelete.addActionListener(l);} public void addClearListener(ActionListener l){btnClear.addActionListener(l);} 
    private void tabelProdukMouseClicked(java.awt.event.MouseEvent evt){int r=tabelProduk.getSelectedRow();if(r!=-1){txtIdProduk.setText(tabelProduk.getValueAt(r,0).toString());txtIdEvent.setText(tabelProduk.getValueAt(r,1).toString());txtNamaProduk.setText(tabelProduk.getValueAt(r,2).toString());txtHarga.setText(tabelProduk.getValueAt(r,3).toString());txtStok.setText(tabelProduk.getValueAt(r,4).toString());txtDeskripsi.setText(tabelProduk.getValueAt(r,5).toString());}}



private void initCustomLogic() {
    setBackground(TheVillageStyle.COLOR_BACKGROUND);
    TheVillageStyle.styleTitle(lblTitle, 24);
    TheVillageStyle.styleField(txtIdProduk);
    TheVillageStyle.styleField(txtIdEvent);
    TheVillageStyle.styleField(txtNamaProduk);
    TheVillageStyle.styleField(txtHarga);
    TheVillageStyle.styleField(txtStok);
    TheVillageStyle.styleField(txtDeskripsi);
    TheVillageStyle.styleAccentButton(btnSimpan);
    TheVillageStyle.styleSecondaryButton(btnUpdate);
    TheVillageStyle.styleDangerButton(btnDelete);
    TheVillageStyle.styleSecondaryButton(btnClear);
    TheVillageStyle.styleTable(tabelProduk, jScrollPane1);
}

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        lblTitle=new javax.swing.JLabel(); lblIdProduk=new javax.swing.JLabel(); txtIdProduk=new javax.swing.JTextField(); lblIdEvent=new javax.swing.JLabel(); txtIdEvent=new javax.swing.JTextField(); lblNamaProduk=new javax.swing.JLabel(); txtNamaProduk=new javax.swing.JTextField(); lblHarga=new javax.swing.JLabel(); txtHarga=new javax.swing.JTextField(); lblStok=new javax.swing.JLabel(); txtStok=new javax.swing.JTextField(); lblDeskripsi=new javax.swing.JLabel(); txtDeskripsi=new javax.swing.JTextField(); btnSimpan=new javax.swing.JButton(); btnUpdate=new javax.swing.JButton(); btnDelete=new javax.swing.JButton(); btnClear=new javax.swing.JButton(); jScrollPane1=new javax.swing.JScrollPane(); tabelProduk=new javax.swing.JTable();
        setLayout(null); setBackground(new java.awt.Color(226,230,235)); lblTitle.setText("Kelola Produk Event"); lblTitle.setFont(new java.awt.Font("Dialog",1,24)); add(lblTitle); lblTitle.setBounds(30,25,300,30);
        lblIdProduk.setText("ID Produk"); add(lblIdProduk); lblIdProduk.setBounds(30,80,110,20); txtIdProduk.setEditable(false); add(txtIdProduk); txtIdProduk.setBounds(150,80,170,25); lblIdEvent.setText("ID Event"); add(lblIdEvent); lblIdEvent.setBounds(30,115,110,20); txtIdEvent.setText("1"); add(txtIdEvent); txtIdEvent.setBounds(150,115,170,25); lblNamaProduk.setText("Nama Produk"); add(lblNamaProduk); lblNamaProduk.setBounds(30,150,110,20); add(txtNamaProduk); txtNamaProduk.setBounds(150,150,170,25);
        lblHarga.setText("Harga"); add(lblHarga); lblHarga.setBounds(360,80,110,20); txtHarga.setText("0"); add(txtHarga); txtHarga.setBounds(480,80,170,25); lblStok.setText("Stok"); add(lblStok); lblStok.setBounds(360,115,110,20); txtStok.setText("10"); add(txtStok); txtStok.setBounds(480,115,170,25); lblDeskripsi.setText("Deskripsi"); add(lblDeskripsi); lblDeskripsi.setBounds(360,150,110,20); add(txtDeskripsi); txtDeskripsi.setBounds(480,150,170,25);
        btnSimpan.setText("Simpan"); btnSimpan.setBackground(new java.awt.Color(96,57,29)); btnSimpan.setForeground(java.awt.Color.WHITE); add(btnSimpan); btnSimpan.setBounds(150,205,90,30); btnUpdate.setText("Ubah"); add(btnUpdate); btnUpdate.setBounds(250,205,80,30); btnDelete.setText("Hapus"); add(btnDelete); btnDelete.setBounds(340,205,80,30); btnClear.setText("Clear"); add(btnClear); btnClear.setBounds(430,205,80,30);
        tabelProduk.setModel(new javax.swing.table.DefaultTableModel(new Object[][]{},new String[]{"ID","Event","Nama","Harga","Stok","Deskripsi"})); tabelProduk.addMouseListener(new java.awt.event.MouseAdapter(){public void mouseClicked(java.awt.event.MouseEvent evt){tabelProdukMouseClicked(evt);}}); jScrollPane1.setViewportView(tabelProduk); add(jScrollPane1); jScrollPane1.setBounds(30,260,800,330);

    }// </editor-fold>//GEN-END:initComponents

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnClear,btnDelete,btnSimpan,btnUpdate; private javax.swing.JLabel lblDeskripsi,lblHarga,lblIdEvent,lblIdProduk,lblNamaProduk,lblStok,lblTitle; private javax.swing.JScrollPane jScrollPane1; private javax.swing.JTable tabelProduk; private javax.swing.JTextField txtDeskripsi,txtHarga,txtIdEvent,txtIdProduk,txtNamaProduk,txtStok;
    // End of variables declaration//GEN-END:variables
}
