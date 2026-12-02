package org.example;

import java.util.Scanner;

public class UserInterface {

    private Scanner scanner = new Scanner(System.in);
    private Order currentOrder;
    private ReceiptManager receiptManager = new ReceiptManager();

    public void displayHomeScreen() {

        while (true) {

            System.out.println("\n===== PIZZA-LICIOUS =====");
            System.out.println("1) New Order");
            System.out.println("0) Exit");
            System.out.print("Select an option: ");

            String choice = scanner.nextLine().trim();

            switch (choice) {

                case "1":
                    currentOrder = new Order();
                    displayOrderScreen();
                    break;

                case "0":
                    System.out.println("Thank you for visiting!");
                    return;

                default:
                    System.out.println("Invalid option.");
            }
        }
    }

    public void displayOrderScreen() {

        while (true) {

            System.out.println("\n===== ORDER SCREEN =====");

            if (!currentOrder.isEmpty()) {
                System.out.println(currentOrder.getOrderDetails());
            }

            System.out.println("1) Add Pizza");
            System.out.println("2) Add Drink");
            System.out.println("3) Add Garlic Knots");
            System.out.println("4) Checkout");
            System.out.println("0) Cancel Order");
            System.out.print("Select an option: ");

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

        System.out.println("\n===== CUSTOMIZE YOUR PIZZA =====");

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

        System.out.print("Would you like stuffed crust? (Y/N): ");

        boolean stuffedCrust = scanner.nextLine().trim()
                .equalsIgnoreCase("Y");

        Pizza pizza = new Pizza(size, crustType, stuffedCrust);

        currentOrder.addItem(pizza);

        System.out.println("Pizza added to your order!");
    }

    public void addDrink() {

    }

    public void addGarlicKnots() {

    }

    public void checkout() {

    }
}