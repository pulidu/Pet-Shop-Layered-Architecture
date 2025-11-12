package com.example.pet_shop_01.controller;

import com.example.pet_shop_01.dto.EmployeeDTOSalary;
import com.example.pet_shop_01.model.EmployeeModelSalary;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.chart.BarChart;
import javafx.scene.chart.XYChart;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

import java.sql.SQLException;
import java.util.List;

public class EmployeeSalaryController {

    @FXML
    private TextField txtEmployeeId;

    @FXML
    private TextField txtBasicSalary;

    @FXML
    private TextField txtAllowance;

    @FXML
    private TextField txtDeduction;

    @FXML
    private TableView<EmployeeDTOSalary> salaryTable;

    @FXML
    private TableColumn<EmployeeDTOSalary, Integer> colId;

    @FXML
    private TableColumn<EmployeeDTOSalary, String> colEmployeeId;

    @FXML
    private TableColumn<EmployeeDTOSalary, String> colEmployeeName;

    @FXML
    private TableColumn<EmployeeDTOSalary, Double> colBasicSalary;

    @FXML
    private TableColumn<EmployeeDTOSalary, Double> colAllowance;

    @FXML
    private TableColumn<EmployeeDTOSalary, Double> colDeduction;

    @FXML
    private TableColumn<EmployeeDTOSalary, Double> colNetSalary;

    @FXML
    private TableColumn<EmployeeDTOSalary, String> colPaymentDate;

    @FXML
    private BarChart<String, Number> netSalaryChart;

    private ObservableList<EmployeeDTOSalary> salaryList = FXCollections.observableArrayList();

    @FXML
    public void initialize() {
        // Initialize table columns
        colId.setCellValueFactory(new PropertyValueFactory<>("id"));
        colEmployeeId.setCellValueFactory(new PropertyValueFactory<>("employeeId"));
        colEmployeeName.setCellValueFactory(new PropertyValueFactory<>("employeeName"));
        colBasicSalary.setCellValueFactory(new PropertyValueFactory<>("basicSalary"));
        colAllowance.setCellValueFactory(new PropertyValueFactory<>("allowances"));
        colDeduction.setCellValueFactory(new PropertyValueFactory<>("deductions"));
        colNetSalary.setCellValueFactory(new PropertyValueFactory<>("netSalary"));
        colPaymentDate.setCellValueFactory(new PropertyValueFactory<>("paymentDate"));

        loadSalaryData();

        // Handle table row click to load data to form
        salaryTable.getSelectionModel().selectedItemProperty().addListener((obs, oldSelection, newSelection) -> {
            if (newSelection != null) {
                fillForm(newSelection);
            }
        });
    }

    private void loadSalaryData() {
        try {
            List<EmployeeDTOSalary> list = EmployeeModelSalary.getAll();
            salaryList.setAll(list);
            salaryTable.setItems(salaryList);
            loadChartData();
        } catch (SQLException e) {
            showAlert(Alert.AlertType.ERROR, "Database Error", e.getMessage());
        }
    }

    private void loadChartData() {
        netSalaryChart.getData().clear();
        XYChart.Series<String, Number> series = new XYChart.Series<>();
        series.setName("Net Salary");

        for (EmployeeDTOSalary salary : salaryList) {
            series.getData().add(new XYChart.Data<>(salary.getEmployeeId(), salary.getNetSalary()));
        }

        netSalaryChart.getData().add(series);
    }

    @FXML
    void onSave(ActionEvent event) {
        if (!validateInput()) return;

        try {
            EmployeeDTOSalary salary = getFormData(null);
            boolean success = EmployeeModelSalary.save(salary);
            if (success) {
                showAlert(Alert.AlertType.INFORMATION, "Success", "Salary record saved.");
                loadSalaryData();
                clearForm();
            } else {
                showAlert(Alert.AlertType.ERROR, "Failed", "Failed to save salary record.");
            }
        } catch (SQLException e) {
            showAlert(Alert.AlertType.ERROR, "Database Error", e.getMessage());
        }
    }

