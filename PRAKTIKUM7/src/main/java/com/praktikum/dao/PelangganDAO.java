package com.praktikum.dao;

import com.praktikum.database.KoneksiDB;
import com.praktikum.model.Pelanggan;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import java.sql.*;

public class PelangganDAO {

    public ObservableList<Pelanggan> getAll() throws SQLException {
        ObservableList<Pelanggan> data =
                FXCollections.observableArrayList();

        String sql = "SELECT * FROM pelanggan ORDER BY pelanggan_id";

        try (Connection conn = KoneksiDB.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                data.add(new Pelanggan(
                        rs.getInt("pelanggan_id"),
                        rs.getString("nama"),
                        rs.getString("email"),
                        rs.getString("telepon")
                ));
            }
        }

        return data;
    }

    public void insert(Pelanggan p) throws SQLException {
        String sql = "INSERT INTO pelanggan "
                + "(nama, email, telepon) VALUES (?, ?, ?)";

        try (Connection conn = KoneksiDB.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, p.getNama());
            ps.setString(2, p.getEmail());
            ps.setString(3, p.getTelepon());
            ps.executeUpdate();
        }
    }

    public void update(Pelanggan p) throws SQLException {
        String sql = "UPDATE pelanggan SET nama=?, email=?, "
                + "telepon=? WHERE pelanggan_id=?";

        try (Connection conn = KoneksiDB.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, p.getNama());
            ps.setString(2, p.getEmail());
            ps.setString(3, p.getTelepon());
            ps.setInt(4, p.getPelangganId());
            ps.executeUpdate();
        }
    }

    public void delete(int id) throws SQLException {
        String sql = "DELETE FROM pelanggan WHERE pelanggan_id=?";

        try (Connection conn = KoneksiDB.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);
            ps.executeUpdate();
        }
    }
}