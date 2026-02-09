/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.midtermexamkatyayanitrivedi;

/**
 *
 * @author trive
 */
public class ProductManager {
    
    
    public static void main (String[] args){
        System.out.println("Product managerment class ");
    }
    //this method calculates the discouted price based on given percentages
    //Katyayani
    public static double calculateDiscount(double price , double discountpercent){
        return price - (price* discountpercent/100);
    }
}
