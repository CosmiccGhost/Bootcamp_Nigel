package org.example;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

public class Pizza implements MenuItem {

    private int size;
    private String crustType;
    private boolean stuffedCrust;
    private List<Topping> toppings;

    public Pizza(int size, String crustType, boolean stuffedCrust) {
        this.size = size;
        this.crustType = crustType;
        this.stuffedCrust = stuffedCrust;
        this.toppings = new ArrayList<>();
    }

    public int getSize() {
        return size;
    }

    public String getCrustType() {
        return crustType;
    }

    public boolean isStuffedCrust() {
        return stuffedCrust;
    }

    public void setStuffedCrust(boolean stuffedCrust) {
        this.stuffedCrust = stuffedCrust;
    }

    public List<Topping> getToppings() {
        return toppings;
    }

    public boolean addTopping(Topping topping) {

        for (Topping existingTopping : toppings) {

            if (existingTopping.getName().equalsIgnoreCase(topping.getName())
                    && existingTopping.getCategory().equalsIgnoreCase(topping.getCategory())) {

                return false;
            }
        }

        toppings.add(topping);

        return true;
    }

    @Override
    public BigDecimal getPrice() {

        BigDecimal price = BigDecimal.ZERO;

        switch (size) {
            case 8:
                price = new BigDecimal("8.50");
                break;

            case 12:
                price = new BigDecimal("12.00");
                break;

            case 16:
                price = new BigDecimal("16.50");
                break;
        }

        for (Topping topping : toppings) {
            price = price.add(topping.getPrice(size));
        }

        return price;
    }

    @Override
    public String getDescription() {

        String description = size + "\" Pizza\n";
        description += "Crust: " + crustType + "\n";
        description += "Stuffed Crust: " + (stuffedCrust ? "Yes" : "No") + "\n";

        description += "Toppings:\n";

        for (Topping topping : toppings) {
            description += "- " + topping.getDescription() + "\n";
        }

        description += "Price: $" + getPrice();

        return description;
    }
}