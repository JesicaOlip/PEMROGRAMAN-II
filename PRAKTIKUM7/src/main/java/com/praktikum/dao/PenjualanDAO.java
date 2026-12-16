package com.praktikum.dao;

import com.praktikum.database.KoneksiDB;
import com.praktikum.model.Penjualan;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import java.sql.*;

public class PenjualanDAO {

    public ObservableList<Penjualan> getAll() throws SQLException {
        ObservableList<Penjualan> data =
                FXCollections.observableArrayList();

        String sql = "SELECT * FROM penjualan";

        try (Connection conn = KoneksiDB.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                data.add(new Penjualan(
                        rs.getInt("penjualan_id"),
                        rs.getInt("jumlah"),
                        rs.getBigDecimal("total_harga"),
                        rs.getDate("tanggal").toLocalDate(),
                        rs.getInt("pelanggan_id"),
                        rs.getInt("buku_id")
                ));
            }
        }

        return data;
    }

    public void insert(Penjualan p) throws SQLException {
        String sql = "INSERT INTO penjualan "
                + "(jumlah, total_harga, tanggal, pelanggan_id, buku_id) "
                + "VALUES (?, ?, ?, ?, ?)";

        try (Connection conn = KoneksiDB.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, p.getJumlah());
            ps.setBigDecimal(2, p.getTotalHarga());
            ps.setDate(3, Date.valueOf(p.getTanggal()));
            ps.setInt(4, p.getPelangganId());
            ps.setInt(5, p.getBukuId());
            ps.executeUpdate();
        }
    }

    public void update(Penjualan p) throws SQLException {
        String sql = "UPDATE penjualan SET jumlah=?, "
                + "total_harga=?, tanggal=?, pelanggan_id=?, "
                + "buku_id=? WHERE penjualan_id=?";

        try (Connection conn = KoneksiDB.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, p.getJumlah());
            ps.setBigDecimal(2, p.getTotalHarga());
            ps.setDate(3, Date.valueOf(p.getTanggal()));
            ps.setInt(4, p.getPelangganId());
            ps.setInt(5, p.getBukuId());
            ps.setInt(6, p.getPenjualanId());
            ps.executeUpdate();
        }
    }

    public void delete(int id) throws SQLException {
        String sql = "DELETE FROM penjualan WHERE penjualan_id=?";

        try (Connection conn = KoneksiDB.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);
            ps.executeUpdate();
        }
    }
}