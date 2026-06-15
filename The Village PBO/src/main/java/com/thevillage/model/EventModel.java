package com.thevillage.model;

import com.thevillage.database.Koneksi;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;

public class EventModel implements OperasiCrud<Event> {
    @Override
    public void tambah(Event e) throws Exception {
        String sql = "INSERT INTO events(id_desa,id_category,id_lokasi,nama_event,deskripsi,tanggal_mulai,tanggal_selesai,jenis_event,status_event,visibility_type,max_peserta) VALUES (?,?,?,?,?,?,?,?,?,?,?)";
        Connection conn = Koneksi.getKoneksi();
        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setInt(1, e.getIdDesa());
        ps.setInt(2, e.getIdCategory());
        ps.setInt(3, e.getIdLokasi());
        ps.setString(4, e.getNamaEvent());
        ps.setString(5, e.getDeskripsi());
        ps.setString(6, e.getTanggalMulai());
        ps.setString(7, e.getTanggalSelesai());
        ps.setString(8, e.getJenisEvent());
        ps.setString(9, e.getStatusEvent());
        ps.setString(10, e.getVisibilityType());
        ps.setInt(11, e.getMaxPeserta());
        ps.executeUpdate();
        ps.close();
        conn.close();
    }

    @Override
    public void ubah(Event e) throws Exception {
        String sql = "UPDATE events SET id_desa=?, id_category=?, id_lokasi=?, nama_event=?, deskripsi=?, tanggal_mulai=?, tanggal_selesai=?, jenis_event=?, status_event=?, visibility_type=?, max_peserta=? WHERE id_event=?";
        Connection conn = Koneksi.getKoneksi();
        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setInt(1, e.getIdDesa());
        ps.setInt(2, e.getIdCategory());
        ps.setInt(3, e.getIdLokasi());
        ps.setString(4, e.getNamaEvent());
        ps.setString(5, e.getDeskripsi());
        ps.setString(6, e.getTanggalMulai());
        ps.setString(7, e.getTanggalSelesai());
        ps.setString(8, e.getJenisEvent());
        ps.setString(9, e.getStatusEvent());
        ps.setString(10, e.getVisibilityType());
        ps.setInt(11, e.getMaxPeserta());
        ps.setInt(12, e.getIdEvent());
        ps.executeUpdate();
        ps.close();
        conn.close();
    }

    @Override
    public void hapus(int id) throws Exception {
        String sql = "DELETE FROM events WHERE id_event=?";
        Connection conn = Koneksi.getKoneksi();
        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setInt(1, id);
        ps.executeUpdate();
        ps.close();
        conn.close();
    }

    @Override
    public ArrayList<Event> tampil() throws Exception {
        ArrayList<Event> list = new ArrayList<>();
        String sql = "SELECT * FROM events ORDER BY id_event DESC";
        Connection conn = Koneksi.getKoneksi();
        PreparedStatement ps = conn.prepareStatement(sql);
        ResultSet rs = ps.executeQuery();

        while (rs.next()) {
            Event e = new Event();
            e.setIdEvent(rs.getInt("id_event"));
            e.setIdDesa(rs.getInt("id_desa"));
            e.setIdCategory(rs.getInt("id_category"));
            e.setIdLokasi(rs.getInt("id_lokasi"));
            e.setNamaEvent(rs.getString("nama_event"));
            e.setDeskripsi(rs.getString("deskripsi"));
            e.setTanggalMulai(rs.getString("tanggal_mulai"));
            e.setTanggalSelesai(rs.getString("tanggal_selesai"));
            e.setJenisEvent(rs.getString("jenis_event"));
            e.setStatusEvent(rs.getString("status_event"));
            e.setVisibilityType(rs.getString("visibility_type"));
            e.setMaxPeserta(rs.getInt("max_peserta"));
            list.add(e);
        }

        rs.close();
        ps.close();
        conn.close();
        return list;
    }

    public ArrayList<Event> tampilPending() throws Exception {
        ArrayList<Event> list = new ArrayList<>();
        String sql = "SELECT * FROM events WHERE status_event='PENDING' ORDER BY id_event DESC";
        Connection conn = Koneksi.getKoneksi();
        PreparedStatement ps = conn.prepareStatement(sql);
        ResultSet rs = ps.executeQuery();

        while (rs.next()) {
            Event e = new Event();
            e.setIdEvent(rs.getInt("id_event"));
            e.setIdDesa(rs.getInt("id_desa"));
            e.setIdCategory(rs.getInt("id_category"));
            e.setIdLokasi(rs.getInt("id_lokasi"));
            e.setNamaEvent(rs.getString("nama_event"));
            e.setDeskripsi(rs.getString("deskripsi"));
            e.setTanggalMulai(rs.getString("tanggal_mulai"));
            e.setTanggalSelesai(rs.getString("tanggal_selesai"));
            e.setJenisEvent(rs.getString("jenis_event"));
            e.setStatusEvent(rs.getString("status_event"));
            e.setVisibilityType(rs.getString("visibility_type"));
            e.setMaxPeserta(rs.getInt("max_peserta"));
            list.add(e);
        }

        rs.close();
        ps.close();
        conn.close();
        return list;
    }

    public void ubahStatus(int idEvent, String status) throws Exception {
        String sql = "UPDATE events SET status_event=? WHERE id_event=?";
        Connection conn = Koneksi.getKoneksi();
        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setString(1, status);
        ps.setInt(2, idEvent);
        ps.executeUpdate();
        ps.close();
        conn.close();
    }
}
