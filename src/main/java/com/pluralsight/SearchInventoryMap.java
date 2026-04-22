package com.pluralsight;

import java.io.BufferedReader;
import java.io.FileReader;
import java.util.HashMap;
import java.util.Scanner;

public class SearchInventoryMap {

    public static HashMap<Integer, Product> inventory =
            new HashMap<Integer, Product>();

    public static void main(String[] args) {
        // this method loads product objects into inventory
        loadInventory();
        Scanner scanner = new Scanner(System.in);
        boolean isDone = false;

        // Allows for search of multiple products.

        while (!isDone) {
            System.out.print("What item # are you interested in? ");
            int id = scanner.nextInt();
            Product matchedProduct = inventory.get(id);
            if (matchedProduct == null) {
                System.out.println("We don't carry that product");
            } else {
                System.out.printf("We carry %s and the price is $%.2f",
                        matchedProduct.getName(), matchedProduct.getPrice());
            }
            System.out.print("\nDo you want to search again (y/n) ?: ");
            char choice = scanner.next().charAt(0);
            if (choice == 'n' || choice == 'N') {
                isDone = true;
                System.out.println("Have a nice day!");
            }
            System.out.println();
        }
    }

    private static void loadInventory() {
        // Gets info from "inventory.csv" and puts it into our static ArrayList
        try {
            BufferedReader reader = new BufferedReader(new FileReader("inventory.csv"));
            String line;
            while ((line = reader.readLine()) != null) {
                // Makes sure to take out extra quotations before splitting our line.
                if (line.charAt(0) == '"') {
                    line = line.substring(1, line.length() - 1);
                    line = line.replace("\"\"", "\"");
                }
                String[] productInfo = line.split("\\|");
                int id = Integer.parseInt(productInfo[0]);
                String name = productInfo[1];
                double price = Double.parseDouble(productInfo[2]);
                inventory.put(id, new Product(id, name, price));

            }
            reader.close();
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());

        }

    }

}
