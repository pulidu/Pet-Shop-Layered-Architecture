package com.example.pet_shop_01.controller;

import com.example.pet_shop_01.dto.PrescriptionDTO;
import com.example.pet_shop_01.model.PrescriptionModel;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.List;

public class PrescriptionController {

    @FXML
    private TextField prescriptionIdField;
    @FXML
    private TextField petIdField;
    @FXML
    private TextField doctorNameField;
    @FXML
    private DatePicker prescriptionDateField;
    @FXML
    private TextArea notesArea;
    @FXML
    private TextField searchField;

    @FXML
    private TableView<PrescriptionDTO> prescriptionTable;
    @FXML
    private TableColumn<PrescriptionDTO, String> colPrescriptionId;
    @FXML
    private TableColumn<PrescriptionDTO, String> colPetId;
    @FXML
    private TableColumn<PrescriptionDTO, String> colDoctorName;
    @FXML
    private TableColumn<PrescriptionDTO, LocalDate> colPrescriptionDate;
    @FXML
    private TableColumn<PrescriptionDTO, String> colNotes;
    @FXML
    private TableColumn<PrescriptionDTO, java.sql.Timestamp> colCreatedAt;

    private PrescriptionModel model;
    private ObservableList<PrescriptionDTO> prescriptionList;

    private static final String DB_URL = "jdbc:mysql://localhost:3306/pet_shop_01";
    private static final String DB_USER = "root";
    private static final String DB_PASSWORD = "mysql";

    @FXML
    public void initialize() {
        try {
            Connection conn = DriverManager.getConnection(DB_URL, DB_USER, DB_PASSWORD);
            model = new PrescriptionModel(conn);
        } catch (SQLException e) {
            showAlert(Alert.AlertType.ERROR, "Database Connection Failed", e.getMessage());
            return;
        }

        setupTableColumns();
        loadAllPrescriptions();

        generateNewPrescriptionId();

        prescriptionTable.getSelectionModel().selectedItemProperty().addListener((obs, oldSel, newSel) -> {
            if (newSel != null) {
                populateFields(newSel);
            }
        });
    }

    private void setupTableColumns() {
        colPrescriptionId.setCellValueFactory(cellData -> cellData.getValue().prescriptionIdProperty());
        colPetId.setCellValueFactory(cellData -> cellData.getValue().petIdProperty());
        colDoctorName.setCellValueFactory(cellData -> cellData.getValue().doctorNameProperty());
        colPrescriptionDate.setCellValueFactory(cellData -> cellData.getValue().prescriptionDateProperty());
        colNotes.setCellValueFactory(cellData -> cellData.getValue().notesProperty());
        colCreatedAt.setCellValueFactory(cellData -> cellData.getValue().createdAtProperty());
    }

    private void loadAllPrescriptions() {
        try {
            List<PrescriptionDTO> list = model.getAllPrescriptions();
            prescriptionList = FXCollections.observableArrayList(list);
            prescriptionTable.setItems(prescriptionList);
        } catch (SQLException e) {
            showAlert(Alert.AlertType.ERROR, "Error Loading Data", e.getMessage());
        }
    }

    private void generateNewPrescriptionId() {
        try {
            String nextId = model.generateNextPrescriptionId();
            prescriptionIdField.setText(nextId);
        } catch (SQLException e) {
            showAlert(Alert.AlertType.ERROR, "Error Generating Prescription ID", e.getMessage());
        }
    }

    @FXML
    public void handleAddPrescription(ActionEvent event) {
        if (!validateInput()) return;

        PrescriptionDTO p = new PrescriptionDTO(
                prescriptionIdField.getText(),
                petIdField.getText(),
                doctorNameField.getText(),
                prescriptionDateField.getValue(),
                notesArea.getText(),
                null
        );

        try {
            boolean success = model.addPrescription(p);
            if (success) {
                showAlert(Alert.AlertType.INFORMATION, "Success", "Prescription added successfully.");
                prescriptionList.add(p);
                clearFields();
                generateNewPrescriptionId();
            } else {
                showAlert(Alert.AlertType.ERROR, "Failed", "Failed to add prescription.");
            }
        } catch (SQLException e) {
            showAlert(Alert.AlertType.ERROR, "Error", e.getMessage());
        }
    }

