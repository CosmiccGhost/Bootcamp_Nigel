package org.example;

import java.util.Scanner;

public class UserInterface {

    private Scanner scanner = new Scanner(System.in);
    private Order currentOrder;
    private ReceiptManager receiptManager = new ReceiptManager();

    public void displayHomeScreen() {

        while (true) {

            Animations.displayHeader("MAIN TERMINAL");

            Animations.displayOption("01", "NEW ORDER");
            Animations.displayOption("00", "TERMINATE SESSION");

            Animations.displayPrompt();


            String choice = scanner.nextLine().trim();

            switch (choice) {

                case "01":
                case "1":
                    Animations.loadingBar("INITIALIZING NEW ORDER...");
                    currentOrder = new Order();
                    displayOrderScreen();
                    break;

                case "00":
                case "0":

                default:
                    System.out.println("Invalid option.");
            }
        }
    }

    public void displayOrderScreen() {

        while (true) {

            Animations.displayHeader("ORDER TERMINAL");

            if (!currentOrder.isEmpty()) {
                System.out.println(currentOrder.getOrderDetails());
            }

            Animations.displayOption("1", "CUSTOMIZE PIZZA");
            Animations.displayOption("2", "ADD BEVERAGE");
            Animations.displayOption("3", "ADD GARLIC KNOTS");
            Animations.displayOption("4", "PROCEED TO CHECKOUT");
            Animations.displayOption("0", "ABORT ORDER");

            Animations.displayPrompt();
            String choice = scanner.nextLine().trim();

            switch (choice) {

                case "1":
                    addPizza();
                    break;

                case "2":
                    addDrink();
                    break;

                case "3":
                    addGarlicKnots();
                    break;

                case "4":
                    checkout();
                    if (currentOrder == null) {
                        return;
                    }
                    break;

                case "0":
                    currentOrder = null;
                    System.out.println("Order canceled.");
                    return;

                default:
                    System.out.println("Invalid option.");
            }
        }
    }
    public void addPizza() {

        Animations.displayHeader("PIZZA CUSTOMIZATION");

        System.out.println("1) Thin");
        System.out.println("2) Regular");
        System.out.println("3) Thick");
        System.out.println("4) Cauliflower");
        System.out.print("Select your crust: ");

        String crustChoice = scanner.nextLine().trim();
        String crustType;

        switch (crustChoice) {
            case "1":
                crustType = "Thin";
                break;
            case "2":
                crustType = "Regular";
                break;
            case "3":
                crustType = "Thick";
                break;
            case "4":
                crustType = "Cauliflower";
                break;
            default:
                System.out.println("Invalid crust selection.");
                return;
        }

        System.out.println("\n1) Personal - 8\"");
        System.out.println("2) Medium - 12\"");
        System.out.println("3) Large - 16\"");
        System.out.print("Select your pizza size: ");

        String sizeChoice = scanner.nextLine().trim();
        int size;

        switch (sizeChoice) {
            case "1":
                size = 8;
                break;
            case "2":
                size = 12;
                break;
            case "3":
                size = 16;
                break;
            default:
                System.out.println("Invalid size selection.");
                return;
        }

        Pizza pizza = new Pizza(size, crustType, false);

        System.out.print("Would you like stuffed crust? (Y/N): ");

        boolean stuffedCrust = scanner.nextLine().trim()
                .equalsIgnoreCase("Y");

        pizza.setStuffedCrust(stuffedCrust);

        addMeatToppings(pizza);

        addCheeseToppings(pizza);

        addRegularToppings(pizza);

        addSauces(pizza);

        addSides(pizza);

        currentOrder.addItem(pizza);

        System.out.println("Pizza added to your order!");
    }

