package com.praktikum;

import com.praktikum.view.*;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.TabPane;
import javafx.stage.Stage;
import java.sql.SQLException;

public class MainApp extends Application {
    @Override
    public void start(Stage stage) {
        DataAplikasi data = new DataAplikasi();
        TabPane tabPane = new TabPane();

        tabPane.getTabs().addAll(new PelangganView(data),
                new BukuView(data), new PenjualanView(data));
        tabPane.setTabClosingPolicy(TabPane.TabClosingPolicy.UNAVAILABLE);

        stage.setTitle("Aplikasi Penjualan Buku");
        stage.setScene(new Scene(tabPane, 900, 600));
        stage.show();

        try {
            data.refresh();
        } catch (SQLException e) {
            TampilanUtil.pesanError(e.getMessage());
        }
    }

    public static void main(String[] args) {
        launch(args);
    }
}