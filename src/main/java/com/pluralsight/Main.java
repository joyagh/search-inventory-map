package com.pluralsight;

import java.util.HashMap;
import java.util.Scanner;

public class Main {

    HashMap <String,String> inventory = new Hashmap<>();

    public static void main(String[] args) {
        loadInventory(); // called loadInventory

        Scanner input = new Scanner(System.in); // created scanner for input
        // Welcome Message
        System.out.println(" Welcome to Our Inventory Search! ");

        // Ask user to enter product name
        System.out.print("Product Name: ");
        String productName = input.next();
        //search hashmap for product using if statement/contains key?


    }
}
