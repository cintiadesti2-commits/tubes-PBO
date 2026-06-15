package com.thevillage.model;

import java.util.ArrayList;

public class PengelolaModel {
    private ArrayList<Pengelola> daftar;

    public PengelolaModel() {
        daftar = new ArrayList<>();
        daftar.add(new Pengelola("Naufal Rafif", "odri.naufal@gmail.com", "TICKET_ADMIN", "Lihat & kelola tiket peserta"));
        daftar.add(new Pengelola("Cintia Desti", "cintia@example.com", "PAYMENT_ADMIN", "Lihat & kelola pembayaran"));
        daftar.add(new Pengelola("Farelino", "farel@example.com", "CONTENT_ADMIN", "Bantu kelola konten event"));
    }

    public ArrayList<Pengelola> tampil() { return daftar; }

    public void tambah(Pengelola p) { daftar.add(p); }

    public void hapus(int index) {
        if (index >= 0 && index < daftar.size()) {
            daftar.remove(index);
        }
    }

    public String getDeskripsiRole(String role) {
        if (role.equals("TICKET_ADMIN")) return "Lihat & kelola tiket peserta";
        if (role.equals("PAYMENT_ADMIN")) return "Lihat & kelola pembayaran";
        if (role.equals("TRAFFIC_ADMIN")) return "Lihat traffic & CCTV";
        if (role.equals("CONTENT_ADMIN")) return "Bantu kelola konten event";
        return "Hanya melihat overview";
    }
}
