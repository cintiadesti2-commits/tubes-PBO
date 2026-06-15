package com.thevillage.controller;

import com.thevillage.model.Tiket;
import com.thevillage.model.TiketBerbayar;
import com.thevillage.model.TiketGratis;
import com.thevillage.model.TiketModel;
import com.thevillage.view.TiketPanel;
import javax.swing.JOptionPane;

public class TiketController {

    private TiketPanel view;
    private TiketModel model;

    public TiketController(TiketPanel view) {
        this.view = view;
        this.model = new TiketModel();
        this.view.addSimpanListener(e -> simpan());
        this.view.addUpdateListener(e -> update());
        this.view.addDeleteListener(e -> delete());
        this.view.addClearListener(e -> view.clearForm());
        tampilData();
    }

    private Tiket ambilDataForm() {
        Tiket t = view.getJenisTiket().equals("GRATIS") ? new TiketGratis() : new TiketBerbayar();
        if (!view.getIdTiket().isEmpty()) {
            t.setIdTiket(Integer.parseInt(view.getIdTiket()));
        }
        t.setIdEvent(Integer.parseInt(view.getIdEvent()));
        t.setIdKategoriTiket(Integer.parseInt(view.getIdKategoriTiket()));
        t.setNamaTiket(view.getNamaTiket());
        t.setHargaTiket(Double.parseDouble(view.getHargaTiket()));
        t.setQty(Integer.parseInt(view.getQty()));
        t.setTanggalExp(view.getTanggalExp());
        return t;
    }

    private void simpan() {
        try {
            model.tambah(ambilDataForm());
            tampilData();
            view.clearForm();
            JOptionPane.showMessageDialog(view, "Tiket berhasil disimpan");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(view, e.getMessage());
        }
    }

    private void update() {
        try {
            model.ubah(ambilDataForm());
            tampilData();
            view.clearForm();
            JOptionPane.showMessageDialog(view, "Tiket berhasil diupdate");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(view, e.getMessage());
        }
    }

    private void delete() {
        try {
            model.hapus(Integer.parseInt(view.getIdTiket()));
            tampilData();
            view.clearForm();
            JOptionPane.showMessageDialog(view, "Tiket berhasil dihapus");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(view, e.getMessage());
        }
    }

    private void tampilData() {
        try {
            view.setTabelData(model.tampil());
        } catch (Exception e) {
            JOptionPane.showMessageDialog(view, e.getMessage());
        }
    }
}
