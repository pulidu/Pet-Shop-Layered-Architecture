package com.example.pet_shop_01.controller;

import com.example.pet_shop_01.dto.EmployeeDTOAdd;
import com.example.pet_shop_01.model.EmployeeModelAdd;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;

import java.text.SimpleDateFormat;
import java.util.List;
import java.util.regex.Pattern;

public class EmployeePageAddController {

    @FXML
    private TextField txtEmployeeId, txtNic, txtEmail, txtAddress, txtName, txtContact, txtSearch;
    @FXML
    private ComboBox<String> cmbJobRole, cmbGender;
    @FXML
    private TableView<EmployeeDTOAdd> tblEmployee;
    @FXML
    private TableColumn<EmployeeDTOAdd, String> colId, colNic, colEmail, colAddress, colJobRole, colName, colContact, colGender, colHireDate;

    private EmployeeModelAdd model = new EmployeeModelAdd();

    @FXML
    public void initialize() {
        cmbJobRole.getItems().addAll("Veterinary Consultant", "Cashier", "Nurse", "Grooming Specialist", "Inventory Staff");
        cmbGender.getItems().addAll("Male", "Female", "Other");

        colId.setCellValueFactory(cellData -> new javafx.beans.property.SimpleStringProperty(cellData.getValue().getEmployeeId()));
        colNic.setCellValueFactory(cellData -> new javafx.beans.property.SimpleStringProperty(cellData.getValue().getNic()));
        colEmail.setCellValueFactory(cellData -> new javafx.beans.property.SimpleStringProperty(cellData.getValue().getEmail()));
        colAddress.setCellValueFactory(cellData -> new javafx.beans.property.SimpleStringProperty(cellData.getValue().getAddress()));
        colJobRole.setCellValueFactory(cellData -> new javafx.beans.property.SimpleStringProperty(cellData.getValue().getJobRole()));
        colName.setCellValueFactory(cellData -> new javafx.beans.property.SimpleStringProperty(cellData.getValue().getName()));
        colContact.setCellValueFactory(cellData -> new javafx.beans.property.SimpleStringProperty(cellData.getValue().getContact()));
        colGender.setCellValueFactory(cellData -> new javafx.beans.property.SimpleStringProperty(cellData.getValue().getGender()));

        colHireDate.setCellValueFactory(cellData -> {
            if (cellData.getValue().getHireDate() != null) {
                String formattedDate = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(cellData.getValue().getHireDate());
                return new javafx.beans.property.SimpleStringProperty(formattedDate);
            } else {
                return new javafx.beans.property.SimpleStringProperty("");
            }
        });

        loadAllEmployees();

        tblEmployee.getSelectionModel().selectedItemProperty().addListener((obs, oldSelection, newSelection) -> {
            if (newSelection != null) {
                setEmployeeDetails(newSelection);
            }
        });

        txtEmployeeId.setText(model.generateNextEmployeeId());
    }

    private void setEmployeeDetails(EmployeeDTOAdd dto) {
        txtEmployeeId.setText(dto.getEmployeeId());
        txtNic.setText(dto.getNic());
        txtEmail.setText(dto.getEmail());
        txtAddress.setText(dto.getAddress());
        cmbJobRole.setValue(dto.getJobRole());
        txtName.setText(dto.getName());
        txtContact.setText(dto.getContact());
        cmbGender.setValue(dto.getGender());
    }

    private void loadAllEmployees() {
        List<EmployeeDTOAdd> list = model.getAllEmployees();
        ObservableList<EmployeeDTOAdd> obList = FXCollections.observableArrayList(list);
        tblEmployee.setItems(obList);
    }

    @FXML
    private void btnSaveOnAction() {
        if (!validateInput()) return;

        EmployeeDTOAdd dto = new EmployeeDTOAdd(
                txtEmployeeId.getText(),
                txtNic.getText(),
                txtEmail.getText(),
                txtAddress.getText(),
                cmbJobRole.getValue(),
                txtName.getText(),
                txtContact.getText(),
                cmbGender.getValue()
        );
        boolean saved = model.saveEmployee(dto);
        if (saved) {
            showAlert(Alert.AlertType.INFORMATION, "Employee Saved!");
            clearFields();
            loadAllEmployees();
            txtEmployeeId.setText(model.generateNextEmployeeId());
        } else {
            showAlert(Alert.AlertType.ERROR, "Failed to save employee.");
        }
    }

