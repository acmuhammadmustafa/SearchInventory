package com.pluralsight;

import java.beans.PropertyDescriptor;
import java.io.*;
import java.util.*;

public class Main {
    //    private static Items[] inv = new Inventory[5];
    public static void main(String[] args) {

        ArrayList<Items> inv = getInventory();

        Scanner scanner = new Scanner(System.in);

        System.out.println("Inventory contains: ");

        for (Items items : inv) {

            System.out.printf("%d | %s | Price: $%.2f\n", items.getItemID(), items.getItemName(), items.getItemPrice());
        }



        // open the writer and reader file:
        // FileWriter fileWriter = new FileWriter();
//        FileReader fileReader = new FileReader("inventory.csv");
       // BufferedWriter buffWriter = new BufferedWriter();
//        BufferedReader buffReader = new BufferedReader(fileReader);


        // ArrayList, Get rid of prices,


//        int command;
//        do {
//            System.out.println("What do you want to do?");
//            System.out.println(" 1 - List store's inventory");
//            System.out.println(" 2 - Add item to store's inventory");
//            System.out.println(" 3 - Quit");
//            command = ConsoleHelper.promptForInt("Enter your command");
//
//            switch (command) {
//                case 1:
//                    listStoreInventory();
//                    break;
//
//                case 2:
//                    addItem();
//                    break;
//
//                case 3:
//                    return;
//
//                default:
//                    System.out.printf("Invalid input. Please enter a valid number.");
//            }
//        } while (command != 3);

    }

    public static ArrayList<Items> getInventory() {
        ArrayList <Items> inv = new ArrayList<Items>();

        inv.add(new Items(4567,"10' 2x4 (grade B)", 9.99));
        inv.add(new Items(1234,"Hammer", 19.49));
        inv.add(new Items(2345,"Box of nails", 9.29));
        inv.add(new Items(1231,"Screwdriver", 12.55));
        inv.add(new Items(3892,"Wrench", 15.99));


        return inv;
    }

    private static void listStoreInventory() {
        System.out.println("Listing out store's inventory...");
//        for(Items i : items ){
//            if (i == null){
//                continue;
//            }
//            System.out.println(i.getItemID() + " | " + i.getItemName() + " | $" + i.getItemPrice());
//        }
//    }


    }
}