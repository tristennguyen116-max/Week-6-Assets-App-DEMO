package com.pluralsight;

public class Vehicle extends Asset {

    private String makeModel;
    private int year;
    private int odometer;

    public Vehicle(String description, String dateAcquired, double originalCost,
                   String makeModel, int year, int odometer) {
        super(description, dateAcquired, originalCost);
        this.makeModel = makeModel;
        this.year = year;
        this.odometer = odometer;
    }

    // Override getValue() to calculate vehicle value based on age and mileage.
    // 0-3 years old:   3% reduced value per year
    // 4-6 years old:   6% reduced value per year
    // 7-10 years old:  8% reduced value per year
    // over 10 years:   $1000.00
    // MINUS 25% if over 100,000 miles
    // UNLESS makeModel contains "Honda" or "Toyota"
    @Override
    public double getValue() {
        int currentYear = 2026;
        int age = currentYear - year;

        double value;

        if (age <= 3) {
            // Reduce by 3% per year
            value = getOriginalCost() * Math.pow(1 - 0.03, age);
        } else if (age <= 6) {
            // Reduce by 6% per year
            value = getOriginalCost() * Math.pow(1 - 0.06, age);
        } else if (age <= 10) {
            // Reduce by 8% per year
            value = getOriginalCost() * Math.pow(1 - 0.08, age);
        } else {
            // Over 10 years old is worth $1000
            value = 1000.00;
        }

        // Check if over 100,000 miles and not a Honda or Toyota
        boolean isHighMileage = odometer > 100000;
        boolean isReliableBrand = makeModel.contains("Honda") || makeModel.contains("Toyota");

        if (isHighMileage && !isReliableBrand) {
            value = value * 0.75;
        }

        return value;
    }

    // Getters
    public String getMakeModel() {
        return makeModel;
    }

    public int getYear() {
        return year;
    }

    public int getOdometer() {
        return odometer;
    }

    // Setters
    public void setMakeModel(String makeModel) {
        this.makeModel = makeModel;
    }

    public void setYear(int year) {
        this.year = year;
    }

    public void setOdometer(int odometer) {
        this.odometer = odometer;
    }
}