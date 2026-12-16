package com.praktikum.view;

import com.praktikum.model.Buku;
import javafx.scene.control.*;
import javafx.scene.layout.GridPane;

public class BukuView extends Tab {
    final TextField judul = new TextField();
    final TextField penulis = new TextField();
    final TextField harga = new TextField();
    final TextField stok = new TextField();
    final TableView<Buku> tabel = new TableView<>();
    final Button add = new Button("Add");
    final Button edit = new Button("Edit");
    final Button delete = new Button("Delete");

    public BukuView(DataAplikasi data) {
        super("Data Buku");
        tabel.setItems(data.buku);
        tabel.getColumns().addAll(
                TampilanUtil.kolom("Judul", "judul", 250),
                TampilanUtil.kolom("Penulis", "penulis", 200),
                TampilanUtil.kolom("Harga", "harga", 150),
                TampilanUtil.kolom("Stok", "stok", 100)
        );

        GridPane form = TampilanUtil.form(
                new String[]{"Judul", "Penulis", "Harga", "Stok"},
                judul, penulis, harga, stok);
        setContent(TampilanUtil.panel(form, tabel, add, edit, delete));
        new BukuController(this, data);
    }

    void bersihkan() {
        tabel.getSelectionModel().clearSelection();
        judul.clear();
        penulis.clear();
        harga.clear();
        stok.clear();
    }
}