/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.ecommerce;

public class ECommerce {

    public static void main(String[] args) {
        
    User u1 = new User("AliCakir08","Ali","Çakır","08.09.2000","ruhi123","alicakir0809@gmail.com","GOP-Mah.","Atatürk-Cad.");
    User u2 = new User("Kara02Ayse","Ayşe","Kara","06,01,2002","password","aysekara02@gmail.com","Fevzipaşa-Mah.","Fatih-Cad.");
    
    CreditCard cc1 = new CreditCard("2456018631750642","Ayşe","11/30","257");
    CreditCard cc2 = new CreditCard("6753215049532048","Ali","10/29","169");
    
    Product p1 = new Product("Laptop","Black","Electronics",10,2.5,"Laptop with a high-performance Intel Core i7 13th generation processor."); // #REKLAM
    Product p2 = new Product("Headset","White","Accessories",20,0.2,"Comfortable use anywhere with noise-canceling feature.");
    Product p3 = new Product("Phone","Pink","Electronics",15,0.4,"The battery goes up to 48 hours of usage.");
    
    Order o1 = new Order(u1,p1,1,cc1); // Ali is using Ayşe's card :O
    o1.placeOrder();
    
    Order o2 = new Order(u1,p2,1,cc2);
    o2.placeOrder();
    
    Order o3 = new Order(u2,p3,2,cc1);
    o3.placeOrder();
    
    u1.addFavoriteProduct(p1);
    u2.addFavoriteProduct(p3);
    u2.addFavoriteProduct(p2);
    u2.addFavoriteProduct(p2); // Second attempt of adding a product to favorites list.
    
    u1.addCreditCard(cc1);
    u1.addCreditCard(cc2);
    u2.addCreditCard(cc1);
    
    u1.showOrderedProducts();
    u1.showFavoriteProducts();
    u1.showCreditCards();
    
    u2.showOrderedProducts();
    u2.showFavoriteProducts();
    u2.showCreditCards();
    
    }
}

