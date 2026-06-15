package com.thevillage.controller;

import com.thevillage.model.TransaksiModel;
import com.thevillage.view.TransaksiPanel;
import javax.swing.JOptionPane;

public class TransaksiController {

    private TransaksiPanel view;
    private TransaksiModel model;

    public TransaksiController(TransaksiPanel view) {
        this.view = view;
        this.model = new TransaksiModel();
        this.view.addSimpanListener(e -> simpan());
        this.view.addRefreshListener(e -> tampilData());
        tampilData();
    }

    private void simpan() {
        try {
            Integer idTiket = view.getIdTiket().isEmpty() ? null : Integer.parseInt(view.getIdTiket());
            Integer idProduk = view.getIdProduk().isEmpty() ? null : Integer.parseInt(view.getIdProduk());
            model.tambahTransaksi(Integer.parseInt(view.getIdUser()), idTiket, idProduk, Integer.parseInt(view.getJumlah()), Double.parseDouble(view.getSubtotal()));
            tampilData();
            JOptionPane.showMessageDialog(view, "Transaksi berhasil disimpan");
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
