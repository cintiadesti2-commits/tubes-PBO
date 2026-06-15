package com.thevillage.model;

public class TiketBerbayar extends Tiket {
    @Override
    public double hitungHarga() {
        return getHargaTiket();
    }

    @Override
    public String getJenisTiket() {
        return "BERBAYAR";
    }
}
