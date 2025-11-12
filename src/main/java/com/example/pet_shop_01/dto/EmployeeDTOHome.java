package com.example.pet_shop_01.dto;

import javafx.beans.property.*;

public class EmployeeDTOHome {
    private final StringProperty id;
    private final StringProperty name;
    private final BooleanProperty present;

    public EmployeeDTOHome(String id, String name, boolean present) {
        this.id = new SimpleStringProperty(id);
        this.name = new SimpleStringProperty(name);
        this.present = new SimpleBooleanProperty(present);
    }

    public String getId() {
        return id.get();
    }

    public StringProperty idProperty() {
        return id;
    }

    public String getName() {
        return name.get();
    }

    public StringProperty nameProperty() {
        return name;
    }

    public boolean isPresent() {
        return present.get();
    }

    public BooleanProperty presentProperty() {
        return present;
    }

    public void setPresent(boolean present) {
        this.present.set(present);
    }
}
