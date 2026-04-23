package com.pluralsight;

import java.io.BufferedReader;
import java.io.FileReader;

public class LoadInventory {
    //file path
    String fileName = "src/main/resources/inventory.csv";

    // open and read file line by line using buffered reader/ wrap in try catch
    try (BufferedReader bufferedReader = new BufferedReader(new FileReader(fileName))){
        // string to hold each line
        String line;

        //loop theough each line with while loop
        while((line = bufferedReader.readLine()) != null) {

            String[] parts = line.split("\\|");


            //split each line with | delimiter
            // if statement for 3 parts
            // add products using hashmap
            // sout
            // return hashmap
        }

    }

}
