package com.thevillage.model;

import com.thevillage.database.Koneksi;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;

public class TiketModel implements OperasiCrud<Tiket> {
    @Override
    public void tambah(Tiket t) throws Exception {
        String sql = "INSERT INTO tiket(id_event,id_kategori_tiket,nama_tiket,harga_tiket,jenis_tiket,qty,tanggal_exp) VALUES (?,?,?,?,?,?,?)";
        Connection conn = Koneksi.getKoneksi();
        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setInt(1, t.getIdEvent());
        ps.setInt(2, t.getIdKategoriTiket());
        ps.setString(3, t.getNamaTiket());
        ps.setDouble(4, t.hitungHarga());
        ps.setString(5, t.getJenisTiket());
        ps.setInt(6, t.getQty());
        ps.setString(7, t.getTanggalExp());
        ps.executeUpdate();
        ps.close();
        conn.close();
    }

    @Override
    public void ubah(Tiket t) throws Exception {
        String sql = "UPDATE tiket SET id_event=?, id_kategori_tiket=?, nama_tiket=?, harga_tiket=?, jenis_tiket=?, qty=?, tanggal_exp=? WHERE id_tiket=?";
        Connection conn = Koneksi.getKoneksi();
        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setInt(1, t.getIdEvent());
        ps.setInt(2, t.getIdKategoriTiket());
        ps.setString(3, t.getNamaTiket());
        ps.setDouble(4, t.hitungHarga());
        ps.setString(5, t.getJenisTiket());
        ps.setInt(6, t.getQty());
        ps.setString(7, t.getTanggalExp());
        ps.setInt(8, t.getIdTiket());
        ps.executeUpdate();
        ps.close();
        conn.close();
    }

    @Override
    public void hapus(int id) throws Exception {
        String sql = "DELETE FROM tiket WHERE id_tiket=?";
        Connection conn = Koneksi.getKoneksi();
        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setInt(1, id);
        ps.executeUpdate();
        ps.close();
        conn.close();
    }

    @Override
    public ArrayList<Tiket> tampil() throws Exception {
        ArrayList<Tiket> list = new ArrayList<>();
        String sql = "SELECT * FROM tiket ORDER BY id_tiket DESC";
        Connection conn = Koneksi.getKoneksi();
        PreparedStatement ps = conn.prepareStatement(sql);
        ResultSet rs = ps.executeQuery();

        while (rs.next()) {
            Tiket t;
            if (rs.getString("jenis_tiket").equals("GRATIS")) {
                t = new TiketGratis();
            } else {
                t = new TiketBerbayar();
            }
            t.setIdTiket(rs.getInt("id_tiket"));
            t.setIdEvent(rs.getInt("id_event"));
            t.setIdKategoriTiket(rs.getInt("id_kategori_tiket"));
            t.setNamaTiket(rs.getString("nama_tiket"));
            t.setHargaTiket(rs.getDouble("harga_tiket"));
            t.setQty(rs.getInt("qty"));
            t.setTanggalExp(rs.getString("tanggal_exp"));
            list.add(t);
        }

        rs.close();
        ps.close();
        conn.close();
        return list;
    }
}
