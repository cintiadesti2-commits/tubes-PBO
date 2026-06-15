package com.thevillage.controller;

import com.thevillage.model.Event;
import com.thevillage.model.EventModel;
import com.thevillage.view.EventPanel;
import javax.swing.JOptionPane;

public class EventController {

    private EventPanel view;
    private EventModel model;

    public EventController(EventPanel view) {
        this.view = view;
        this.model = new EventModel();
        this.view.addSimpanListener(e -> simpan());
        this.view.addUpdateListener(e -> update());
        this.view.addDeleteListener(e -> delete());
        this.view.addClearListener(e -> view.clearForm());
        tampilData();
    }

    private Event ambilDataForm() {
        Event e = new Event();
        if (!view.getIdEvent().isEmpty()) {
            e.setIdEvent(Integer.parseInt(view.getIdEvent()));
        }
        e.setIdDesa(Integer.parseInt(view.getIdDesa()));
        e.setIdCategory(Integer.parseInt(view.getIdCategory()));
        e.setIdLokasi(Integer.parseInt(view.getIdLokasi()));
        e.setNamaEvent(view.getNamaEvent());
        e.setDeskripsi(view.getDeskripsi());
        e.setTanggalMulai(view.getTanggalMulai());
        e.setTanggalSelesai(view.getTanggalSelesai());
        e.setJenisEvent(view.getJenisEvent());
        e.setStatusEvent(view.getStatusEvent());
        e.setVisibilityType(view.getVisibilityType());
        e.setMaxPeserta(Integer.parseInt(view.getMaxPeserta()));
        return e;
    }

    private void simpan() {
        try {
            model.tambah(ambilDataForm());
            tampilData();
            view.clearForm();
            JOptionPane.showMessageDialog(view, "Event berhasil disimpan");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(view, e.getMessage());
        }
    }

    private void update() {
        try {
            model.ubah(ambilDataForm());
            tampilData();
            view.clearForm();
            JOptionPane.showMessageDialog(view, "Event berhasil diupdate");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(view, e.getMessage());
        }
    }

    private void delete() {
        try {
            model.hapus(Integer.parseInt(view.getIdEvent()));
            tampilData();
            view.clearForm();
            JOptionPane.showMessageDialog(view, "Event berhasil dihapus");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(view, e.getMessage());
        }
    }

    public void tampilData() {
        try {
            view.setTabelData(model.tampil());
        } catch (Exception e) {
            JOptionPane.showMessageDialog(view, e.getMessage());
        }
    }
}
