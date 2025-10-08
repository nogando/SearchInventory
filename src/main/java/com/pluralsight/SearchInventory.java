package com.pluralsight;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;

public class SearchInventory {



    public static void getInventory(){
        ArrayList<String> products = new ArrayList<>();

        try{
            FileReader fileReader = new FileReader("Inventory.csv");
            BufferedReader bufReader = new BufferedReader(fileReader);



            String input;



            while((input = bufReader.readLine())!= null){



                String[] barSplit = input.split("\\|");

                Product product = new Product(Integer.parseInt(barSplit[0]),barSplit[1],Double.parseDouble(barSplit[2]));



                System.out.printf("\nProduct ID %d: \n%s \n$%.2f\n",product.getId(),product.getProductName(),product.getProductPrice());

            }
        }catch (IOException e){

        }





    }
}