    public void addMeatToppings(Pizza pizza) {

        String[] meats = {
                "Pepperoni",
                "Sausage",
                "Ham",
                "Bacon",
                "Chicken",
                "Meatball"
        };

        while (true) {

            Animations.displayHeader("MEAT SELECTION");

            for (int i = 0; i < meats.length; i++) {
                Animations.displayOption(String.valueOf(i + 1), meats[i]);
            }

            System.out.println("0) Continue");
            System.out.print("Select a meat: ");

            String choice = scanner.nextLine().trim();

            if (choice.equals("0")) {
                return;
            }

            try {
                int index = Integer.parseInt(choice) - 1;

                if (index >= 0 && index < meats.length) {

                    boolean alreadySelected = false;

                    for (Topping existing : pizza.getToppings()) {
                        if (existing.getName().equalsIgnoreCase(meats[index])
                                && existing.getCategory().equalsIgnoreCase("Meat")) {
                            alreadySelected = true;
                            break;
                        }
                    }

                    if (alreadySelected) {
                        System.out.println(Animations.RED +
                                "[ ERROR ] You already selected " +
                                meats[index] + "!" + Animations.RESET);

                        Animations.delay(2000);
                        continue;
                    }

                    System.out.print("Extra meat? (Y/N): ");

                    boolean extra = scanner.nextLine().trim()
                            .equalsIgnoreCase("Y");

                    Topping topping = new Topping(
                            meats[index], "Meat", extra);

                    if (pizza.addTopping(topping)) {
                        System.out.println(Animations.GREEN +
                                "[ OK ] " + meats[index] + " added!"
                                + Animations.RESET);
                    } else {
                        System.out.println("Unable to add topping.");
                    }

                    Animations.delay(1000);

                } else {
                    System.out.println("Invalid selection.");
                }

            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number.");
            }
        }
    }

    public void addCheeseToppings(Pizza pizza) {

        String[] cheeses = {
                "Mozzarella",
                "Parmesan",
                "Ricotta",
                "Goat Cheese",
                "Feta"
        };

        while (true) {

            Animations.displayHeader("CHEESE SELECTION");

            for (int i = 0; i < cheeses.length; i++) {
                Animations.displayOption(String.valueOf(i + 1), cheeses[i]);
            }

            System.out.println("0) Continue");
            System.out.print("Select a cheese: ");

            String choice = scanner.nextLine().trim();

            if (choice.equals("0")) {
                return;
            }

            try {
                int index = Integer.parseInt(choice) - 1;

                if (index >= 0 && index < cheeses.length) {

                    boolean alreadySelected = false;

                    for (Topping existing : pizza.getToppings()) {
                        if (existing.getName().equalsIgnoreCase(cheeses[index])
                                && existing.getCategory().equalsIgnoreCase("Cheese")) {
                            alreadySelected = true;
                            break;
                        }
                    }

                    if (alreadySelected) {
                        System.out.println(Animations.RED +
                                "[ ERROR ] You already selected " +
                                cheeses[index] + "!" + Animations.RESET);

                        Animations.delay(2000);
                        continue;
                    }

                    System.out.print("Extra cheese? (Y/N): ");

                    boolean extra = scanner.nextLine().trim()
                            .equalsIgnoreCase("Y");

                    Topping topping = new Topping(
                            cheeses[index], "Cheese", extra);

                    if (pizza.addTopping(topping)) {
                        System.out.println(Animations.GREEN +
                                "[ OK ] " + cheeses[index] + " added!"
                                + Animations.RESET);
                    } else {
                        System.out.println("Unable to add topping.");
                    }

                    Animations.delay(1000);

                } else {
                    System.out.println("Invalid selection.");
                }

            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number.");
            }
        }
    }
    public void addRegularToppings(Pizza pizza) {

        String[] toppings = {
                "Onions",
                "Mushrooms",
                "Bell Peppers",
                "Olives",
                "Tomatoes",
                "Spinach",
                "Basil",
                "Pineapple",
                "Anchovies"
        };

        while (true) {

            Animations.displayHeader("REGULAR TOPPINGS");

            for (int i = 0; i < toppings.length; i++) {
                Animations.displayOption(String.valueOf(i + 1), toppings[i]);
            }

            System.out.println("0) Continue");
            System.out.print("Select a topping: ");

            String choice = scanner.nextLine().trim();

            if (choice.equals("0")) {
                return;
            }

            try {
                int index = Integer.parseInt(choice) - 1;

                if (index >= 0 && index < toppings.length) {

                    boolean alreadySelected = false;

                    for (Topping existing : pizza.getToppings()) {
                        if (existing.getName().equalsIgnoreCase(toppings[index])
                                && existing.getCategory().equalsIgnoreCase("Regular")) {
                            alreadySelected = true;
                            break;
                        }
                    }

                    if (alreadySelected) {
                        System.out.println(Animations.RED +
                                "[ ERROR ] You already selected " +
                                toppings[index] + "!" + Animations.RESET);

                        Animations.delay(2000);
                        continue;
                    }

                    System.out.print("Extra topping? (Y/N): ");

                    boolean extra = scanner.nextLine().trim()
                            .equalsIgnoreCase("Y");

                    Topping topping = new Topping(
                            toppings[index], "Regular", extra);

                    if (pizza.addTopping(topping)) {
                        System.out.println(Animations.GREEN +
                                "[ OK ] " + toppings[index] + " added!"
                                + Animations.RESET);
                    } else {
                        System.out.println("Unable to add topping.");
                    }

                    Animations.delay(1000);

                } else {
                    System.out.println("Invalid selection.");
                }

            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number.");
            }
        }
    }

