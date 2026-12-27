package com.example.mediscan;


public class Medicine {
    private String id;
    private String name;
    private String manufacturer;
    private String expiryDate;
    private String Companyscan;
    private String Distributorscan;
    private String Dealerscan;
    private String description;
    private String sideEffects;
    private String dosage;

    // No-argument constructor required for Firestore deserialization
    public Medicine() {
    }

    // Getters and setters
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getManufacturer() {
        return manufacturer;
    }

    public void setManufacturer(String manufacturer) {
        this.manufacturer = manufacturer;
    }

    public String getExpiryDate() {
        return expiryDate;
    }

    public void setExpiryDate(String expiryDate) {
        this.expiryDate = expiryDate;
    }

    public String getCompanyScan() {
    return Companyscan;
    }

    public void setCompanyScan(String companyScan) {
        this.Companyscan = companyScan;
    }

    public String getDistributorScan() {
        return Distributorscan;
    }

    public void setDistributorScan(String distributorScan) {
        this.Distributorscan = distributorScan;
    }
    public Medicine(String name, String description, String sideEffects, String dosage) {
        this.name = name;
        this.description = description;
        this.sideEffects = sideEffects;
        this.dosage = dosage;
    }



    public String getDescription() {
        return description;
    }

    public String getSideEffects() {
        return sideEffects;
    }

    public String getDosage() {
        return dosage;
    }
    public String getDealerScan() {
        return Dealerscan;
    }

    public void setDealerScan(String dealerScan) {
        this.Dealerscan = dealerScan;
    }
}
