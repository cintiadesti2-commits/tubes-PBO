package com.thevillage.view;

import com.thevillage.model.Event;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import javax.swing.table.DefaultTableModel;

public class EventPanel extends javax.swing.JPanel {

    public EventPanel() {
        initComponents();
        initCustomLogic();
    }

    public String getIdEvent() {
        return txtIdEvent.getText();
    }

    public String getIdDesa() {
        return txtIdDesa.getText();
    }

    public String getIdCategory() {
        return txtIdCategory.getText();
    }

    public String getIdLokasi() {
        return txtIdLokasi.getText();
    }

    public String getNamaEvent() {
        return txtNamaEvent.getText();
    }

    public String getDeskripsi() {
        return txtDeskripsi.getText();
    }

    public String getTanggalMulai() {
        return txtTanggalMulai.getText();
    }

    public String getTanggalSelesai() {
        return txtTanggalSelesai.getText();
    }

    public String getJenisEvent() {
        return cbJenis.getSelectedItem().toString();
    }

    public String getStatusEvent() {
        return cbStatus.getSelectedItem().toString();
    }

    public String getVisibilityType() {
        return cbVisibility.getSelectedItem().toString();
    }

    public String getMaxPeserta() {
        return txtMaxPeserta.getText();
    }

    public void clearForm() {
        txtIdEvent.setText("");
        txtIdDesa.setText("1");
        txtIdCategory.setText("1");
        txtIdLokasi.setText("1");
        txtNamaEvent.setText("");
        txtDeskripsi.setText("");
        txtTanggalMulai.setText("2026-07-20");
        txtTanggalSelesai.setText("2026-07-20");
        cbJenis.setSelectedIndex(0);
        cbStatus.setSelectedIndex(0);
        cbVisibility.setSelectedIndex(0);
        txtMaxPeserta.setText("100");
    }

    public void setTabelData(ArrayList<Event> list) {
        DefaultTableModel m = (DefaultTableModel) tabelEvent.getModel();
        m.setRowCount(0);
        for (Event e : list) {
            m.addRow(new Object[]{e.getIdEvent(), e.getIdDesa(), e.getIdCategory(), e.getIdLokasi(), e.getNamaEvent(), e.getTanggalMulai(), e.getTanggalSelesai(), e.getJenisEvent(), e.getStatusEvent(), e.getVisibilityType(), e.getMaxPeserta()});
        }
    }

    public void addSimpanListener(ActionListener l) {
        btnSimpan.addActionListener(l);
    }

    public void addUpdateListener(ActionListener l) {
        btnUpdate.addActionListener(l);
    }

    public void addDeleteListener(ActionListener l) {
        btnDelete.addActionListener(l);
    }

    public void addClearListener(ActionListener l) {
        btnClear.addActionListener(l);
    }

