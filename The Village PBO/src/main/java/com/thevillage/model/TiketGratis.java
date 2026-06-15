package com.thevillage.model;

public class TiketGratis extends Tiket {
    @Override
    public double hitungHarga() {
        return 0;
    }

    @Override
    public String getJenisTiket() {
        return "GRATIS";
    }
}
