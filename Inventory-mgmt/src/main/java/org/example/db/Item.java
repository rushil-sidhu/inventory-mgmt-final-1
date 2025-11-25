package org.example.db;

public class Item {
    private long id;
    private String name;
    private int quantity;
    private String unit;
    private double averageDailyConsumption;
    private int lowThresholdLimit;
    private String notes;
    private long updatedTime;

    public Item(long id, String name, int quantity, String unit, double averageDailyConsumption, int lowThresholdLimit, String notes, long updatedTime) {
        this.id = id;
        this.name = name;
        this.quantity = quantity;
        this.unit = unit;
        this.averageDailyConsumption = averageDailyConsumption;
        this.lowThresholdLimit = lowThresholdLimit;
        this.notes = notes;
        this.updatedTime = updatedTime;
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public String getUnit() {
        return unit;
    }

    public void setUnit(String unit) {
        this.unit = unit;
    }

    public double getAverageDailyConsumption() {
        return averageDailyConsumption;
    }

    public void setAverageDailyConsumption(double averageDailyConsumption) {
        this.averageDailyConsumption = averageDailyConsumption;
    }

    public int getLowThresholdLimit() {
        return lowThresholdLimit;
    }

    public void setLowThresholdLimit(int lowThresholdLimit) {
        this.lowThresholdLimit = lowThresholdLimit;
    }

    public String getNotes() {
        return notes;
    }

    public void setNotes(String notes) {
        this.notes = notes;
    }
    public long getUpdatedTime() {
        return updatedTime;
    }
}