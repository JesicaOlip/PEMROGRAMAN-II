package application;

import java.net.URL;
import java.util.List;
import java.util.ResourceBundle;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;

public class SampleController implements Initializable {
    @FXML TableView<Mahasiswa> tblMhs;
    @FXML TableColumn<Mahasiswa, String> colName;
    @FXML TableColumn<Mahasiswa, String> colNIM;
    private ObservableList<Mahasiswa> list;

    @Override
    public void initialize(URL arg0, ResourceBundle arg1) {

        colName.setCellValueFactory(new PropertyValueFactory<>("nama"));

        colNIM.setCellValueFactory(new PropertyValueFactory<>("nim"));

        List<Mahasiswa> members = List.of(
            new Mahasiswa(1, "Jesica Olivia Putri", "2510817120018"),
            new Mahasiswa(2, "Putri Deissyta Herliyana", "2510817320010"),
            new Mahasiswa(3, "Nor Khalisyah", "2510817120002"),
            new Mahasiswa(4, "Farissa", "2510817120016"),
            new Mahasiswa(5, "Radina Yasmin", "2510817120005"),
            new Mahasiswa(6, "Putri Maiza Azzura", "2510817120007"),
            new Mahasiswa(7, "Nasywa Ardelia Putri", "2510817120001"),
            new Mahasiswa(8, "Gt. Qowita Celia A", "2510817120019"),
            new Mahasiswa(9, "Salma Nur Lathifah", "2510817120013"),
            new Mahasiswa(10, "Laily Azizah Islami", "2510817220020"));

        list = FXCollections.observableArrayList(members);

        tblMhs.setItems(list);
    }
}