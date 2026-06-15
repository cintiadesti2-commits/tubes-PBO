package com.thevillage.controller;

import com.thevillage.model.LaporanModel;
import com.thevillage.view.LaporanPanel;
import javax.swing.JOptionPane;

public class LaporanController {

    private LaporanPanel view;
    private LaporanModel model;

    public LaporanController(LaporanPanel view) {
        this.view = view;
        this.model = new LaporanModel();
        this.view.addRefreshListener(e -> tampilData());
        tampilData();
    }

    private void tampilData() {
        try {
            view.setTabelData(model.tampilLaporan());
        } catch (Exception e) {
            JOptionPane.showMessageDialog(view, e.getMessage());
        }
    }
}
