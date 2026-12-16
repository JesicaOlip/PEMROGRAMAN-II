package com.praktikum.view;

import com.praktikum.model.Buku;
import java.math.BigDecimal;
import java.sql.SQLException;

class BukuController {
    private final BukuView view;
    private final DataAplikasi data;

    BukuController(BukuView view, DataAplikasi data) {
        this.view = view;
        this.data = data;
        view.tabel.getSelectionModel().selectedItemProperty()
                .addListener((obs, lama, baru) -> {
                    if (baru != null) {
                        view.judul.setText(baru.getJudul());
                        view.penulis.setText(baru.getPenulis());
                        view.harga.setText(baru.getHarga().toPlainString());
                        view.stok.setText(String.valueOf(baru.getStok()));
                    }
                });

        view.add.setOnAction(e -> TampilanUtil.proses(() -> simpan(false)));
        view.edit.setOnAction(e -> TampilanUtil.proses(() -> simpan(true)));
        view.delete.setOnAction(e -> TampilanUtil.proses(this::hapus));
    }

    private void simpan(boolean edit) throws SQLException {
        Buku dipilih = view.tabel.getSelectionModel().getSelectedItem();
        if (edit && dipilih == null) {
            throw new IllegalArgumentException("Pilih buku yang ingin diedit.");
        }

        String judul = view.judul.getText().trim();
        String penulis = view.penulis.getText().trim();
        if (judul.isBlank() || penulis.isBlank()
                || view.harga.getText().isBlank() || view.stok.getText().isBlank()) {
            throw new IllegalArgumentException("Semua kolom harus diisi.");
        }
        if (judul.length() > 150 || penulis.length() > 100) {
            throw new IllegalArgumentException("Judul atau nama penulis terlalu panjang.");
        }

        BigDecimal harga = new BigDecimal(view.harga.getText().trim());
        int stok = Integer.parseInt(view.stok.getText().trim());
        if (harga.signum() < 0 || stok < 0) {
            throw new IllegalArgumentException("Harga dan stok tidak boleh negatif.");
        }
        if (harga.scale() > 2 || harga.compareTo(new BigDecimal("9999999999.99")) > 0) {
            throw new IllegalArgumentException("Harga melebihi format DECIMAL(12,2).");
        }

        int id = edit ? dipilih.getBukuId() : 0;
        Buku b = new Buku(id, judul, penulis, harga, stok);
        if (edit) {
            data.bukuDAO.update(b);
        } else {
            data.bukuDAO.insert(b);
        }
        data.refresh();
        view.bersihkan();
    }

    private void hapus() throws SQLException {
        Buku b = view.tabel.getSelectionModel().getSelectedItem();
        if (b == null) {
            throw new IllegalArgumentException("Pilih buku yang ingin dihapus.");
        }
        data.bukuDAO.delete(b.getBukuId());
        data.refresh();
        view.bersihkan();
    }
}