    public void addSauces(Pizza pizza) {

        String[] sauces = {
                "Marinara",
                "Alfredo",
                "Pesto",
                "BBQ",
                "Buffalo",
                "Olive Oil"
        };

        while (true) {

            Animations.displayHeader("SAUCE SELECTION");

            for (int i = 0; i < sauces.length; i++) {
                Animations.displayOption(String.valueOf(i + 1), sauces[i]);
            }

            System.out.println("0) Continue");
            System.out.print("Select a sauce: ");

            String choice = scanner.nextLine().trim();

            if (choice.equals("0")) {
                return;
            }

            try {
                int index = Integer.parseInt(choice) - 1;

                if (index >= 0 && index < sauces.length) {

                    boolean alreadySelected = false;

                    for (Topping existing : pizza.getToppings()) {
                        if (existing.getName().equalsIgnoreCase(sauces[index])
                                && existing.getCategory().equalsIgnoreCase("Sauce")) {
                            alreadySelected = true;
                            break;
                        }
                    }

                    if (alreadySelected) {
                        System.out.println(Animations.RED +
                                "[ ERROR ] You already selected " +
                                sauces[index] + "!" + Animations.RESET);

                        Animations.delay(2000);
                        continue;
                    }

                    System.out.print("Extra sauce? (Y/N): ");

                    boolean extra = scanner.nextLine().trim()
                            .equalsIgnoreCase("Y");

                    Topping topping = new Topping(
                            sauces[index], "Sauce", extra);

                    if (pizza.addTopping(topping)) {
                        System.out.println(Animations.GREEN +
                                "[ OK ] " + sauces[index] + " added!"
                                + Animations.RESET);
                    } else {
                        System.out.println("Unable to add sauce.");
                    }

                    Animations.delay(1000);

                } else {
                    System.out.println("Invalid selection.");
                }

            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number.");
            }
        }
    }


    public void addSides(Pizza pizza) {

        Animations.displayHeader("SIDE SELECTION");


        System.out.print("Would you like red pepper? (Y/N): ");

        if (scanner.nextLine().trim().equalsIgnoreCase("Y")) {
            pizza.addTopping(
                    new Topping("Red Pepper", "Side", false));
        }

        System.out.print("Would you like parmesan? (Y/N): ");

        if (scanner.nextLine().trim().equalsIgnoreCase("Y")) {
            pizza.addTopping(
                    new Topping("Parmesan", "Side", false));
        }
    }


    public void addDrink() {

        Animations.displayHeader("BEVERAGE SELECTION");

        System.out.println("1) Small - $2.00");
        System.out.println("2) Medium - $2.50");
        System.out.println("3) Large - $3.00");
        System.out.print("Select your drink size: ");

        String choice = scanner.nextLine().trim();
        String size;

        switch (choice) {
            case "1":
                size = "Small";
                break;
            case "2":
                size = "Medium";
                break;
            case "3":
                size = "Large";
                break;
            default:
                System.out.println("Invalid size selection.");
                return;
        }

        System.out.print("Enter your drink flavor: ");
        String flavor = scanner.nextLine().trim();

        if (flavor.isEmpty()) {
            System.out.println("Flavor cannot be empty.");
            return;
        }

        Drink drink = new Drink(size, flavor);

        currentOrder.addItem(drink);

        System.out.println("Drink added to your order!");
    }

    public void addGarlicKnots() {

        GarlicKnots garlicKnots = new GarlicKnots();

        currentOrder.addItem(garlicKnots);

        System.out.println("Garlic knots added to your order!");
    }

    public void checkout() {

        if (currentOrder.isEmpty()) {
            System.out.println("Your order is empty!");
            return;
        }

        Animations.displayHeader("CHECKOUT TERMINAL");


        System.out.println(currentOrder.getOrderDetails());

        System.out.println("1) Confirm Order");
        System.out.println("0) Cancel Order");
        System.out.print("Select an option: ");

        String choice = scanner.nextLine().trim();

        switch (choice) {

            case "1":

                if (receiptManager.saveReceipt(currentOrder)) {

                    Animations.checkoutAnimation();

                    currentOrder = null;

                } else {

                    System.out.println(Animations.RED +
                            "[ ERROR ] Unable to complete order. Please try again."
                            + Animations.RESET);
                }

                break;

            case "0":
                currentOrder = null;
                System.out.println("Order canceled.");
                break;

            default:
                System.out.println("Invalid selection.");
        }
    }

}