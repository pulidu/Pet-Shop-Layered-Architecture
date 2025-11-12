package com.example.pet_shop_01.controller;

import com.example.pet_shop_01.dto.SupplierDTOAdd;
import com.example.pet_shop_01.model.SupplierModelAdd;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.event.ActionEvent;

import java.sql.SQLException;
import java.util.List;
import java.util.Optional;

public class SupplierPageAddController {

    @FXML private TextField supplierIdField;
    @FXML private TextField categoryField;
    @FXML private TextField supplierNameField;
    @FXML private TextField contactPersonField;
    @FXML private TextField phoneNumberField;
    @FXML private TextField emailField;
    @FXML private TextField addressField;
    @FXML private TextField searchField;

    @FXML private TableView<SupplierDTOAdd> supplierTable;
    @FXML private TableColumn<SupplierDTOAdd, String> idColumn;
    @FXML private TableColumn<SupplierDTOAdd, String> categoryColumn;
    @FXML private TableColumn<SupplierDTOAdd, String> nameColumn;
    @FXML private TableColumn<SupplierDTOAdd, String> contactColumn;
    @FXML private TableColumn<SupplierDTOAdd, String> phoneColumn;
    @FXML private TableColumn<SupplierDTOAdd, String> emailColumn;
    @FXML private TableColumn<SupplierDTOAdd, String> addressColumn;

    @FXML
    public void initialize() {
        // Setup columns with property binding
        idColumn.setCellValueFactory(cell -> new javafx.beans.property.SimpleStringProperty(cell.getValue().getSupplierId()));
        categoryColumn.setCellValueFactory(cell -> new javafx.beans.property.SimpleStringProperty(cell.getValue().getCategory()));
        nameColumn.setCellValueFactory(cell -> new javafx.beans.property.SimpleStringProperty(cell.getValue().getSupplierName()));
        contactColumn.setCellValueFactory(cell -> new javafx.beans.property.SimpleStringProperty(cell.getValue().getContactPerson()));
        phoneColumn.setCellValueFactory(cell -> new javafx.beans.property.SimpleStringProperty(cell.getValue().getPhoneNumber()));
        emailColumn.setCellValueFactory(cell -> new javafx.beans.property.SimpleStringProperty(cell.getValue().getEmail()));
        addressColumn.setCellValueFactory(cell -> new javafx.beans.property.SimpleStringProperty(cell.getValue().getAddress()));

        loadSupplierData();

        // When a row is selected, show its data in fields
        supplierTable.getSelectionModel().selectedItemProperty().addListener((obs, oldSelection, newSelection) -> {
            if (newSelection != null) {
                setFieldsFromSupplier(newSelection);
            }
        });
    }

    private void loadSupplierData() {
        try {
            List<SupplierDTOAdd> list = SupplierModelAdd.getAllSuppliers();
            supplierTable.setItems(FXCollections.observableArrayList(list));
        } catch (SQLException e) {
            showAlert("Error", "Failed to load suppliers.");
        }
    }

    public void handleAddSupplier(ActionEvent event) {
        try {
            // No need to set ID, it will be auto-generated
            SupplierDTOAdd dto = new SupplierDTOAdd(
                    categoryField.getText(),
                    supplierNameField.getText(),
                    contactPersonField.getText(),
                    phoneNumberField.getText(),
                    emailField.getText(),
                    addressField.getText()
            );
            if (SupplierModelAdd.addSupplier(dto)) {
                showAlert("Success", "Supplier added successfully!");
                loadSupplierData();
                clearFields();
            } else {
                showAlert("Error", "Failed to add supplier.");
            }
        } catch (Exception e) {
            showAlert("Error", e.getMessage());
        }
    }

    public void handleUpdateSupplier(ActionEvent event) {
        try {
            String id = supplierIdField.getText();
            if (id == null || id.isEmpty()) {
                showAlert("Error", "Select a supplier to update.");
                return;
            }
            SupplierDTOAdd dto = new SupplierDTOAdd(
                    id,
                    categoryField.getText(),
                    supplierNameField.getText(),
                    contactPersonField.getText(),
                    phoneNumberField.getText(),
                    emailField.getText(),
                    addressField.getText()
            );
            if (SupplierModelAdd.updateSupplier(dto)) {
                showAlert("Success", "Supplier updated!");
                loadSupplierData();
                clearFields();
            } else {
                showAlert("Error", "Failed to update supplier.");
            }
        } catch (Exception e) {
            showAlert("Error", e.getMessage());
        }
    }

    public void handleDeleteSupplier(ActionEvent event) {
        try {
            String id = supplierIdField.getText();
            if (id == null || id.isEmpty()) {
                showAlert("Error", "Select a supplier to delete.");
                return;
            }

            // Confirmation dialog
            Alert confirm = new Alert(Alert.AlertType.CONFIRMATION);
            confirm.setTitle("Confirm Delete");
            confirm.setHeaderText(null);
            confirm.setContentText("Are you sure you want to delete supplier " + id + "?");

            Optional<ButtonType> result = confirm.showAndWait();
            if (result.isPresent() && result.get() == ButtonType.OK) {
                if (SupplierModelAdd.deleteSupplier(id)) {
                    showAlert("Deleted", "Supplier deleted!");
                    loadSupplierData();
                    clearFields();
                } else {
                    showAlert("Error", "Failed to delete supplier.");
                }
            }

        } catch (Exception e) {
            showAlert("Error", "Error deleting supplier.");
        }
    }

    public void handleClearForm(ActionEvent event) {
        clearFields();
    }

    public void handleSearch(ActionEvent event) {
        try {
            String keyword = searchField.getText();
            if (keyword == null || keyword.trim().isEmpty()) {
                loadSupplierData();
                return;
            }
            List<SupplierDTOAdd> result = SupplierModelAdd.searchSuppliers(keyword);
            supplierTable.setItems(FXCollections.observableArrayList(result));
        } catch (SQLException e) {
            showAlert("Error", "Search failed.");
        }
    }

    public void handleClearSearch(ActionEvent event) {
        searchField.clear();
        loadSupplierData();
    }

    private void clearFields() {
        supplierIdField.clear();
        categoryField.clear();
        supplierNameField.clear();
        contactPersonField.clear();
        phoneNumberField.clear();
        emailField.clear();
        addressField.clear();
        supplierTable.getSelectionModel().clearSelection();
    }

    private void setFieldsFromSupplier(SupplierDTOAdd supplier) {
        supplierIdField.setText(supplier.getSupplierId());
        categoryField.setText(supplier.getCategory());
        supplierNameField.setText(supplier.getSupplierName());
        contactPersonField.setText(supplier.getContactPerson());
        phoneNumberField.setText(supplier.getPhoneNumber());
        emailField.setText(supplier.getEmail());
        addressField.setText(supplier.getAddress());
    }

    private void showAlert(String title, String content) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(content);
        alert.showAndWait();
    }
}
