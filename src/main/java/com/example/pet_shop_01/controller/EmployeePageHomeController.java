package com.example.pet_shop_01.controller;

import com.example.pet_shop_01.dto.EmployeeDTOHome;
import com.example.pet_shop_01.model.EmployeeModelHome;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.Initializable;
import javafx.scene.control.*;
import javafx.scene.control.cell.CheckBoxTableCell;

import java.net.URL;
import java.time.LocalDate;
import java.util.List;
import java.util.ResourceBundle;

public class EmployeePageHomeController implements Initializable {

    public Label lblTotalEmployees;
    public Label lblPresentPercentage;
    public Label lblUnpresentPercentage;
    public Label lblDate;
    public Label lblPresentCount;
    public Label lblAbsentCount;
    public TableView<EmployeeDTOHome> employeeTable;
    public TableColumn<EmployeeDTOHome, String> colId;
    public TableColumn<EmployeeDTOHome, String> colName;
    public TableColumn<EmployeeDTOHome, Boolean> colPresent;
    public Button btnUpdate;

    private final ObservableList<EmployeeDTOHome> employeeList = FXCollections.observableArrayList();

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        employeeTable.setEditable(true);

        // Setup columns
        colId.setCellValueFactory(data -> data.getValue().idProperty());
        colName.setCellValueFactory(data -> data.getValue().nameProperty());
        colPresent.setCellValueFactory(data -> data.getValue().presentProperty());
        colPresent.setCellFactory(CheckBoxTableCell.forTableColumn(colPresent));
        colPresent.setEditable(true);

        lblDate.setText(LocalDate.now().toString());

        loadEmployeeData();
    }

    private void loadEmployeeData() {
        try {
            List<EmployeeDTOHome> list = EmployeeModelHome.getAllEmployees();
            employeeList.setAll(list);
            employeeTable.setItems(employeeList);

            // Set total employees label
            int total = EmployeeModelHome.getTotalEmployees();
            lblTotalEmployees.setText(String.valueOf(total));

            // Add listener to each employee's present property to update stats dynamically
            for (EmployeeDTOHome emp : employeeList) {
                emp.presentProperty().addListener((obs, oldVal, newVal) -> updateAttendanceStats());
            }

            updateAttendanceStats();
        } catch (Exception e) {
            e.printStackTrace();
            showAlert(Alert.AlertType.ERROR, "Database Error", "Failed to load employee data.");
        }
    }

    private void updateAttendanceStats() {
        long presentCount = employeeList.stream().filter(EmployeeDTOHome::isPresent).count();
        long absentCount = employeeList.size() - presentCount;

        double presentPercentage = employeeList.isEmpty() ? 0 : ((double) presentCount / employeeList.size()) * 100;
        double absentPercentage = 100.0 - presentPercentage;

        lblPresentCount.setText(String.valueOf(presentCount));
        lblAbsentCount.setText(String.valueOf(absentCount));
        lblPresentPercentage.setText(String.format("%.1f%%", presentPercentage));
        lblUnpresentPercentage.setText(String.format("%.1f%%", absentPercentage));
    }

    public void handleUpdateAttendance() {
        updateAttendanceStats();
        showAlert(Alert.AlertType.INFORMATION, "Attendance Updated", "Employee attendance statistics have been updated successfully.");
    }

    private void showAlert(Alert.AlertType alertType, String title, String content) {
        Alert alert = new Alert(alertType);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(content);
        alert.showAndWait();
    }
}
