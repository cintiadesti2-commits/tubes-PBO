package com.thevillage.model;

import com.thevillage.database.Koneksi;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;

public class LaporanModel {
    public ArrayList<LaporanEvent> tampilLaporan() throws Exception {
        ArrayList<LaporanEvent> list = new ArrayList<>();

        String sql = """
                SELECT
                    e.id_event,
                    e.nama_event,
                    COUNT(DISTINCT tr.id_transaksi) AS jumlah_transaksi,
                    COALESCE(SUM(dt.subtotal), 0) AS total_pendapatan,
                    COALESCE(AVG(r.rate), 0) AS rata_rating,
                    COUNT(DISTINCT f.id_feedback) AS jumlah_feedback
                FROM events e
                LEFT JOIN tiket tk ON e.id_event = tk.id_event
                LEFT JOIN detail_transaksi dt ON tk.id_tiket = dt.id_tiket
                LEFT JOIN transaksi tr ON dt.id_transaksi = tr.id_transaksi
                LEFT JOIN ratings r ON e.id_event = r.id_event
                LEFT JOIN feedback f ON e.id_event = f.id_event
                GROUP BY e.id_event, e.nama_event
                ORDER BY e.id_event DESC
                """;

        Connection conn = Koneksi.getKoneksi();
        PreparedStatement ps = conn.prepareStatement(sql);
        ResultSet rs = ps.executeQuery();

        while (rs.next()) {
            LaporanEvent l = new LaporanEvent(
                    rs.getInt("id_event"),
                    rs.getString("nama_event"),
                    rs.getInt("jumlah_transaksi"),
                    rs.getDouble("total_pendapatan"),
                    rs.getDouble("rata_rating"),
                    rs.getInt("jumlah_feedback")
            );
            list.add(l);
        }

        rs.close();
        ps.close();
        conn.close();
        return list;
    }
}
