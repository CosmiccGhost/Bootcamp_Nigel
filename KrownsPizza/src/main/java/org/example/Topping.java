package org.example;

import java.math.BigDecimal;

public class Topping {

    private String name;
    private String category;
    private boolean extra;

    public Topping(String name, String category, boolean extra) {
        this.name = name;
        this.category = category;
        this.extra = extra;
    }

    public String getName() {
        return name;
    }

    public String getCategory() {
        return category;
    }

    public boolean isExtra() {
        return extra;
    }
    public BigDecimal getPrice(int pizzaSize) {

        BigDecimal price = BigDecimal.ZERO;

        if (category.equalsIgnoreCase("Meat")) {

            switch (pizzaSize) {
                case 8:
                    price = new BigDecimal("1.00");
                    if (extra) {
                        price = price.add(new BigDecimal("0.50"));
                    }
                    break;

                case 12:
                    price = new BigDecimal("2.00");
                    if (extra) {
                        price = price.add(new BigDecimal("1.00"));
                    }
                    break;

                case 16:
                    price = new BigDecimal("3.00");
                    if (extra) {
                        price = price.add(new BigDecimal("1.50"));
                    }
                    break;
            }

        } else if (category.equalsIgnoreCase("Cheese")) {

            switch (pizzaSize) {
                case 8:
                    price = new BigDecimal("0.75");
                    if (extra) {
                        price = price.add(new BigDecimal("0.30"));
                    }
                    break;

                case 12:
                    price = new BigDecimal("1.50");
                    if (extra) {
                        price = price.add(new BigDecimal("0.60"));
                    }
                    break;

                case 16:
                    price = new BigDecimal("2.25");
                    if (extra) {
                        price = price.add(new BigDecimal("0.90"));
                    }
                    break;
            }
        }

        return price;
    }

    public String getDescription() {
        if (extra) {
            return "Extra " + name;
        }

        return name;
    }
}