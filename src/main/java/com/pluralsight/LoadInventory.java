package com.pluralsight;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.HashMap;

public class LoadInventory {
    public static HashMap<String,String> load(){
    HashMap<String,String> inventory = new HashMap<>();
    //file path
    String fileName = "src/main/resources/inventory.csv";


    // open and read file line by line using buffered reader/ wrap in try catch
    try(BufferedReader bufferedReader = new BufferedReader(new FileReader(fileName))) {
        // string to hold each line
        String line;

        //loop theough each line with while loop
        while ((line = bufferedReader.readLine()) != null) {
            //split each line with | delimiter
            String[] parts = line.split("\\|");

            // if statement for 3 parts
            if (parts.length >= 3) {
                String id = parts[0];
                String name = parts[1];
                String price = parts[2];

                // add products using hashmap
                inventory.put(name, "ID: " + id + "Price: " + price);
            }
        }
        // sout
        System.out.println("Inventory loaded");
        // catch/ io exception
    } catch(IOException e){
            System.out.println("Error loading items.");
        }
            // return hashmap
        return inventory;


    }


}
