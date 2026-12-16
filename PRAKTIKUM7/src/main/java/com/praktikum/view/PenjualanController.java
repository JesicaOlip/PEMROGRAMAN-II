package com.praktikum.view;

import com.praktikum.model.Penjualan;
import java.math.BigDecimal;
import java.sql.SQLException;

class PenjualanController {
    private final PenjualanView view;
    private final DataAplikasi data;

    PenjualanController(PenjualanView view, DataAplikasi data) {
        this.view = view;
        this.data = data;

        view.jumlah.textProperty().addListener((obs, lama, baru) -> hitungTotal());
        view.buku.valueProperty().addListener((obs, lama, baru) -> hitungTotal());
        view.tabel.getSelectionModel().selectedItemProperty()
                .addListener((obs, lama, baru) -> {
                    if (baru != null) {
                        view.pelanggan.setValue(data.cariPelanggan(baru.getPelangganId()));
                        view.buku.setValue(data.cariBuku(baru.getBukuId()));
                        view.jumlah.setText(String.valueOf(baru.getJumlah()));
                        view.tanggal.setValue(baru.getTanggal());
                        view.totalHarga.setText(baru.getTotalHarga().toPlainString());
                    }
                });

        view.add.setOnAction(e -> TampilanUtil.proses(() -> simpan(false)));
        view.edit.setOnAction(e -> TampilanUtil.proses(() -> simpan(true)));
        view.delete.setOnAction(e -> TampilanUtil.proses(this::hapus));
    }

    private void hitungTotal() {
        try {
            int jumlah = Integer.parseInt(view.jumlah.getText().trim());
            if (view.buku.getValue() == null || jumlah <= 0) {
                view.totalHarga.clear();
                return;
            }
            BigDecimal total = view.buku.getValue().getHarga()
                    .multiply(BigDecimal.valueOf(jumlah));
            view.totalHarga.setText(total.toPlainString());
        } catch (NumberFormatException e) {
            view.totalHarga.clear();
        }
    }

    private void simpan(boolean edit) throws SQLException {
        Penjualan dipilih = view.tabel.getSelectionModel().getSelectedItem();
        if (edit && dipilih == null) {
            throw new IllegalArgumentException("Pilih penjualan yang ingin diedit.");
        }
        if (view.pelanggan.getValue() == null || view.buku.getValue() == null
                || view.tanggal.getValue() == null || view.jumlah.getText().isBlank()) {
            throw new IllegalArgumentException("Lengkapi data penjualan.");
        }

        int jumlah = Integer.parseInt(view.jumlah.getText().trim());
        if (jumlah <= 0) {
            throw new IllegalArgumentException("Jumlah harus lebih dari 0.");
        }
        BigDecimal total = view.buku.getValue().getHarga()
                .multiply(BigDecimal.valueOf(jumlah));
        if (total.compareTo(new BigDecimal("999999999999.99")) > 0) {
            throw new IllegalArgumentException("Total harga terlalu besar.");
        }

        int id = edit ? dipilih.getPenjualanId() : 0;
        Penjualan p = new Penjualan(id, jumlah, total, view.tanggal.getValue(),
                view.pelanggan.getValue().getPelangganId(),
                view.buku.getValue().getBukuId());
        if (edit) {
            data.penjualanDAO.update(p);
        } else {
            data.penjualanDAO.insert(p);
        }
        data.refresh();
        view.bersihkan();
    }

    private void hapus() throws SQLException {
        Penjualan p = view.tabel.getSelectionModel().getSelectedItem();
        if (p == null) {
            throw new IllegalArgumentException("Pilih penjualan yang ingin dihapus.");
        }
        data.penjualanDAO.delete(p.getPenjualanId());
        data.refresh();
        view.bersihkan();
    }
}