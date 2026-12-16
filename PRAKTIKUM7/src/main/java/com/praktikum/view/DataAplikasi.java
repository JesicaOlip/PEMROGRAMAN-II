package com.praktikum.view;

import com.praktikum.dao.*;
import com.praktikum.model.*;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import java.sql.SQLException;

public class DataAplikasi {
    final PelangganDAO pelangganDAO = new PelangganDAO();
    final BukuDAO bukuDAO = new BukuDAO();
    final PenjualanDAO penjualanDAO = new PenjualanDAO();

    final ObservableList<Pelanggan> pelanggan =
            FXCollections.observableArrayList();
    final ObservableList<Buku> buku =
            FXCollections.observableArrayList();
    final ObservableList<Penjualan> penjualan =
            FXCollections.observableArrayList();

    public void refresh() throws SQLException {
        ObservableList<Pelanggan> p = pelangganDAO.getAll();
        ObservableList<Buku> b = bukuDAO.getAll();
        ObservableList<Penjualan> j = penjualanDAO.getAll();

        pelanggan.setAll(p);
        buku.setAll(b);
        penjualan.setAll(j);
    }

    Pelanggan cariPelanggan(int id) {
        for (Pelanggan p : pelanggan) {
            if (p.getPelangganId() == id) {
                return p;
            }
        }
        return null;
    }

    Buku cariBuku(int id) {
        for (Buku b : buku) {
            if (b.getBukuId() == id) {
                return b;
            }
        }
        return null;
    }

    String namaPelanggan(int id) {
        Pelanggan p = cariPelanggan(id);
        return p == null ? "-" : p.getNama();
    }

    String judulBuku(int id) {
        Buku b = cariBuku(id);
        return b == null ? "-" : b.getJudul();
    }
}