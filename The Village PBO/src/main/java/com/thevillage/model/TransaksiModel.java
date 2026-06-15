package com.thevillage.model;

import com.thevillage.database.Koneksi;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;

public class TransaksiModel {
    public void tambahTransaksi(int idUser, Integer idTiket, Integer idProduk, int jumlah, double subtotal) throws Exception {
        Connection conn = Koneksi.getKoneksi();
        conn.setAutoCommit(false);

        try {
            String sqlTransaksi = "INSERT INTO transaksi(id_user,status_pembayaran,diskon,total_harga,is_paid) VALUES (?,?,?,?,?)";
            PreparedStatement psTransaksi = conn.prepareStatement(sqlTransaksi, Statement.RETURN_GENERATED_KEYS);
            psTransaksi.setInt(1, idUser);
            psTransaksi.setString(2, "PAID");
            psTransaksi.setDouble(3, 0);
            psTransaksi.setDouble(4, subtotal);
            psTransaksi.setInt(5, 1);
            psTransaksi.executeUpdate();

            ResultSet key = psTransaksi.getGeneratedKeys();
            key.next();
            int idTransaksi = key.getInt(1);

            String sqlDetail = "INSERT INTO detail_transaksi(id_transaksi,id_tiket,id_produk,jumlah,subtotal) VALUES (?,?,?,?,?)";
            PreparedStatement psDetail = conn.prepareStatement(sqlDetail);
            psDetail.setInt(1, idTransaksi);

            if (idTiket == null) {
                psDetail.setNull(2, java.sql.Types.INTEGER);
            } else {
                psDetail.setInt(2, idTiket);
            }

            if (idProduk == null) {
                psDetail.setNull(3, java.sql.Types.INTEGER);
            } else {
                psDetail.setInt(3, idProduk);
            }

            psDetail.setInt(4, jumlah);
            psDetail.setDouble(5, subtotal);
            psDetail.executeUpdate();

            String sqlPayment = "INSERT INTO payments(id_transaksi,id_payment_method,jumlah_bayar,status_payment,kode_pembayaran) VALUES (?,?,?,?,?)";
            PreparedStatement psPayment = conn.prepareStatement(sqlPayment);
            psPayment.setInt(1, idTransaksi);
            psPayment.setInt(2, 1);
            psPayment.setDouble(3, subtotal);
            psPayment.setString(4, "PAID");
            psPayment.setString(5, "DEMO-" + idTransaksi);
            psPayment.executeUpdate();

            conn.commit();
            psPayment.close();
            psDetail.close();
            psTransaksi.close();
        } catch (Exception e) {
            conn.rollback();
            throw e;
        } finally {
            conn.setAutoCommit(true);
            conn.close();
        }
    }

    public ArrayList<Transaksi> tampil() throws Exception {
        ArrayList<Transaksi> list = new ArrayList<>();
        String sql = "SELECT * FROM transaksi ORDER BY id_transaksi DESC";
        Connection conn = Koneksi.getKoneksi();
        PreparedStatement ps = conn.prepareStatement(sql);
        ResultSet rs = ps.executeQuery();

        while (rs.next()) {
            Transaksi t = new Transaksi();
            t.setIdTransaksi(rs.getInt("id_transaksi"));
            t.setIdUser(rs.getInt("id_user"));
            t.setTanggalTransaksi(rs.getString("tanggal_transaksi"));
            t.setStatusPembayaran(rs.getString("status_pembayaran"));
            t.setTotalHarga(rs.getDouble("total_harga"));
            t.setIsPaid(rs.getInt("is_paid"));
            list.add(t);
        }

        rs.close();
        ps.close();
        conn.close();
        return list;
    }
}