    @FXML
    private void btnUpdateOnAction() {
        if (!validateInput()) return;

        EmployeeDTOAdd dto = new EmployeeDTOAdd(
                txtEmployeeId.getText(),
                txtNic.getText(),
                txtEmail.getText(),
                txtAddress.getText(),
                cmbJobRole.getValue(),
                txtName.getText(),
                txtContact.getText(),
                cmbGender.getValue()
        );
        boolean updated = model.updateEmployee(dto);
        if (updated) {
            showAlert(Alert.AlertType.INFORMATION, "Employee Updated!");
            clearFields();
            loadAllEmployees();
            txtEmployeeId.setText(model.generateNextEmployeeId());
        } else {
            showAlert(Alert.AlertType.ERROR, "Failed to update employee.");
        }
    }

    @FXML
    private void btnDeleteOnAction() {
        if (txtEmployeeId.getText().isEmpty()) {
            showAlert(Alert.AlertType.WARNING, "Please select an employee to delete.");
            return;
        }

        Alert confirmAlert = new Alert(Alert.AlertType.CONFIRMATION);
        confirmAlert.setTitle("Delete Confirmation");
        confirmAlert.setHeaderText(null);
        confirmAlert.setContentText("Are you sure you want to delete this employee?");
        var result = confirmAlert.showAndWait();

        if (result.isPresent() && result.get() == ButtonType.OK) {
            boolean deleted = model.deleteEmployee(txtEmployeeId.getText());
            if (deleted) {
                showAlert(Alert.AlertType.INFORMATION, "Employee Deleted!");
                clearFields();
                loadAllEmployees();
                txtEmployeeId.setText(model.generateNextEmployeeId());
            } else {
                showAlert(Alert.AlertType.ERROR, "Failed to delete employee.");
            }
        }
    }

    @FXML
    private void btnSearchOnAction() {
        List<EmployeeDTOAdd> result = model.searchEmployee(txtSearch.getText());
        tblEmployee.setItems(FXCollections.observableArrayList(result));
    }

    @FXML
    private void btnClearOnAction() {
        clearFields();
        txtEmployeeId.setText(model.generateNextEmployeeId());
    }

    private void clearFields() {
        txtNic.clear();
        txtEmail.clear();
        txtAddress.clear();
        cmbJobRole.setValue(null);
        txtName.clear();
        txtContact.clear();
        cmbGender.setValue(null);
        txtSearch.clear();
        tblEmployee.getSelectionModel().clearSelection();
    }

    private void showAlert(Alert.AlertType alertType, String message) {
        Alert alert = new Alert(alertType, message);
        alert.show();
    }

    private boolean validateInput() {
        String nic = txtNic.getText();
        String email = txtEmail.getText();
        String address = txtAddress.getText();
        String jobRole = cmbJobRole.getValue();
        String name = txtName.getText();
        String contact = txtContact.getText();
        String gender = cmbGender.getValue();

        if (nic == null || nic.trim().isEmpty()) {
            showAlert(Alert.AlertType.WARNING, "NIC is required.");
            return false;
        }

        // Example NIC validation: length check (adjust per your country rules)
        if (nic.length() < 10 || nic.length() > 12) {
            showAlert(Alert.AlertType.WARNING, "NIC length must be between 10 and 12 characters.");
            return false;
        }

        if (email == null || email.trim().isEmpty()) {
            showAlert(Alert.AlertType.WARNING, "Email is required.");
            return false;
        }

        // Simple email regex check
        if (!Pattern.compile("^[\\w.-]+@[\\w.-]+\\.\\w{2,}$").matcher(email).matches()) {
            showAlert(Alert.AlertType.WARNING, "Invalid email format.");
            return false;
        }

        if (address == null || address.trim().isEmpty()) {
            showAlert(Alert.AlertType.WARNING, "Address is required.");
            return false;
        }

        if (jobRole == null || jobRole.trim().isEmpty()) {
            showAlert(Alert.AlertType.WARNING, "Please select a Job Role.");
            return false;
        }

        if (name == null || name.trim().isEmpty()) {
            showAlert(Alert.AlertType.WARNING, "Name is required.");
            return false;
        }

        if (contact == null || contact.trim().isEmpty()) {
            showAlert(Alert.AlertType.WARNING, "Contact is required.");
            return false;
        }

        // Check if contact contains only digits
        if (!contact.matches("\\d+")) {
            showAlert(Alert.AlertType.WARNING, "Contact must contain digits only.");
            return false;
        }

        if (gender == null || gender.trim().isEmpty()) {
            showAlert(Alert.AlertType.WARNING, "Please select Gender.");
            return false;
        }

        return true;
    }
}
