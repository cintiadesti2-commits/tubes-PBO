package com.thevillage.controller;

import com.thevillage.model.EventModel;
import com.thevillage.model.ProdukModel;
import com.thevillage.model.TransaksiModel;
import com.thevillage.view.OverviewPanel;

public class OverviewController {

    private OverviewPanel view;

    public OverviewController(OverviewPanel view) {
        this.view = view;
        tampilData();
    }

    private void tampilData() {
        try {
            int totalEvent = new EventModel().tampil().size();
            int totalPending = new EventModel().tampilPending().size();
            int totalProduk = new ProdukModel().tampil().size();
            int totalTransaksi = new TransaksiModel().tampil().size();
            view.setStats(totalTransaksi, totalEvent, totalProduk, totalPending);
        } catch (Exception e) {
            view.setStats(0, 0, 0, 0);
        }
    }
}
