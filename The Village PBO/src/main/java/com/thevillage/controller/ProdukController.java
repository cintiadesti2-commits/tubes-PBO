package com.thevillage.controller;

import com.thevillage.model.Produk;
import com.thevillage.model.ProdukModel;
import com.thevillage.view.ProdukPanel;
import javax.swing.JOptionPane;

public class ProdukController {

    private ProdukPanel view;
    private ProdukModel model;

    public ProdukController(ProdukPanel view) {
        this.view = view;
        this.model = new ProdukModel();
        this.view.addSimpanListener(e -> simpan());
        this.view.addUpdateListener(e -> update());
        this.view.addDeleteListener(e -> delete());
        this.view.addClearListener(e -> view.clearForm());
        tampilData();
    }

    private Produk ambilDataForm() {
        Produk p = new Produk();
        if (!view.getIdProduk().isEmpty()) {
            p.setIdProduk(Integer.parseInt(view.getIdProduk()));
        }
        p.setIdEvent(Integer.parseInt(view.getIdEvent()));
        p.setNamaProduk(view.getNamaProduk());
        p.setHargaProduk(Double.parseDouble(view.getHargaProduk()));
        p.setStok(Integer.parseInt(view.getStok()));
        p.setDeskripsi(view.getDeskripsi());
        return p;
    }

    private void simpan() {
        try {
            model.tambah(ambilDataForm());
            tampilData();
            view.clearForm();
            JOptionPane.showMessageDialog(view, "Produk berhasil disimpan");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(view, e.getMessage());
        }
    }

    private void update() {
        try {
            model.ubah(ambilDataForm());
            tampilData();
            view.clearForm();
            JOptionPane.showMessageDialog(view, "Produk berhasil diupdate");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(view, e.getMessage());
        }
    }

    private void delete() {
        try {
            model.hapus(Integer.parseInt(view.getIdProduk()));
            tampilData();
            view.clearForm();
            JOptionPane.showMessageDialog(view, "Produk berhasil dihapus");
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