    private void initCustomLogic() {
        setBackground(TheVillageStyle.COLOR_BACKGROUND);
        TheVillageStyle.styleTitle(lblTitle, 24);
        TheVillageStyle.styleCard(panelForm);
        TheVillageStyle.styleCard(panelSide);
        TheVillageStyle.styleField(txtIdEvent);
        TheVillageStyle.styleField(txtNamaEvent);
        TheVillageStyle.styleField(txtDeskripsi);
        TheVillageStyle.styleField(txtIdDesa);
        TheVillageStyle.styleField(txtIdCategory);
        TheVillageStyle.styleField(txtIdLokasi);
        TheVillageStyle.styleField(txtTanggalMulai);
        TheVillageStyle.styleField(txtTanggalSelesai);
        TheVillageStyle.styleField(txtMaxPeserta);
        TheVillageStyle.styleCombo(cbJenis);
        TheVillageStyle.styleCombo(cbStatus);
        TheVillageStyle.styleCombo(cbVisibility);
        TheVillageStyle.styleAccentButton(btnSimpan);
        TheVillageStyle.styleSecondaryButton(btnUpdate);
        TheVillageStyle.styleDangerButton(btnDelete);
        TheVillageStyle.styleSecondaryButton(btnClear);
        TheVillageStyle.styleTable(tabelEvent, jScrollPane1);
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        lblTitle = new javax.swing.JLabel();
        panelForm = new javax.swing.JPanel();
        lblIdEvent = new javax.swing.JLabel();
        txtIdEvent = new javax.swing.JTextField();
        lblNamaEvent = new javax.swing.JLabel();
        txtNamaEvent = new javax.swing.JTextField();
        lblDeskripsi = new javax.swing.JLabel();
        txtDeskripsi = new javax.swing.JTextField();
        lblIdDesa = new javax.swing.JLabel();
        txtIdDesa = new javax.swing.JTextField();
        lblIdCategory = new javax.swing.JLabel();
        txtIdCategory = new javax.swing.JTextField();
        lblIdLokasi = new javax.swing.JLabel();
        txtIdLokasi = new javax.swing.JTextField();
        panelSide = new javax.swing.JPanel();
        lblTanggalMulai = new javax.swing.JLabel();
        txtTanggalMulai = new javax.swing.JTextField();
        lblTanggalSelesai = new javax.swing.JLabel();
        txtTanggalSelesai = new javax.swing.JTextField();
        lblJenis = new javax.swing.JLabel();
        cbJenis = new javax.swing.JComboBox();
        lblStatus = new javax.swing.JLabel();
        cbStatus = new javax.swing.JComboBox();
        lblVisibility = new javax.swing.JLabel();
        cbVisibility = new javax.swing.JComboBox();
        lblMaxPeserta = new javax.swing.JLabel();
        txtMaxPeserta = new javax.swing.JTextField();
        btnSimpan = new javax.swing.JButton();
        btnUpdate = new javax.swing.JButton();
        btnDelete = new javax.swing.JButton();
        btnClear = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        tabelEvent = new javax.swing.JTable();

        setLayout(null);

        lblTitle.setText("Buat Event Baru");
        add(lblTitle);
        lblTitle.setBounds(30, 25, 300, 30);

        panelForm.setBackground(new java.awt.Color(255, 252, 247));
        panelForm.setLayout(null);

        lblIdEvent.setText("ID Event");
        panelForm.add(lblIdEvent);
        lblIdEvent.setBounds(20, 20, 90, 20);
        panelForm.add(txtIdEvent);
        txtIdEvent.setBounds(120, 20, 120, 25);

        lblNamaEvent.setText("Nama Event");
        panelForm.add(lblNamaEvent);
        lblNamaEvent.setBounds(20, 55, 90, 20);
        panelForm.add(txtNamaEvent);
        txtNamaEvent.setBounds(120, 55, 300, 25);

        lblDeskripsi.setText("Deskripsi");
        panelForm.add(lblDeskripsi);
        lblDeskripsi.setBounds(20, 90, 90, 20);
        panelForm.add(txtDeskripsi);
        txtDeskripsi.setBounds(120, 90, 300, 60);

        lblIdDesa.setText("ID Desa");
        panelForm.add(lblIdDesa);
        lblIdDesa.setBounds(20, 165, 90, 20);

        txtIdDesa.setText("1");
        panelForm.add(txtIdDesa);
        txtIdDesa.setBounds(120, 165, 60, 25);

        lblIdCategory.setText("Category");
        panelForm.add(lblIdCategory);
        lblIdCategory.setBounds(190, 165, 70, 20);

        txtIdCategory.setText("1");
        panelForm.add(txtIdCategory);
        txtIdCategory.setBounds(260, 165, 60, 25);

        lblIdLokasi.setText("Lokasi");
        panelForm.add(lblIdLokasi);
        lblIdLokasi.setBounds(330, 165, 60, 20);

        txtIdLokasi.setText("1");
        panelForm.add(txtIdLokasi);
        txtIdLokasi.setBounds(390, 165, 60, 25);

        add(panelForm);
        panelForm.setBounds(30, 70, 470, 210);

        panelSide.setBackground(new java.awt.Color(255, 252, 247));
        panelSide.setLayout(null);

        lblTanggalMulai.setText("Tanggal Mulai");
        panelSide.add(lblTanggalMulai);
        lblTanggalMulai.setBounds(20, 20, 110, 20);

        txtTanggalMulai.setText("2026-07-20");
        panelSide.add(txtTanggalMulai);
        txtTanggalMulai.setBounds(20, 45, 200, 25);

        lblTanggalSelesai.setText("Tanggal Selesai");
        panelSide.add(lblTanggalSelesai);
        lblTanggalSelesai.setBounds(20, 75, 120, 20);

        txtTanggalSelesai.setText("2026-07-20");
        panelSide.add(txtTanggalSelesai);
        txtTanggalSelesai.setBounds(20, 100, 200, 25);

        lblJenis.setText("Jenis");
        panelSide.add(lblJenis);
        lblJenis.setBounds(20, 130, 70, 20);

        panelSide.add(cbJenis);
        cbJenis.setBounds(80, 130, 140, 25);

        lblStatus.setText("Status");
        panelSide.add(lblStatus);
        lblStatus.setBounds(20, 160, 70, 20);

        panelSide.add(cbStatus);
        cbStatus.setBounds(80, 160, 140, 25);

        add(panelSide);
        panelSide.setBounds(520, 70, 250, 210);

        lblVisibility.setText("Visibility");
        add(lblVisibility);
        lblVisibility.setBounds(30, 295, 80, 20);

        add(cbVisibility);
        cbVisibility.setBounds(110, 295, 130, 25);

        lblMaxPeserta.setText("Max Peserta");
        add(lblMaxPeserta);
        lblMaxPeserta.setBounds(260, 295, 100, 20);

        txtMaxPeserta.setText("100");
        add(txtMaxPeserta);
        txtMaxPeserta.setBounds(360, 295, 80, 25);

        btnSimpan.setText("Simpan");
        add(btnSimpan);
        btnSimpan.setBounds(470, 292, 90, 30);

        btnUpdate.setText("Ubah");
        add(btnUpdate);
        btnUpdate.setBounds(570, 292, 80, 30);

        btnDelete.setText("Hapus");
        add(btnDelete);
        btnDelete.setBounds(660, 292, 80, 30);

        btnClear.setText("Clear");
        add(btnClear);
        btnClear.setBounds(750, 292, 80, 30);

        tabelEvent.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "ID", "Desa", "Category", "Lokasi", "Nama", "Mulai", "Selesai", "Jenis", "Status", "Visibility", "Max"
            }
        ));
        jScrollPane1.setViewportView(tabelEvent);

        add(jScrollPane1);
        jScrollPane1.setBounds(30, 340, 800, 280);
    }// </editor-fold>//GEN-END:initComponents
    private void tabelEventMouseClicked(java.awt.event.MouseEvent evt) {
        int r = tabelEvent.getSelectedRow();
        if (r != -1) {
            txtIdEvent.setText(tabelEvent.getValueAt(r, 0).toString());
            txtIdDesa.setText(tabelEvent.getValueAt(r, 1).toString());
            txtIdCategory.setText(tabelEvent.getValueAt(r, 2).toString());
            txtIdLokasi.setText(tabelEvent.getValueAt(r, 3).toString());
            txtNamaEvent.setText(tabelEvent.getValueAt(r, 4).toString());
            txtTanggalMulai.setText(tabelEvent.getValueAt(r, 5).toString());
            txtTanggalSelesai.setText(tabelEvent.getValueAt(r, 6).toString());
            cbJenis.setSelectedItem(tabelEvent.getValueAt(r, 7).toString());
            cbStatus.setSelectedItem(tabelEvent.getValueAt(r, 8).toString());
            cbVisibility.setSelectedItem(tabelEvent.getValueAt(r, 9).toString());
            txtMaxPeserta.setText(tabelEvent.getValueAt(r, 10).toString());
        }
    }
    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnClear;
    private javax.swing.JButton btnDelete;
    private javax.swing.JButton btnSimpan;
    private javax.swing.JButton btnUpdate;
    private javax.swing.JComboBox cbJenis;
    private javax.swing.JComboBox cbStatus;
    private javax.swing.JComboBox cbVisibility;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel lblDeskripsi;
    private javax.swing.JLabel lblIdCategory;
    private javax.swing.JLabel lblIdDesa;
    private javax.swing.JLabel lblIdEvent;
    private javax.swing.JLabel lblIdLokasi;
    private javax.swing.JLabel lblJenis;
    private javax.swing.JLabel lblMaxPeserta;
    private javax.swing.JLabel lblNamaEvent;
    private javax.swing.JLabel lblStatus;
    private javax.swing.JLabel lblTanggalMulai;
    private javax.swing.JLabel lblTanggalSelesai;
    private javax.swing.JLabel lblTitle;
    private javax.swing.JLabel lblVisibility;
    private javax.swing.JPanel panelForm;
    private javax.swing.JPanel panelSide;
    private javax.swing.JTable tabelEvent;
    private javax.swing.JTextField txtDeskripsi;
    private javax.swing.JTextField txtIdCategory;
    private javax.swing.JTextField txtIdDesa;
    private javax.swing.JTextField txtIdEvent;
    private javax.swing.JTextField txtIdLokasi;
    private javax.swing.JTextField txtMaxPeserta;
    private javax.swing.JTextField txtNamaEvent;
    private javax.swing.JTextField txtTanggalMulai;
    private javax.swing.JTextField txtTanggalSelesai;
    // End of variables declaration//GEN-END:variables
}