    @FXML
    void onUpdate(ActionEvent event) {
        EmployeeDTOSalary selected = salaryTable.getSelectionModel().getSelectedItem();
        if (selected == null) {
            showAlert(Alert.AlertType.WARNING, "No Selection", "Please select a record to update.");
            return;
        }

        if (!validateInput()) return;

        try {
            EmployeeDTOSalary salary = getFormData(selected.getId());
            boolean success = EmployeeModelSalary.update(salary);
            if (success) {
                showAlert(Alert.AlertType.INFORMATION, "Success", "Salary record updated.");
                loadSalaryData();
                clearForm();
            } else {
                showAlert(Alert.AlertType.ERROR, "Failed", "Failed to update salary record.");
            }
        } catch (SQLException e) {
            showAlert(Alert.AlertType.ERROR, "Database Error", e.getMessage());
        }
    }

    @FXML
    void onDelete(ActionEvent event) {
        EmployeeDTOSalary selected = salaryTable.getSelectionModel().getSelectedItem();
        if (selected == null) {
            showAlert(Alert.AlertType.WARNING, "No Selection", "Please select a record to delete.");
            return;
        }

        try {
            boolean success = EmployeeModelSalary.delete(selected.getId());
            if (success) {
                showAlert(Alert.AlertType.INFORMATION, "Success", "Salary record deleted.");
                loadSalaryData();
                clearForm();
            } else {
                showAlert(Alert.AlertType.ERROR, "Failed", "Failed to delete salary record.");
            }
        } catch (SQLException e) {
            showAlert(Alert.AlertType.ERROR, "Database Error", e.getMessage());
        }
    }

    @FXML
    void onClear(ActionEvent event) {
        clearForm();
    }

    private EmployeeDTOSalary getFormData(Integer id) {
        String employeeId = txtEmployeeId.getText();
        double basicSalary = Double.parseDouble(txtBasicSalary.getText());
        double allowances = Double.parseDouble(txtAllowance.getText());
        double deductions = Double.parseDouble(txtDeduction.getText());

        double netSalary = basicSalary + allowances - deductions;

        // For simplicity, payment date is current date string;
        // You can improve by adding DatePicker control
        String paymentDate = java.time.LocalDate.now().toString();

        return new EmployeeDTOSalary(
                id == null ? 0 : id,
                employeeId,
                "", // employeeName is fetched in model, no need to set here
                basicSalary,
                allowances,
                deductions,
                netSalary,
                paymentDate
        );
    }

    private void fillForm(EmployeeDTOSalary salary) {
        txtEmployeeId.setText(salary.getEmployeeId());
        txtBasicSalary.setText(String.valueOf(salary.getBasicSalary()));
        txtAllowance.setText(String.valueOf(salary.getAllowances()));
        txtDeduction.setText(String.valueOf(salary.getDeductions()));
    }

    private void clearForm() {
        txtEmployeeId.clear();
        txtBasicSalary.clear();
        txtAllowance.clear();
        txtDeduction.clear();
        salaryTable.getSelectionModel().clearSelection();
    }

    private boolean validateInput() {
        if (txtEmployeeId.getText().isEmpty()
                || txtBasicSalary.getText().isEmpty()
                || txtAllowance.getText().isEmpty()
                || txtDeduction.getText().isEmpty()) {
            showAlert(Alert.AlertType.WARNING, "Validation Error", "Please fill all fields.");
            return false;
        }

        try {
            Double.parseDouble(txtBasicSalary.getText());
            Double.parseDouble(txtAllowance.getText());
            Double.parseDouble(txtDeduction.getText());
        } catch (NumberFormatException e) {
            showAlert(Alert.AlertType.WARNING, "Validation Error", "Salary fields must be numbers.");
            return false;
        }

        return true;
    }

    private void showAlert(Alert.AlertType type, String title, String content) {
        Alert alert = new Alert(type);
        alert.setTitle(title);
        alert.setContentText(content);
        alert.showAndWait();
    }
}
