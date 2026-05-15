package com.pluralsight;

public class House extends Asset {

    private String address;
    private int condition;
    private int squareFoot;
    private int lotSize;

    public House(String description, String dateAcquired, double originalCost,
                 String address, int condition, int squareFoot, int lotSize) {
        super(description, dateAcquired, originalCost);
        this.address = address;
        this.condition = condition;
        this.squareFoot = squareFoot;
        this.lotSize = lotSize;
    }

    // Override getValue() to calculate house value based on condition.
    // 1 = excellent: $180.00 per square foot
    // 2 = good:      $130.00 per square foot
    // 3 = fair:      $90.00  per square foot
    // 4 = poor:      $80.00  per square foot
    // PLUS 25 cents per square foot of lot size
    @Override
    public double getValue() {
        double pricePerSquareFoot = switch (condition) {
            case 1 -> 180.00;
            case 2 -> 130.00;
            case 3 -> 90.00;
            case 4 -> 80.00;
            default -> 0.00;
        };

        double houseValue = pricePerSquareFoot * squareFoot;
        double lotValue = 0.25 * lotSize;

        return houseValue + lotValue;
    }

    // Returns a readable condition label
    public String getConditionLabel() {
        return switch (condition) {
            case 1 -> "Excellent";
            case 2 -> "Good";
            case 3 -> "Fair";
            case 4 -> "Poor";
            default -> "Unknown";
        };
    }

    // Getters
    public String getAddress() {
        return address;
    }

    public int getCondition() {
        return condition;
    }

    public int getSquareFoot() {
        return squareFoot;
    }

    public int getLotSize() {
        return lotSize;
    }

    // Setters
    public void setAddress(String address) {
        this.address = address;
    }

    public void setCondition(int condition) {
        this.condition = condition;
    }

    public void setSquareFoot(int squareFoot) {
        this.squareFoot = squareFoot;
    }

    public void setLotSize(int lotSize) {
        this.lotSize = lotSize;
    }
}