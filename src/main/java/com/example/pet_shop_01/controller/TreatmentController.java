package com.example.pet_shop_01.controller;

import com.example.pet_shop_01.dto.TreatmentDTO;
import com.example.pet_shop_01.model.TreatmentModel;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;

import java.sql.SQLException;
import java.sql.Timestamp;
import java.time.LocalDateTime;
import java.util.List;

public class TreatmentController {

    @FXML
    private TextField txtTreatmentID;

    @FXML
    private TextField txtPetID;

    @FXML
    private ComboBox<String> comTypeOfTreatment;

    @FXML
    private TextField txtDescription;

    @FXML
    private TextField txtVeterinarian;

    @FXML
    private TextField txtSearch;

    @FXML
    private TableView<TreatmentDTO> tblTreatment;

    @FXML
    private TableColumn<TreatmentDTO, String> colTreatmentID;

    @FXML
    private TableColumn<TreatmentDTO, String> colPetID;

    @FXML
    private TableColumn<TreatmentDTO, String> colType;

    @FXML
    private TableColumn<TreatmentDTO, String> colDescription;

    @FXML
    private TableColumn<TreatmentDTO, String> colVeterinarian;

    @FXML
    private TableColumn<TreatmentDTO, String> colDate;

    private ObservableList<TreatmentDTO> treatmentList = FXCollections.observableArrayList();

    @FXML
    public void initialize() {
        comTypeOfTreatment.getItems().addAll(
                "Vaccination", "Deworming", "General Check-up", "Surgery", "Dental Care",
                "Flea & Tick Treatment", "Skin Treatment", "Injury Treatment", "Grooming-related Treatment",
                "Emergency Care", "Spaying / Neutering", "Nutritional Therapy",
                "Parasite Control", "Behavioural Therapy"
        );

        colTreatmentID.setCellValueFactory(cellData -> new javafx.beans.property.SimpleStringProperty(cellData.getValue().getTreatmentId()));
        colPetID.setCellValueFactory(cellData -> new javafx.beans.property.SimpleStringProperty(cellData.getValue().getPetId()));
        colType.setCellValueFactory(cellData -> new javafx.beans.property.SimpleStringProperty(cellData.getValue().getTreatmentType()));
        colDescription.setCellValueFactory(cellData -> new javafx.beans.property.SimpleStringProperty(cellData.getValue().getDescription()));
        colVeterinarian.setCellValueFactory(cellData -> new javafx.beans.property.SimpleStringProperty(cellData.getValue().getVeterinarianName()));
        colDate.setCellValueFactory(cellData -> new javafx.beans.property.SimpleStringProperty(cellData.getValue().getDateCreated().toString()));

        loadTableData();
        generateAndSetTreatmentId();
        txtTreatmentID.setEditable(false);

        tblTreatment.getSelectionModel().selectedItemProperty().addListener((obs, oldSelection, newSelection) -> {
            if (newSelection != null) {
                fillForm(newSelection);
            }
        });
    }

    private void loadTableData() {
        try {
            List<TreatmentDTO> treatments = TreatmentModel.getAll();
            treatmentList.setAll(treatments);
            tblTreatment.setItems(treatmentList);
        } catch (SQLException e) {
            showAlert(Alert.AlertType.ERROR, "Database Error", "Failed to load treatments: " + e.getMessage());
        }
    }

    private void fillForm(TreatmentDTO dto) {
        txtTreatmentID.setText(dto.getTreatmentId());
        txtPetID.setText(dto.getPetId());
        comTypeOfTreatment.setValue(dto.getTreatmentType());
        txtDescription.setText(dto.getDescription());
        txtVeterinarian.setText(dto.getVeterinarianName());
    }

    private void clearForm() {
        txtTreatmentID.clear();
        txtPetID.clear();
        comTypeOfTreatment.getSelectionModel().clearSelection();
        txtDescription.clear();
        txtVeterinarian.clear();
        txtSearch.clear();
    }

    private void generateAndSetTreatmentId() {
        try {
            String nextId = TreatmentModel.generateNextTreatmentId();
            txtTreatmentID.setText(nextId);
        } catch (SQLException e) {
            showAlert(Alert.AlertType.ERROR, "Error", "Failed to generate Treatment ID: " + e.getMessage());
        }
    }

