package com.praktikum.view;

import com.praktikum.model.*;
import javafx.beans.property.ReadOnlyStringWrapper;
import javafx.scene.control.*;
import javafx.scene.layout.GridPane;
import java.time.LocalDate;

public class PenjualanView extends Tab {
    final ComboBox<Pelanggan> pelanggan = new ComboBox<>();
    final ComboBox<Buku> buku = new ComboBox<>();
    final TextField jumlah = new TextField();
    final TextField totalHarga = new TextField();
    final DatePicker tanggal = new DatePicker(LocalDate.now());
    final TableView<Penjualan> tabel = new TableView<>();
    final Button add = new Button("Add");
    final Button edit = new Button("Edit");
    final Button delete = new Button("Delete");

    public PenjualanView(DataAplikasi data) {
        super("Data Penjualan");
        pelanggan.setItems(data.pelanggan);
        buku.setItems(data.buku);
        totalHarga.setEditable(false);
        tabel.setItems(data.penjualan);

        TableColumn<Penjualan, String> kolomPelanggan =
                new TableColumn<>("Pelanggan");
        kolomPelanggan.setPrefWidth(180);
        kolomPelanggan.setCellValueFactory(c ->
                new ReadOnlyStringWrapper(
                        data.namaPelanggan(c.getValue().getPelangganId())));

        TableColumn<Penjualan, String> kolomBuku =
                new TableColumn<>("Buku");
        kolomBuku.setPrefWidth(220);
        kolomBuku.setCellValueFactory(c ->
                new ReadOnlyStringWrapper(
                        data.judulBuku(c.getValue().getBukuId())));

        tabel.getColumns().addAll(
                kolomPelanggan, kolomBuku,
                TampilanUtil.kolom("Jumlah", "jumlah", 100),
                TampilanUtil.kolom("Total Harga", "totalHarga", 150),
                TampilanUtil.kolom("Tanggal", "tanggal", 150)
        );

        GridPane form = TampilanUtil.form(
                new String[]{"Pelanggan", "Buku", "Jumlah", "Total Harga", "Tanggal"},
                pelanggan, buku, jumlah, totalHarga, tanggal);
        setContent(TampilanUtil.panel(form, tabel, add, edit, delete));
        new PenjualanController(this, data);
    }

    void bersihkan() {
        tabel.getSelectionModel().clearSelection();
        pelanggan.setValue(null);
        buku.setValue(null);
        jumlah.clear();
        totalHarga.clear();
        tanggal.setValue(LocalDate.now());
    }
}