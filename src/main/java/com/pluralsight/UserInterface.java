package com.pluralsight;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Scanner;

public class UserInterface {
    public static final Scanner input = new Scanner(System.in);
    private ReceiptTracker receiptTracker;
    private Order currentOrder;

    public UserInterface(ReceiptTracker receiptTracker) {
        if (receiptTracker != null) {
            this.receiptTracker = receiptTracker;
        } else {
            this.receiptTracker = new ReceiptTracker(new ArrayList<>());
        }
        this.currentOrder = new Order(LocalDateTime.now());
    }

    public static void main(String[] args) {
        UserInterface app = new UserInterface(new ReceiptTracker(new ArrayList<>()));
        app.start();
    }

    public void start() {
        String option;
        System.out.println("Welcome to Pizza-Licioussssss\n");

        do {
            System.out.println("""
                    Main Menu
                    A) Create Pizza
                    B) Choose Drink
                    C) Add Garlic Knots
                    D) View Order
                    E) Save Receipt & Checkout
                    X) Exit
                    Enter option: """);

            option = input.nextLine().trim().toUpperCase();

            switch (option) {
                case "A":
                    createPizza();
                    break;
                case "B":
                    addItem(new Drink( Size.MEDIUM,"Cola"));
                    break;
                case "C":
                    addItem(new GarlicKnots());
                    break;
                case "D":
                    showOrder();
                    break;
                case "E":
                    checkout();
                    break;
                case "X":
                    System.out.println("Exiting...");
                    break;
                default:
                    System.out.println("Invalid option, try again.");
                    break;
            }
        } while (!option.equals("X"));
    }
    private void createPizza() {
        System.out.println("Create Your Pizza");

        System.out.println("""
                Size:
                1) Personal (8")
                2) Medium (12")
                3) Large (16")
                """);
        Size sizeSelection;
        switch (input.nextLine().trim()) {
            case "1":
                sizeSelection = Size.SMALL;
                break;
            case "3":
                sizeSelection = Size.LARGE;
                break;
            default:
                sizeSelection = Size.MEDIUM;
                break;
        }

        System.out.println("""
                Crust:
                1) Thin
                2) Regular
                3) Thick
                4) Cauliflower
                """);
        Crust crust;
        switch (input.nextLine().trim()) {
            case "1":
                crust = Crust.THIN;
                break;
            case "3":
                crust = Crust.THICK;
                break;
            case "4":
                crust = Crust.CAULIFLOWER;
                break;
            default:
                crust = Crust.REGULAR;
                break;
        }

        System.out.println("""
                Sauce:
                1) Marinara
                2) Alfredo
                3) Pesto
                4) BBQ
                5) Buffalo
                6) Olive Oil
                """);
        Sauce sauce;
        switch (input.nextLine().trim()) {
            case "2":
                sauce = Sauce.ALFREDO;
                break;
            case "3":
                sauce = Sauce.PESTO;
                break;
            case "4":
                sauce = Sauce.BBQ;
                break;
            case "5":
                sauce = Sauce.BUFFALO;
                break;
            case "6":
                sauce = Sauce.OLIVEOIL;
                break;
            default:
                sauce = Sauce.MARINARA;
                break;
        }
    }
    }
