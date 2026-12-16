package com.praktikum.view;

import com.praktikum.model.Pelanggan;
import java.sql.SQLException;

class PelangganController {
    private final PelangganView view;
    private final DataAplikasi data;

    PelangganController(PelangganView view, DataAplikasi data) {
        this.view = view;
        this.data = data;
        view.tabel.getSelectionModel().selectedItemProperty()
                .addListener((obs, lama, baru) -> {
                    if (baru != null) {
                        view.nama.setText(baru.getNama());
                        view.email.setText(baru.getEmail());
                        view.telepon.setText(baru.getTelepon());
                    }
                });

        view.add.setOnAction(e -> TampilanUtil.proses(() -> simpan(false)));
        view.edit.setOnAction(e -> TampilanUtil.proses(() -> simpan(true)));
        view.delete.setOnAction(e -> TampilanUtil.proses(this::hapus));
    }

    private void simpan(boolean edit) throws SQLException {
        Pelanggan dipilih = view.tabel.getSelectionModel().getSelectedItem();
        if (edit && dipilih == null) {
            throw new IllegalArgumentException("Pilih pelanggan yang ingin diedit.");
        }

        String nama = view.nama.getText().trim();
        String email = view.email.getText().trim();
        String telepon = view.telepon.getText().trim();
        if (nama.isBlank() || email.isBlank() || telepon.isBlank()) {
            throw new IllegalArgumentException("Semua kolom harus diisi.");
        }
        if (!email.contains("@")) {
            throw new IllegalArgumentException("Format email tidak valid.");
        }
        if (nama.length() > 100 || email.length() > 100 || telepon.length() > 20) {
            throw new IllegalArgumentException("Data pelanggan terlalu panjang.");
        }

        int id = edit ? dipilih.getPelangganId() : 0;
        Pelanggan p = new Pelanggan(id, nama, email, telepon);
        if (edit) {
            data.pelangganDAO.update(p);
        } else {
            data.pelangganDAO.insert(p);
        }
        data.refresh();
        view.bersihkan();
    }

    private void hapus() throws SQLException {
        Pelanggan p = view.tabel.getSelectionModel().getSelectedItem();
        if (p == null) {
            throw new IllegalArgumentException("Pilih pelanggan yang ingin dihapus.");
        }
        data.pelangganDAO.delete(p.getPelangganId());
        data.refresh();
        view.bersihkan();
    }
}