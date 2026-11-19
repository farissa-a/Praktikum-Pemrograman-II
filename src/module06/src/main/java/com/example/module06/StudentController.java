package com.example.module06;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;

public class StudentController {
    @FXML
    private TableView<Student> studentTable;

    @FXML
    private TableColumn<Student, String> studentIdCol;

    @FXML
    private TableColumn<Student, String> nameCol;

    @FXML
    public void initialize() {
        studentIdCol.setCellValueFactory(new PropertyValueFactory<>("studentId"));
        nameCol.setCellValueFactory(new PropertyValueFactory<>("name"));

        ObservableList<Student> studentList = FXCollections.observableArrayList(
                new Student(1, "Faris", "1231"),
                new Student(2, "Caca", "1232"),
                new Student(3, "Jesi", "1233"),
                new Student(4, "OLiv", "1234"),
                new Student(5, "Rie", "1235"),
                new Student(6, "Putri", "1236"),
                new Student(7, "Lisya", "1237"),
                new Student(8, "Lilis", "1238"),
                new Student(9, "Dina", "1239"),
                new Student(10, "Daffa", "1240")
        );

        studentTable.setItems(studentList);

    }
}
