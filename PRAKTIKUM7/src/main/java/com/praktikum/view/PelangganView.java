package com.praktikum.view;

import com.praktikum.model.Pelanggan;
import javafx.scene.control.*;
import javafx.scene.layout.GridPane;

public class PelangganView extends Tab {
    final TextField nama = new TextField();
    final TextField email = new TextField();
    final TextField telepon = new TextField();
    final TableView<Pelanggan> tabel = new TableView<>();
    final Button add = new Button("Add");
    final Button edit = new Button("Edit");
    final Button delete = new Button("Delete");

    public PelangganView(DataAplikasi data) {
        super("Data Pelanggan");
        tabel.setItems(data.pelanggan);
        tabel.getColumns().addAll(
                TampilanUtil.kolom("Nama", "nama", 230),
                TampilanUtil.kolom("Email", "email", 250),
                TampilanUtil.kolom("Telepon", "telepon", 180)
        );

        GridPane form = TampilanUtil.form(
                new String[]{"Nama", "Email", "Telepon"},
                nama, email, telepon);
        setContent(TampilanUtil.panel(form, tabel, add, edit, delete));
        new PelangganController(this, data);
    }

    void bersihkan() {
        tabel.getSelectionModel().clearSelection();
        nama.clear();
        email.clear();
        telepon.clear();
    }
}