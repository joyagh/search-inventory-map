package com.pluralsight;

import java.util.HashMap;
import java.util.Scanner;

public class Main {



    public static void main(String[] args) {
        HashMap<String,String> inventory = LoadInventory.load();
        // called loadInventory

        Scanner input = new Scanner(System.in); // created scanner for input
        // Welcome Message
        System.out.println(" Welcome to Our Inventory Search! ");

        // Ask user to enter product name
        System.out.print("Product Name: ");
        String productName = input.nextLine();
        //search hashmap for product using if statement/contains key?
        if (inventory.containsKey(productName)){
            System.out.println("Product found: " + productName + "ID: " + inventory.get(productName));
        } else {
            System.out.println("Product not found.");
        }


    }
}