    private boolean validateInput(boolean isUpdate) {
        // Treatment ID check only on update
        if (isUpdate && txtTreatmentID.getText().isEmpty()) {
            showAlert(Alert.AlertType.WARNING, "Validation Error", "No Treatment ID found. Please select a treatment to update.");
            return false;
        }

        // Pet ID validation: required and alphanumeric (example)
        String petId = txtPetID.getText().trim();
        if (petId.isEmpty()) {
            showAlert(Alert.AlertType.WARNING, "Validation Error", "Pet ID is required.");
            return false;
        }
        if (!petId.matches("[A-Za-z0-9]+")) {
            showAlert(Alert.AlertType.WARNING, "Validation Error", "Pet ID must be alphanumeric without spaces.");
            return false;
        }

        // Treatment Type validation: must be selected
        if (comTypeOfTreatment.getSelectionModel().isEmpty()) {
            showAlert(Alert.AlertType.WARNING, "Validation Error", "Please select a Treatment Type.");
            return false;
        }

        // Description: optional but limit length
        String description = txtDescription.getText().trim();
        if (description.length() > 255) {
            showAlert(Alert.AlertType.WARNING, "Validation Error", "Description cannot exceed 255 characters.");
            return false;
        }

        // Veterinarian Name: required and only letters, spaces, dots allowed
        String vetName = txtVeterinarian.getText().trim();
        if (vetName.isEmpty()) {
            showAlert(Alert.AlertType.WARNING, "Validation Error", "Veterinarian Name is required.");
            return false;
        }
        if (!vetName.matches("[A-Za-z .]+")) {
            showAlert(Alert.AlertType.WARNING, "Validation Error", "Veterinarian Name can only contain letters, spaces, and dots.");
            return false;
        }

        return true;
    }

    @FXML
    void handleSave(ActionEvent event) {
        if (!validateInput(false)) return;

        try {
            TreatmentDTO dto = new TreatmentDTO(
                    txtTreatmentID.getText(),
                    txtPetID.getText(),
                    comTypeOfTreatment.getValue(),
                    txtDescription.getText(),
                    txtVeterinarian.getText(),
                    Timestamp.valueOf(LocalDateTime.now())
            );

            boolean success = TreatmentModel.save(dto);
            if (success) {
                showAlert(Alert.AlertType.INFORMATION, "Success", "Treatment saved successfully.");
                loadTableData();
                clearForm();
                generateAndSetTreatmentId();
            } else {
                showAlert(Alert.AlertType.ERROR, "Failed", "Failed to save treatment.");
            }
        } catch (SQLException e) {
            showAlert(Alert.AlertType.ERROR, "Database Error", e.getMessage());
        }
    }

    @FXML
    void handleUpdate(ActionEvent event) {
        if (!validateInput(true)) return;

        try {
            TreatmentDTO dto = new TreatmentDTO(
                    txtTreatmentID.getText(),
                    txtPetID.getText(),
                    comTypeOfTreatment.getValue(),
                    txtDescription.getText(),
                    txtVeterinarian.getText(),
                    Timestamp.valueOf(LocalDateTime.now())
            );

            boolean success = TreatmentModel.update(dto);
            if (success) {
                showAlert(Alert.AlertType.INFORMATION, "Success", "Treatment updated successfully.");
                loadTableData();
                clearForm();
                generateAndSetTreatmentId();
            } else {
                showAlert(Alert.AlertType.ERROR, "Failed", "Failed to update treatment.");
            }
        } catch (SQLException e) {
            showAlert(Alert.AlertType.ERROR, "Database Error", e.getMessage());
        }
    }

    @FXML
    void handleDelete(ActionEvent event) {
        String id = txtTreatmentID.getText();
        if (id.isEmpty()) {
            showAlert(Alert.AlertType.WARNING, "Validation Error", "Please select a treatment to delete.");
            return;
        }

        Alert confirmAlert = new Alert(Alert.AlertType.CONFIRMATION);
        confirmAlert.setTitle("Confirm Delete");
        confirmAlert.setHeaderText(null);
        confirmAlert.setContentText("Are you sure you want to delete treatment with ID: " + id + "?");

        ButtonType result = confirmAlert.showAndWait().orElse(ButtonType.CANCEL);

        if (result == ButtonType.OK) {
            try {
                boolean success = TreatmentModel.delete(id);
                if (success) {
                    showAlert(Alert.AlertType.INFORMATION, "Success", "Treatment deleted successfully.");
                    loadTableData();
                    clearForm();
                    generateAndSetTreatmentId();
                } else {
                    showAlert(Alert.AlertType.ERROR, "Failed", "Failed to delete treatment.");
                }
            } catch (SQLException e) {
                showAlert(Alert.AlertType.ERROR, "Database Error", e.getMessage());
            }
        }
    }

    @FXML
    void handleSearch(ActionEvent event) {
        String searchId = txtSearch.getText().trim();
        if (searchId.isEmpty()) {
            showAlert(Alert.AlertType.WARNING, "Validation Error", "Please enter a Treatment ID to search.");
            return;
        }
        try {
            TreatmentDTO dto = TreatmentModel.search(searchId);
            if (dto != null) {
                treatmentList.clear();
                treatmentList.add(dto);
                tblTreatment.setItems(treatmentList);
                fillForm(dto);
            } else {
                showAlert(Alert.AlertType.INFORMATION, "Not Found", "No treatment found with ID: " + searchId);
            }
        } catch (SQLException e) {
            showAlert(Alert.AlertType.ERROR, "Database Error", e.getMessage());
        }
    }

    @FXML
    void handleReset(ActionEvent event) {
        clearForm();
        loadTableData();
        generateAndSetTreatmentId();
    }

    private void showAlert(Alert.AlertType type, String title, String message) {
        Alert alert = new Alert(type);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}
