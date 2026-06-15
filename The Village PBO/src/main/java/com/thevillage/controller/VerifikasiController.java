package com.thevillage.controller;

import com.thevillage.model.EventModel;
import com.thevillage.view.EventPanel;
import com.thevillage.view.VerifikasiPanel;
import javax.swing.JOptionPane;

public class VerifikasiController {

    private VerifikasiPanel view;
    private EventPanel eventPanel;
    private EventModel model;

    public VerifikasiController(VerifikasiPanel view, EventPanel eventPanel) {
        this.view = view;
        this.eventPanel = eventPanel;
        this.model = new EventModel();
        this.view.addApproveListener(e -> ubahStatus("APPROVED"));
        this.view.addRejectListener(e -> ubahStatus("REJECTED"));
        this.view.addRefreshListener(e -> tampilData());
        tampilData();
    }

    private void ubahStatus(String status) {
        try {
            if (view.getSelectedIdEvent().isEmpty()) {
                JOptionPane.showMessageDialog(view, "Pilih event terlebih dahulu");
                return;
            }
            model.ubahStatus(Integer.parseInt(view.getSelectedIdEvent()), status);
            tampilData();
            eventPanel.setTabelData(model.tampil());
            JOptionPane.showMessageDialog(view, "Status event menjadi " + status);
        } catch (Exception e) {
            JOptionPane.showMessageDialog(view, e.getMessage());
        }
    }

    private void tampilData() {
        try {
            view.setTabelData(model.tampilPending());
        } catch (Exception e) {
            JOptionPane.showMessageDialog(view, e.getMessage());
        }
    }
}
