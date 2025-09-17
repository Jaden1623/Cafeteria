/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Other/File.java to edit this template
 */
package com.mycompany.yoshisample;
import java.util.ArrayList;
import java.util.Scanner;

public class cafeteria {
    
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        boolean newTransaction = true;

        // Menus (ArrayLists)
        ArrayList<String> menu_snack = new ArrayList<>();
        ArrayList<Integer> price_snack = new ArrayList<>();
        ArrayList<String> menu_drink = new ArrayList<>();
        ArrayList<Integer> price_drink = new ArrayList<>();

        // Add snacks
        menu_snack.add("Hotdog");        price_snack.add(25);
        menu_snack.add("Siomai");        price_snack.add(10);
        menu_snack.add("Takoyaki");      price_snack.add(50);
        menu_snack.add("Tiramisu Cake"); price_snack.add(30);

        // Add drinks
        menu_drink.add("Rootbeer");  price_drink.add(20);
        menu_drink.add("Water");     price_drink.add(15);
        menu_drink.add("Royal");     price_drink.add(20);
        menu_drink.add("Tequila");   price_drink.add(80);

        while (newTransaction) {
            // Purchased items (dynamic list)
            ArrayList<String> purchased = new ArrayList<>();

            // --- Require at least 2 meals ---
            System.out.println("\nWelcome to the Cafeteria!");
            System.out.println("Please select your first meal (snack):");
            orderMeal(input, menu_snack, price_snack, purchased);

            System.out.println("\nNow, please select your second meal (drink):");
            orderMeal(input, menu_drink, price_drink, purchased);

            // --- Additional ordering loop ---
            while (true) {
                System.out.print("\nDo you want to order more? (yes/no): ");
                String more = input.next();
                if (more.equalsIgnoreCase("no")) {
                    break; // 🔹 exit the loop
                }

                // Show combined menu
                System.out.println("\n========= FULL MENU =========");
                for (int i = 0; i < menu_snack.size(); i++) {
                    System.out.println("[S" + (i + 1) + "] " + menu_snack.get(i) + " - " + price_snack.get(i) + " pesos");
                }
                for (int i = 0; i < menu_drink.size(); i++) {
                    System.out.println("[D" + (i + 1) + "] " + menu_drink.get(i) + " - " + price_drink.get(i) + " pesos");
                }
                System.out.println("=============================");

                System.out.print("Enter choice (S# for snack, D# for drink): ");
                String choice = input.next();

                if (choice.toUpperCase().startsWith("S")) {
                    int index = Integer.parseInt(choice.substring(1)) - 1;
                    if (index >= 0 && index < menu_snack.size()) {
                        addOrder(input, menu_snack, price_snack, index, purchased);
                    } else {
                        System.out.println("Invalid snack choice!");
                    }
                } else if (choice.toUpperCase().startsWith("D")) {
                    int index = Integer.parseInt(choice.substring(1)) - 1;
                    if (index >= 0 && index < menu_drink.size()) {
                        addOrder(input, menu_drink, price_drink, index, purchased);
                    } else {
                        System.out.println("Invalid drink choice!");
                    }
                } else {
                    System.out.println("Invalid input! Example: S1 or D2");
                }
            }
            
            // --- Computes total ---
            int subtotalAll = 0;
            for (String item : purchased) {
                String[] parts = item.split(" = ");
                subtotalAll += Integer.parseInt(parts[1].replace(" pesos", ""));
            }

            // VAT section
            int vat = (subtotalAll * 12) / 100;
            int totalWithVat = subtotalAll + vat;

            // Discount section
            int discount;
            if (totalWithVat >= 200) {
                discount = (totalWithVat * 35) / 100;
            } else {
                discount = (totalWithVat * 25) / 100;
            }
            int finalTotal = totalWithVat - discount;

            // --- Shows the total before asking for cash ---
            System.out.println("\n========= ORDER SUMMARY =========");
            System.out.println("Subtotal: " + subtotalAll + " pesos");
            System.out.println("VAT (12%): " + vat + " pesos");
            System.out.println("Total with VAT: " + totalWithVat + " pesos");
            System.out.println("Discount: -" + discount + " pesos");
            System.out.println("----------------------------------");
            System.out.println("FINAL TOTAL TO PAY: " + finalTotal + " pesos");
            System.out.println("==================================");

            // Payment validation section
            int cash;
            while (true) {
                System.out.print("\nEnter cash: ");
                cash = input.nextInt();
                if (cash < finalTotal) {
                    System.out.println("Not enough cash! Please enter at least " + finalTotal + " pesos.");
                } else {
                    break;
                }
            }
            int change = cash - finalTotal;

            // --- Receipt ---
            System.out.println("\n=========== RECEIPT ===========");
            for (String item : purchased) {
                System.out.println(item);
            }
            System.out.println("================================");
            System.out.println("Subtotal: " + subtotalAll + " pesos");
            System.out.println("VAT (12%): " + vat + " pesos");
            System.out.println("Total with VAT: " + totalWithVat + " pesos");
            System.out.println("Discount: -" + discount + " pesos");
            System.out.println("--------------------------------");
            System.out.println("FINAL TOTAL: " + finalTotal + " pesos");
            System.out.println("Cash: " + cash + " pesos");
            System.out.println("Change: " + change + " pesos");
            System.out.println("=========== THANK YOU! ==========");

            // Ask if the customer wants another transaction
            System.out.print("\nDo you want to make another order? (yes/no): ");
            String again = input.next();
            if (!again.equalsIgnoreCase("yes")) {
                newTransaction = false;
                System.out.println("System shutting down. Goodbye!");
            }
        }
        input.close();
    }

    // Helper method for first 2 required meals
    public static void orderMeal(Scanner sc, ArrayList<String> menu, ArrayList<Integer> price, ArrayList<String> purchased) {
        for (int i = 0; i < menu.size(); i++) {
            System.out.println("[" + (i + 1) + "] " + menu.get(i) + " - " + price.get(i) + " pesos");
        }
        System.out.print("Enter your choice: ");
        int choice = sc.nextInt();

        if (choice < 1 || choice > menu.size()) {
            System.out.println("Invalid choice! Try again.");
            orderMeal(sc, menu, price, purchased); // retry
            return;
        }

        int index = choice - 1;
        addOrder(sc, menu, price, index, purchased);
    }

    // Helper method to add orders
    public static void addOrder(Scanner sc, ArrayList<String> menu, ArrayList<Integer> price, int index, ArrayList<String> purchased) {
        System.out.println("You chose: " + menu.get(index) + " (" + price.get(index) + " pesos each)");
        System.out.print("Enter quantity: ");
        int quantity = sc.nextInt();

        int subtotal = price.get(index) * quantity;
        purchased.add(menu.get(index) + " x " + quantity + " = " + subtotal + " pesos");

        System.out.println(menu.get(index) + " added to cart!");
    }
}


