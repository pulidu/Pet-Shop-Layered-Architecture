package com.example.pet_shop_01.controller;

import com.example.pet_shop_01.dto.PetDTO;
import com.example.pet_shop_01.model.PetModel;
import javafx.collections.FXCollections;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;

import java.sql.SQLException;
import java.util.List;

public class PetController {

    public TableColumn colCreatedAt;
    public Button btnSavePet;
    public Button btnUpdatePet;
    public Button btnDeletePet;
    public Button btnResetPet;

    @FXML
    private TextField txtSearch, txtPetName, txtBreed, txtAge, txtCustomerId;

    @FXML
    private TableView<PetDTO> tblPet;

    @FXML
    private TableColumn<PetDTO, String> colPetId, colPetName, colBreed, colCustomerId;

    @FXML
    private TableColumn<PetDTO, Integer> colAge;

    private PetModel petModel = new PetModel();

    @FXML
    public void initialize() {
        colPetId.setCellValueFactory(cellData ->
                new javafx.beans.property.SimpleStringProperty(cellData.getValue().getPetId()));
        colPetName.setCellValueFactory(cellData ->
                new javafx.beans.property.SimpleStringProperty(cellData.getValue().getName()));
        colBreed.setCellValueFactory(cellData ->
                new javafx.beans.property.SimpleStringProperty(cellData.getValue().getBreed()));
        colAge.setCellValueFactory(cellData ->
                new javafx.beans.property.SimpleIntegerProperty(cellData.getValue().getAge()).asObject());
        colCustomerId.setCellValueFactory(cellData ->
                new javafx.beans.property.SimpleStringProperty(cellData.getValue().getCustomerId()));

        loadPets();

        tblPet.getSelectionModel().selectedItemProperty().addListener((obs, oldSelection, newSelection) -> {
            if (newSelection != null) {
                populateFields(newSelection);
            }
        });
    }

    private void loadPets() {
        try {
            List<PetDTO> pets = petModel.getAllPets();
            tblPet.setItems(FXCollections.observableArrayList(pets));
        } catch (SQLException e) {
            e.printStackTrace();
            showAlert(Alert.AlertType.ERROR, "Error", "Failed to load pets: " + e.getMessage());
        }
    }

    @FXML
    private void savePet() {
        try {
            if (!validateFields()) return;

            String name = txtPetName.getText().trim();
            String breed = txtBreed.getText().trim();
            int age = Integer.parseInt(txtAge.getText().trim());
            String customerId = txtCustomerId.getText().trim();

            PetDTO pet = new PetDTO(name, breed, age, customerId);

            boolean saved = petModel.savePet(pet);
            if (saved) {
                showAlert(Alert.AlertType.INFORMATION, "Success", "Pet saved with ID: " + pet.getPetId());
                loadPets();
                clearFields();
            } else {
                showAlert(Alert.AlertType.ERROR, "Error", "Failed to save pet.");
            }
        } catch (NumberFormatException e) {
            showAlert(Alert.AlertType.ERROR, "Invalid Input", "Age must be a number.");
        } catch (SQLException e) {
            e.printStackTrace();
            showAlert(Alert.AlertType.ERROR, "Database Error", e.getMessage());
        }
    }

    @FXML
    private void updatePet() {
        PetDTO selectedPet = tblPet.getSelectionModel().getSelectedItem();
        if (selectedPet == null) {
            showAlert(Alert.AlertType.WARNING, "No Selection", "Please select a pet to update.");
            return;
        }

        try {
            if (!validateFields()) return;

            String name = txtPetName.getText().trim();
            String breed = txtBreed.getText().trim();
            int age = Integer.parseInt(txtAge.getText().trim());
            String customerId = txtCustomerId.getText().trim();

            PetDTO updatedPet = new PetDTO(selectedPet.getPetId(), name, breed, age, customerId);

            boolean updated = petModel.updatePet(updatedPet);
            if (updated) {
                showAlert(Alert.AlertType.INFORMATION, "Success", "Pet updated successfully.");
                loadPets();
                clearFields();
            } else {
                showAlert(Alert.AlertType.ERROR, "Error", "Failed to update pet.");
            }
        } catch (NumberFormatException e) {
            showAlert(Alert.AlertType.ERROR, "Invalid Input", "Age must be a number.");
        } catch (SQLException e) {
            e.printStackTrace();
            showAlert(Alert.AlertType.ERROR, "Database Error", e.getMessage());
        }
    }

    @FXML
    private void deletePet() {
        PetDTO selectedPet = tblPet.getSelectionModel().getSelectedItem();
        if (selectedPet == null) {
            showAlert(Alert.AlertType.WARNING, "No Selection", "Please select a pet to delete.");
            return;
        }

        Alert confirm = new Alert(Alert.AlertType.CONFIRMATION);
        confirm.setTitle("Delete Confirmation");
        confirm.setHeaderText("Are you sure you want to delete this pet?");
        confirm.setContentText("Pet ID: " + selectedPet.getPetId());

        confirm.showAndWait().ifPresent(response -> {
            if (response == ButtonType.OK) {
                try {
                    boolean deleted = petModel.deletePet(selectedPet.getPetId());
                    if (deleted) {
                        showAlert(Alert.AlertType.INFORMATION, "Success", "Pet deleted successfully.");
                        loadPets();
                        clearFields();
                    } else {
                        showAlert(Alert.AlertType.ERROR, "Error", "Failed to delete pet.");
                    }
                } catch (SQLException e) {
                    e.printStackTrace();
                    showAlert(Alert.AlertType.ERROR, "Database Error", e.getMessage());
                }
            }
        });
    }

    @FXML
    private void clearFields() {
        txtPetName.clear();
        txtBreed.clear();
        txtAge.clear();
        txtCustomerId.clear();
        txtSearch.clear();
        tblPet.getSelectionModel().clearSelection();
    }

    private void populateFields(PetDTO pet) {
        txtPetName.setText(pet.getName());
        txtBreed.setText(pet.getBreed());
        txtAge.setText(String.valueOf(pet.getAge()));
        txtCustomerId.setText(pet.getCustomerId());
    }

    private void showAlert(Alert.AlertType type, String title, String message) {
        Alert alert = new Alert(type);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }

    public void resetPet(ActionEvent event) {
        clearFields();
    }

    public void searchPet(ActionEvent event) {
        String keyword = txtSearch.getText().trim();
        try {
            if (keyword.isEmpty()) {
                loadPets();
                return;
            }
            List<PetDTO> results = petModel.searchPets(keyword);
            tblPet.setItems(FXCollections.observableArrayList(results));
        } catch (SQLException e) {
            e.printStackTrace();
            showAlert(Alert.AlertType.ERROR, "Database Error", e.getMessage());
        }
    }

    // Validation method
    private boolean validateFields() {
        String name = txtPetName.getText().trim();
        String breed = txtBreed.getText().trim();
        String ageText = txtAge.getText().trim();
        String customerId = txtCustomerId.getText().trim();

        if (name.isEmpty() || breed.isEmpty() || ageText.isEmpty() || customerId.isEmpty()) {
            showAlert(Alert.AlertType.WARNING, "Validation", "All fields are required.");
            return false;
        }

        try {
            int age = Integer.parseInt(ageText);
            if (age <= 0) {
                showAlert(Alert.AlertType.WARNING, "Validation", "Age must be greater than zero.");
                return false;
            }
        } catch (NumberFormatException e) {
            showAlert(Alert.AlertType.ERROR, "Invalid Input", "Age must be a valid number.");
            return false;
        }

        return true;
    }
}
