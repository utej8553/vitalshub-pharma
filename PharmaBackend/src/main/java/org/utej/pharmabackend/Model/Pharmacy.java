package org.utej.pharmabackend.Model;


import lombok.*;

import java.util.*;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.DBRef;
import org.springframework.data.mongodb.core.mapping.Document;



@Document(collection = "pharmacies")
public class Pharmacy {
    @Id
    private String pharmacyId;
    private String name;
    private String licenseNumber;
    private String address;
    private String district;
    private String state;
    private String pincode;
    private String contactNumber;
    private String email;
    private String password;
    private String pharmacistName;
    private String pharmacistId;
    private String pharmacistQualification;
    private String workingTimings;
    @DBRef
    private List<Medicine> medicines = new ArrayList<>();

    public Pharmacy() {
    }

    public Pharmacy(String pharmacyId, String name, String licenseNumber, String address, String district, String state, String pincode, String contactNumber, String email, String password, String pharmacistName, String pharmacistId, String pharmacistQualification, String workingTimings, List<Medicine> medicines) {
        this.pharmacyId = pharmacyId;
        this.name = name;
        this.licenseNumber = licenseNumber;
        this.address = address;
        this.district = district;
        this.state = state;
        this.pincode = pincode;
        this.contactNumber = contactNumber;
        this.email = email;
        this.password = password;
        this.pharmacistName = pharmacistName;
        this.pharmacistId = pharmacistId;
        this.pharmacistQualification = pharmacistQualification;
        this.workingTimings = workingTimings;
        this.medicines = medicines;
    }

    public String getPharmacyId() {
        return pharmacyId;
    }

    public void setPharmacyId(String pharmacyId) {
        this.pharmacyId = pharmacyId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getLicenseNumber() {
        return licenseNumber;
    }

    public void setLicenseNumber(String licenseNumber) {
        this.licenseNumber = licenseNumber;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getDistrict() {
        return district;
    }

    public void setDistrict(String district) {
        this.district = district;
    }

    public String getState() {
        return state;
    }

    public void setState(String state) {
        this.state = state;
    }

    public String getPincode() {
        return pincode;
    }

    public void setPincode(String pincode) {
        this.pincode = pincode;
    }

    public String getContactNumber() {
        return contactNumber;
    }

    public void setContactNumber(String contactNumber) {
        this.contactNumber = contactNumber;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getPharmacistName() {
        return pharmacistName;
    }

    public void setPharmacistName(String pharmacistName) {
        this.pharmacistName = pharmacistName;
    }

    public String getPharmacistId() {
        return pharmacistId;
    }

    public void setPharmacistId(String pharmacistId) {
        this.pharmacistId = pharmacistId;
    }

    public String getPharmacistQualification() {
        return pharmacistQualification;
    }

    public void setPharmacistQualification(String pharmacistQualification) {
        this.pharmacistQualification = pharmacistQualification;
    }

    public String getWorkingTimings() {
        return workingTimings;
    }

    public void setWorkingTimings(String workingTimings) {
        this.workingTimings = workingTimings;
    }

    public List<Medicine> getMedicines() {
        return medicines;
    }

    public void setMedicines(List<Medicine> medicines) {
        this.medicines = medicines;
    }
}
