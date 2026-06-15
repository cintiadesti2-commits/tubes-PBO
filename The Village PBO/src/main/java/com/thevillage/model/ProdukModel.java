package com.thevillage.model;

import com.thevillage.database.Koneksi;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;

public class ProdukModel implements OperasiCrud<Produk> {
    @Override
    public void tambah(Produk p) throws Exception {
        String sql = "INSERT INTO produk_event(id_event,nama_produk,harga_produk,stok,deskripsi,gambar_produk) VALUES (?,?,?,?,?,?)";
        Connection conn = Koneksi.getKoneksi();
        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setInt(1, p.getIdEvent());
        ps.setString(2, p.getNamaProduk());
        ps.setDouble(3, p.getHargaProduk());
        ps.setInt(4, p.getStok());
        ps.setString(5, p.getDeskripsi());
        ps.setString(6, "");
        ps.executeUpdate();
        ps.close();
        conn.close();
    }

    @Override
    public void ubah(Produk p) throws Exception {
        String sql = "UPDATE produk_event SET id_event=?, nama_produk=?, harga_produk=?, stok=?, deskripsi=? WHERE id_produk=?";
        Connection conn = Koneksi.getKoneksi();
        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setInt(1, p.getIdEvent());
        ps.setString(2, p.getNamaProduk());
        ps.setDouble(3, p.getHargaProduk());
        ps.setInt(4, p.getStok());
        ps.setString(5, p.getDeskripsi());
        ps.setInt(6, p.getIdProduk());
        ps.executeUpdate();
        ps.close();
        conn.close();
    }

    @Override
    public void hapus(int id) throws Exception {
        String sql = "DELETE FROM produk_event WHERE id_produk=?";
        Connection conn = Koneksi.getKoneksi();
        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setInt(1, id);
        ps.executeUpdate();
        ps.close();
        conn.close();
    }

    @Override
    public ArrayList<Produk> tampil() throws Exception {
        ArrayList<Produk> list = new ArrayList<>();
        String sql = "SELECT * FROM produk_event ORDER BY id_produk DESC";
        Connection conn = Koneksi.getKoneksi();
        PreparedStatement ps = conn.prepareStatement(sql);
        ResultSet rs = ps.executeQuery();

        while (rs.next()) {
            Produk p = new Produk();
            p.setIdProduk(rs.getInt("id_produk"));
            p.setIdEvent(rs.getInt("id_event"));
            p.setNamaProduk(rs.getString("nama_produk"));
            p.setHargaProduk(rs.getDouble("harga_produk"));
            p.setStok(rs.getInt("stok"));
            p.setDeskripsi(rs.getString("deskripsi"));
            list.add(p);
        }

        rs.close();
        ps.close();
        conn.close();
        return list;
    }
}
