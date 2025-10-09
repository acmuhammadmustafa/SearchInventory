package com.pluralsight;

import java.io.*;
import java.util.*;

public class Main {
    public static ArrayList<Item> inventory = getInventoryFromFile();
    public static void main(String[] args) {

        int command;
        do {
            System.out.println("What do you want to do?");
            System.out.println(" 1 - List store's inventory");
            System.out.println(" 2 - Look up item based off ID");
            System.out.println(" 3 - Look up item based on price range");
            System.out.println(" 4 - Add an item");
            System.out.println(" 5 - Quit");
            command = ConsoleHelper.promptForInt("Enter your command");

            switch (command) {
                case 1:
                    listStoreInventory();
                    System.out.println("======================");
                    break;

                case 2:
                    lookupID();
                    System.out.println("======================");
                    break;

                case 3:
                    lookupPriceRange();
                    System.out.println("======================");
                    break;

                case 4:
                    addProduct();
                    System.out.println("======================");
                    break;

                case 5:
                    return;

                default:
                    System.out.println("Invalid input. Please enter a valid number.");
                    System.out.println("======================");
            }
        } while (command != 5);

    }

    private static void listStoreInventory() {
        System.out.println("Products we carry: ");
        for (Item p : inventory){
            System.out.println(p);
        }

    }

    private static void lookupID() {
        int ID = ConsoleHelper.promptForInt("Please enter the ID of the item");
        for (Item p : inventory){
            if (p == null){
                continue;
            }
            if (p.getItemID() == ID){
                displayItem(p);
            }
        }
    }

    private static void lookupPriceRange() {
        Float minPrice = ConsoleHelper.promptForFloat("Please enter the minimum price range you're searching for");
        Float maxPrice = ConsoleHelper.promptForFloat("Please enter the maximum price range you're searching for");

        for (Item p : inventory){
            if (p == null){
                continue;
            }
            if (p.getItemPrice()>= minPrice && p.getItemPrice()<= maxPrice){
                displayItem(p);
            }
        }
    }

    private static void addProduct() {
        int itemID = ConsoleHelper.promptForInt("What is the item ID");
        String itemName = ConsoleHelper.promptForString("What is the item name");
        double itemPrice = ConsoleHelper.promptForDouble("What is the item price");

        Item newItem = new Item(itemID, itemName, itemPrice);
        Main.inventory.add(newItem);

        try  {
            FileWriter fw = new FileWriter("inventory.csv",true);
            BufferedWriter bw = new BufferedWriter(fw);
            bw.newLine();
            bw.write(newItem.getItemID()+"|"+newItem.getItemName()+"|"+ newItem.getItemPrice());
            bw.close();
        } catch (IOException e) {
            System.out.println("Something is wrong with addProduct()...");
        }
        }





    private static void displayItem(Item p){
        System.out.println(p.getItemID()+ " " + p.getItemName() + " $" + p.getItemPrice());
    }






//    public static ArrayList<Item> getInventoryFromCode() {
//        ArrayList<Item> inv = new ArrayList<Item>();
//        inv.add(new Item(4567,"1' 2x4 (grade B)", 9.99));
//        inv.add(new Item(1234,"Hammer", 19.49));
//        inv.add(new Item(2345,"Box of nails", 9.29));
//        inv.add(new Item(1231,"Screwdriver", 12.55));
//        inv.add(new Item(3892,"Wrench", 15.99));
//
//
//
//        return inventory;
//    }

    public static ArrayList<Item> getInventoryFromFile() {
        ArrayList<Item> inventory = new ArrayList<Item>();
        try {
            FileReader fileReader = new FileReader("inventory.csv");
            BufferedReader br = new BufferedReader(fileReader);

            String lineFromString;

            while((lineFromString = br.readLine()) != null){
                String[] parts = lineFromString.split("\\|");
                int id = Integer.parseInt(parts[0]);
                String name = parts[1];
                double price = Double.parseDouble(parts[2]);

                Item p = new Item(id, name, price);
                inventory.add(p);
            }

            br.close();
            fileReader.close();

        } catch (IOException e) {
            System.out.println("Something is wrong..");
        }


        return inventory;
}
}