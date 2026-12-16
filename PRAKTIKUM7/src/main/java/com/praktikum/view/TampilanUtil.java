package com.praktikum.view;

import javafx.geometry.Insets;
import javafx.scene.Node;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.*;
import java.sql.SQLException;

public class TampilanUtil {

    static <T> TableColumn<T, Object> kolom(String judul,
                                            String atribut, int lebar) {
        TableColumn<T, Object> col = new TableColumn<>(judul);
        col.setCellValueFactory(new PropertyValueFactory<>(atribut));
        col.setPrefWidth(lebar);
        return col;
    }

    static GridPane form(String[] label, Node... input) {
        GridPane form = new GridPane();
        form.setHgap(15);
        form.setVgap(10);
        for (int i = 0; i < label.length; i++) {
            form.add(new Label(label[i]), 0, i);
            form.add(input[i], 1, i);
        }
        return form;
    }

    static <T> VBox panel(GridPane form, TableView<T> tabel,
                           Button... tombol) {
        VBox panel = new VBox(12, form, new HBox(10, tombol), tabel);
        panel.setPadding(new Insets(15));
        VBox.setVgrow(tabel, Priority.ALWAYS);
        return panel;
    }

    public static void pesanError(String pesan) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle("Kesalahan");
        alert.setHeaderText(null);
        alert.setContentText(pesan);
        alert.showAndWait();
    }

    @FunctionalInterface
    interface Aksi {
        void jalankan() throws SQLException;
    }

    static void proses(Aksi aksi) {
        try {
            aksi.jalankan();
        } catch (NumberFormatException e) {
            pesanError("Harga, stok, dan jumlah harus berupa angka yang valid.");
        } catch (IllegalArgumentException | SQLException e) {
            pesanError(e.getMessage());
        }
    }
}