    @FXML
    public void handleUpdatePrescription(ActionEvent event) {
        if (!validateInput()) return;

        PrescriptionDTO p = new PrescriptionDTO(
                prescriptionIdField.getText(),
                petIdField.getText(),
                doctorNameField.getText(),
                prescriptionDateField.getValue(),
                notesArea.getText(),
                null
        );

        try {
            boolean success = model.updatePrescription(p);
            if (success) {
                showAlert(Alert.AlertType.INFORMATION, "Success", "Prescription updated successfully.");
                int index = prescriptionList.indexOf(prescriptionTable.getSelectionModel().getSelectedItem());
                if (index >= 0) {
                    prescriptionList.set(index, p);
                }
                clearFields();
                generateNewPrescriptionId();
            } else {
                showAlert(Alert.AlertType.ERROR, "Failed", "Failed to update prescription.");
            }
        } catch (SQLException e) {
            showAlert(Alert.AlertType.ERROR, "Error", e.getMessage());
        }
    }

    @FXML
    public void handleDeletePrescription(ActionEvent event) {
        PrescriptionDTO selected = prescriptionTable.getSelectionModel().getSelectedItem();
        if (selected == null) {
            showAlert(Alert.AlertType.WARNING, "No Selection", "Please select a prescription to delete.");
            return;
        }

        try {
            boolean success = model.deletePrescription(selected.getPrescriptionId());
            if (success) {
                showAlert(Alert.AlertType.INFORMATION, "Success", "Prescription deleted successfully.");
                prescriptionList.remove(selected);
                clearFields();
                generateNewPrescriptionId();
            } else {
                showAlert(Alert.AlertType.ERROR, "Failed", "Failed to delete prescription.");
            }
        } catch (SQLException e) {
            showAlert(Alert.AlertType.ERROR, "Error", e.getMessage());
        }
    }

    @FXML
    public void handleClearFields(ActionEvent event) {
        clearFields();
        generateNewPrescriptionId();
        prescriptionTable.getSelectionModel().clearSelection();
    }

    @FXML
    public void handleSearchPrescription(ActionEvent event) {
        String keyword = searchField.getText();
        if (keyword == null || keyword.isBlank()) {
            loadAllPrescriptions();
            return;
        }
        try {
            List<PrescriptionDTO> results = model.searchPrescriptions(keyword);
            prescriptionList = FXCollections.observableArrayList(results);
            prescriptionTable.setItems(prescriptionList);
        } catch (SQLException e) {
            showAlert(Alert.AlertType.ERROR, "Search Error", e.getMessage());
        }
    }

    private boolean validateInput() {
        if (petIdField.getText().isBlank()) {
            showAlert(Alert.AlertType.WARNING, "Validation Error", "Pet ID is required.");
            return false;
        }
        if (doctorNameField.getText().isBlank()) {
            showAlert(Alert.AlertType.WARNING, "Validation Error", "Doctor Name is required.");
            return false;
        }
        if (prescriptionDateField.getValue() == null) {
            showAlert(Alert.AlertType.WARNING, "Validation Error", "Prescription Date is required.");
            return false;
        }
        return true;
    }

    private void clearFields() {
        petIdField.clear();
        doctorNameField.clear();
        prescriptionDateField.setValue(null);
        notesArea.clear();
        searchField.clear();
    }

    private void populateFields(PrescriptionDTO p) {
        prescriptionIdField.setText(p.getPrescriptionId());
        petIdField.setText(p.getPetId());
        doctorNameField.setText(p.getDoctorName());
        prescriptionDateField.setValue(p.getPrescriptionDate());
        notesArea.setText(p.getNotes());
    }

    private void showAlert(Alert.AlertType type, String title, String message) {
        Alert alert = new Alert(type);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}


