package org.example;

import java.math.BigDecimal;

public class Vehicle {
    private int vin;
    private int yearRange;
    private String make;
    private String model;
    private String BodyStyle;
    private String Color;
    private int odometer;
    private BigDecimal price;

    public Vehicle(int vin, int yearRange, String make, String model, String bodyStyle, String color, int odometer, BigDecimal price) {
        this.vin = vin;
        this.yearRange = yearRange;
        this.make = make;
        this.model = model;
        BodyStyle = bodyStyle;
        Color = color;
        this.odometer = odometer;
        this.price = price;
    }

    public int getVin() {
        return vin;
    }

    public void setVin(int vin) {
        this.vin = vin;
    }

    public int getYearRange() {
        return yearRange;
    }

    public void setYearRange(int yearRange) {
        this.yearRange = yearRange;
    }

    public String getMake() {
        return make;
    }

    public void setMake(String make) {
        this.make = make;
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public String getBodyStyle() {
        return BodyStyle;
    }

    public void setBodyStyle(String bodyStyle) {
        BodyStyle = bodyStyle;
    }

    public String getColor() {
        return Color;
    }

    public void setColor(String color) {
        Color = color;
    }

    public int getOdometer() {
        return odometer;
    }

    public void setOdometer(int odometer) {
        this.odometer = odometer;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public void setPrice(BigDecimal price) {
        this.price = price;
    }
}



