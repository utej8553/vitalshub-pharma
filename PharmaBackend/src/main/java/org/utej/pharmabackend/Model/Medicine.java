package org.utej.pharmabackend.Model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.DBRef;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "medicines")
public class Medicine {
    @Id
    private String medicineId;
    @DBRef
    @JsonIgnore
    private Pharmacy pharmacy;

    private String name;
    private String genericName;
    private String description;
    private String dosageForm;
    private String manufacturer;
    private Integer quantity;
    private String expiryDate;
    private Boolean prescriptionRequired;

    public Medicine() {
    }

    public String getMedicineId() {
        return medicineId;
    }

    public void setMedicineId(String medicineId) {
        this.medicineId = medicineId;
    }

    public Pharmacy getPharmacy() {
        return pharmacy;
    }

    public void setPharmacy(Pharmacy pharmacy) {
        this.pharmacy = pharmacy;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getGenericName() {
        return genericName;
    }

    public void setGenericName(String genericName) {
        this.genericName = genericName;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getDosageForm() {
        return dosageForm;
    }

    public void setDosageForm(String dosageForm) {
        this.dosageForm = dosageForm;
    }

    public String getManufacturer() {
        return manufacturer;
    }

    public void setManufacturer(String manufacturer) {
        this.manufacturer = manufacturer;
    }

    public Integer getQuantity() {
        return quantity;
    }

    public void setQuantity(Integer quantity) {
        this.quantity = quantity;
    }

    public String getExpiryDate() {
        return expiryDate;
    }

    public void setExpiryDate(String expiryDate) {
        this.expiryDate = expiryDate;
    }

    public Boolean getPrescriptionRequired() {
        return prescriptionRequired;
    }

    public void setPrescriptionRequired(Boolean prescriptionRequired) {
        this.prescriptionRequired = prescriptionRequired;
    }

    public Medicine(String medicineId, Pharmacy pharmacy, String name, String genericName, String description, String dosageForm, String manufacturer, Integer quantity, String expiryDate, Boolean prescriptionRequired) {
        this.medicineId = medicineId;
        this.pharmacy = pharmacy;
        this.name = name;
        this.genericName = genericName;
        this.description = description;
        this.dosageForm = dosageForm;
        this.manufacturer = manufacturer;
        this.quantity = quantity;
        this.expiryDate = expiryDate;
        this.prescriptionRequired = prescriptionRequired;
    }
}
