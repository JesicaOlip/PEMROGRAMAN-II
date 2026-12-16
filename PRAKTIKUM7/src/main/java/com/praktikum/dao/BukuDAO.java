package com.praktikum.dao;

import com.praktikum.database.KoneksiDB;
import com.praktikum.model.Buku;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import java.sql.*;

public class BukuDAO {

    public ObservableList<Buku> getAll() throws SQLException {
        ObservableList<Buku> data =
                FXCollections.observableArrayList();

        String sql = "SELECT * FROM buku ORDER BY buku_id";

        try (Connection conn = KoneksiDB.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                data.add(new Buku(
                        rs.getInt("buku_id"),
                        rs.getString("judul"),
                        rs.getString("penulis"),
                        rs.getBigDecimal("harga"),
                        rs.getInt("stok")
                ));
            }
        }

        return data;
    }

    public void insert(Buku b) throws SQLException {
        String sql = "INSERT INTO buku "
                + "(judul, penulis, harga, stok) VALUES (?, ?, ?, ?)";

        try (Connection conn = KoneksiDB.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, b.getJudul());
            ps.setString(2, b.getPenulis());
            ps.setBigDecimal(3, b.getHarga());
            ps.setInt(4, b.getStok());
            ps.executeUpdate();
        }
    }

    public void update(Buku b) throws SQLException {
        String sql = "UPDATE buku SET judul=?, penulis=?, "
                + "harga=?, stok=? WHERE buku_id=?";

        try (Connection conn = KoneksiDB.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, b.getJudul());
            ps.setString(2, b.getPenulis());
            ps.setBigDecimal(3, b.getHarga());
            ps.setInt(4, b.getStok());
            ps.setInt(5, b.getBukuId());
            ps.executeUpdate();
        }
    }

    public void delete(int id) throws SQLException {
        String sql = "DELETE FROM buku WHERE buku_id=?";

        try (Connection conn = KoneksiDB.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);
            ps.executeUpdate();
        }
    }
}