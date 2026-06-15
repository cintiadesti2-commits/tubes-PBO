package com.thevillage.model;

public class LaporanEvent {
    private int idEvent;
    private String namaEvent;
    private int jumlahTransaksi;
    private double totalPendapatan;
    private double rataRating;
    private int jumlahFeedback;

    public LaporanEvent(int idEvent, String namaEvent, int jumlahTransaksi, double totalPendapatan, double rataRating, int jumlahFeedback) {
        this.idEvent = idEvent;
        this.namaEvent = namaEvent;
        this.jumlahTransaksi = jumlahTransaksi;
        this.totalPendapatan = totalPendapatan;
        this.rataRating = rataRating;
        this.jumlahFeedback = jumlahFeedback;
    }

    public int getIdEvent() {
        return idEvent;
    }

    public String getNamaEvent() {
        return namaEvent;
    }

    public int getJumlahTransaksi() {
        return jumlahTransaksi;
    }

    public double getTotalPendapatan() {
        return totalPendapatan;
    }

    public double getRataRating() {
        return rataRating;
    }

    public int getJumlahFeedback() {
        return jumlahFeedback;
    }
}
