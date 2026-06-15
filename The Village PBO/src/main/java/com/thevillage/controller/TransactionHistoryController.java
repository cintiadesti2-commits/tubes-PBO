package com.thevillage.controller;

import com.thevillage.model.TransaksiModel;
import com.thevillage.view.TransactionHistoryPanel;
import javax.swing.JOptionPane;

public class TransactionHistoryController {

    private TransactionHistoryPanel view;
    private TransaksiModel model;

    public TransactionHistoryController(TransactionHistoryPanel view) {
        this.view = view;
        this.model = new TransaksiModel();
        this.view.addRefreshListener(e -> tampilData());
        tampilData();
    }

    private void tampilData() {
        try {
            view.setTabelData(model.tampil());
        } catch (Exception e) {
            JOptionPane.showMessageDialog(view, e.getMessage());
        }
    }
}
