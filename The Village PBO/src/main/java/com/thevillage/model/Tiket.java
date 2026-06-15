package com.thevillage.model;

public abstract class Tiket {
    private int idTiket;
    private int idEvent;
    private int idKategoriTiket;
    private String namaTiket;
    private double hargaTiket;
    private int qty;
    private String tanggalExp;

    public abstract double hitungHarga();
    public abstract String getJenisTiket();

    public int getIdTiket() {
        return idTiket;
    }

    public void setIdTiket(int idTiket) {
        this.idTiket = idTiket;
    }

    public int getIdEvent() {
        return idEvent;
    }

    public void setIdEvent(int idEvent) {
        this.idEvent = idEvent;
    }

    public int getIdKategoriTiket() {
        return idKategoriTiket;
    }

    public void setIdKategoriTiket(int idKategoriTiket) {
        this.idKategoriTiket = idKategoriTiket;
    }

    public String getNamaTiket() {
        return namaTiket;
    }

    public void setNamaTiket(String namaTiket) {
        this.namaTiket = namaTiket;
    }

    public double getHargaTiket() {
        return hargaTiket;
    }

    public void setHargaTiket(double hargaTiket) {
        this.hargaTiket = hargaTiket;
    }

    public int getQty() {
        return qty;
    }

    public void setQty(int qty) {
        this.qty = qty;
    }

    public String getTanggalExp() {
        return tanggalExp;
    }

    public void setTanggalExp(String tanggalExp) {
        this.tanggalExp = tanggalExp;
    }
}
