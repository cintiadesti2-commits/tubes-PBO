package com.thevillage.controller;

import com.thevillage.model.Pengelola;
import com.thevillage.model.PengelolaModel;
import com.thevillage.view.PengelolaPanel;
import javax.swing.JOptionPane;

public class PengelolaController {

    private PengelolaPanel view;
    private PengelolaModel model;

    public PengelolaController(PengelolaPanel view) {
        this.view = view;
        this.model = new PengelolaModel();
        this.view.addTambahListener(e -> tambah());
        this.view.addHapusListener(e -> hapus());
        this.view.addClearListener(e -> view.clearForm());
        tampilData();
    }

    private void tambah() {
        if (view.getNama().isEmpty() || view.getEmail().isEmpty()) {
            JOptionPane.showMessageDialog(view, "Nama dan email wajib diisi");
            return;
        }
        String role = view.getRoleAdmin();
        model.tambah(new Pengelola(view.getNama(), view.getEmail(), role, model.getDeskripsiRole(role)));
        tampilData();
        view.clearForm();
    }

    private void hapus() {
        model.hapus(view.getSelectedRow());
        tampilData();
    }

    private void tampilData() {
        view.setTabelData(model.tampil());
    }
}
