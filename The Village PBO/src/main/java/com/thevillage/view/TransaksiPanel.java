package com.thevillage.view;

public class TransaksiPanel extends javax.swing.JPanel {
    public TransaksiPanel() { initComponents(); initCustomLogic(); }
    public void setTabelData(java.util.ArrayList<com.thevillage.model.Transaksi> list){javax.swing.table.DefaultTableModel m=(javax.swing.table.DefaultTableModel)tabelTransaksi.getModel();m.setRowCount(0);for(com.thevillage.model.Transaksi t:list){m.addRow(new Object[]{t.getIdTransaksi(),t.getIdUser(),t.getTanggalTransaksi(),t.getStatusPembayaran(),t.getTotalHarga(),t.getIsPaid()});}}
public String getIdUser(){return txtIdUser.getText();} public String getIdTiket(){return txtIdTiket.getText();} public String getIdProduk(){return txtIdProduk.getText();} public String getJumlah(){return txtJumlah.getText();} public String getSubtotal(){return txtSubtotal.getText();} public void addSimpanListener(java.awt.event.ActionListener l){btnSimpan.addActionListener(l);} public void addRefreshListener(java.awt.event.ActionListener l){btnRefresh.addActionListener(l);}


private void initCustomLogic() {
    setBackground(TheVillageStyle.COLOR_BACKGROUND);
    TheVillageStyle.styleTitle(lblTitle, 24);
    TheVillageStyle.styleMuted(lblSub);
    TheVillageStyle.styleField(txtIdUser);
    TheVillageStyle.styleField(txtIdTiket);
    TheVillageStyle.styleField(txtIdProduk);
    TheVillageStyle.styleField(txtJumlah);
    TheVillageStyle.styleField(txtSubtotal);
    TheVillageStyle.styleAccentButton(btnSimpan);
    TheVillageStyle.styleSecondaryButton(btnRefresh);
    TheVillageStyle.styleTable(tabelTransaksi, jScrollPane1);
}

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents(){
        lblTitle=new javax.swing.JLabel(); lblSub=new javax.swing.JLabel(); lblIdUser=new javax.swing.JLabel(); txtIdUser=new javax.swing.JTextField(); lblIdTiket=new javax.swing.JLabel(); txtIdTiket=new javax.swing.JTextField(); lblIdProduk=new javax.swing.JLabel(); txtIdProduk=new javax.swing.JTextField(); lblJumlah=new javax.swing.JLabel(); txtJumlah=new javax.swing.JTextField(); lblSubtotal=new javax.swing.JLabel(); txtSubtotal=new javax.swing.JTextField(); btnSimpan=new javax.swing.JButton(); btnRefresh=new javax.swing.JButton(); jScrollPane1=new javax.swing.JScrollPane(); tabelTransaksi=new javax.swing.JTable();
        setLayout(null); setBackground(new java.awt.Color(226,230,235)); lblTitle.setText("Payment / Transaksi"); lblTitle.setFont(new java.awt.Font("Dialog",1,24)); add(lblTitle); lblTitle.setBounds(30,30,400,30); lblSub.setText("Data pembayaran dan riwayat transaksi The Village."); add(lblSub); lblSub.setBounds(30,65,500,22);
        lblIdUser.setText("ID User"); add(lblIdUser); lblIdUser.setBounds(30,90,100,20); txtIdUser.setText("1"); add(txtIdUser); txtIdUser.setBounds(140,90,120,25); lblIdTiket.setText("ID Tiket"); add(lblIdTiket); lblIdTiket.setBounds(30,125,100,20); txtIdTiket.setText("1"); add(txtIdTiket); txtIdTiket.setBounds(140,125,120,25); lblIdProduk.setText("ID Produk"); add(lblIdProduk); lblIdProduk.setBounds(30,160,100,20); add(txtIdProduk); txtIdProduk.setBounds(140,160,120,25); lblJumlah.setText("Jumlah"); add(lblJumlah); lblJumlah.setBounds(300,90,100,20); txtJumlah.setText("1"); add(txtJumlah); txtJumlah.setBounds(410,90,120,25); lblSubtotal.setText("Subtotal"); add(lblSubtotal); lblSubtotal.setBounds(300,125,100,20); txtSubtotal.setText("15000"); add(txtSubtotal); txtSubtotal.setBounds(410,125,120,25); btnSimpan.setText("Simpan Transaksi"); btnSimpan.setBackground(new java.awt.Color(96,57,29)); btnSimpan.setForeground(java.awt.Color.WHITE); add(btnSimpan); btnSimpan.setBounds(560,90,160,30); btnRefresh.setText("Refresh"); add(btnRefresh); btnRefresh.setBounds(560,125,120,30);
        tabelTransaksi.setModel(new javax.swing.table.DefaultTableModel(new Object[][]{},new String[]{"ID","User","Tanggal","Status","Total","Paid"})); jScrollPane1.setViewportView(tabelTransaksi); add(jScrollPane1); jScrollPane1.setBounds(30,215,800,305);
    }// </editor-fold>//GEN-END:initComponents
    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnRefresh,btnSimpan; private javax.swing.JLabel lblIdProduk,lblIdTiket,lblIdUser,lblJumlah,lblSubtotal,lblSub,lblTitle; private javax.swing.JScrollPane jScrollPane1; private javax.swing.JTable tabelTransaksi; private javax.swing.JTextField txtIdProduk,txtIdTiket,txtIdUser,txtJumlah,txtSubtotal;
    // End of variables declaration//GEN-END:variables
}
