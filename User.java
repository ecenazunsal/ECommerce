/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.ecommerce;

import java.util.ArrayList;
import java.util.List;

public class User {
    private String username;
    private String name;
    private String surname;
    private String dateOfBirth;
    private String password;
    private String eMail;
    private String homeAddress;
    private String workAddress;
    private List<Product> orderedProducts;
    private List<Product> favoriteProducts;
    private List<CreditCard> creditCards;

    public User(String username, String name, String surname, String dateOfBirth, String password, String eMail, String homeAddress, String workAddress) {
        this.username = username;
        this.name = name;
        this.surname = surname;
        this.dateOfBirth = dateOfBirth;
        this.password = password;
        this.eMail = eMail;
        this.homeAddress = homeAddress;
        this.workAddress = workAddress;
        this.orderedProducts = new ArrayList<>();
        this.favoriteProducts = new ArrayList<>();
        this.creditCards = new ArrayList<>();
    }
    
    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getSurname() {
        return surname;
    }

    public void setSurname(String surname) {
        this.surname = surname;
    }

    public String getDateOfBirth() {
        return dateOfBirth;
    }

    public void setDateOfBirth(String dateOfBirth) {
        this.dateOfBirth = dateOfBirth;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String geteMail() {
        return eMail;
    }

    public void seteMail(String eMail) {
        this.eMail = eMail;
    }

    public String getHomeAddress() {
        return homeAddress;
    }

    public void setHomeAddress(String homeAddress) {
        this.homeAddress = homeAddress;
    }

    public String getWorkAddress() {
        return workAddress;
    }

    public void setWorkAddress(String workAddress) {
        this.workAddress = workAddress;
    }

    public List<Product> getOrdered() {
        return orderedProducts;
    }

    public List<Product> getFavorites() {
        return favoriteProducts;
    }

    public List<CreditCard> getCards() {
        return creditCards;
    }

    public void addCreditCard(CreditCard card) {
        creditCards.add(card);
    }

    public void orderProduct(Product product, int quantity) {
        if (product.reduceStock(quantity)) {
            for (int i = 0; i < quantity; i++) {
                orderedProducts.add(product);
            }
            System.out.println("Order of " + quantity + " unit(s) of " + product.getName() + " has/have successfully been made for: " + this.username + "\n");
        }
    }

    public void addFavoriteProduct(Product product) {
        if (!favoriteProducts.contains(product)) {
            favoriteProducts.add(product);
            System.out.println(product.getName() + " has been added to favorites of: " + this.username);
        } else {
            System.out.println(product.getName() + " has already been in favorites of: " + this.username);
        }
    }

    public void showFavoriteProducts() {
        System.out.println("\n Favorite Products of " + this.username + ": ");
        if (favoriteProducts.isEmpty()) {
            System.out.println("No favorite products.");
        } else {
            for (Product product : favoriteProducts) {
                System.out.println("- " + product.getName());
            }
        }
    }

    public void showOrderedProducts() {
        System.out.println("\n Ordered Products of " + this.username + ": ");
        if (orderedProducts.isEmpty()) {
            System.out.println("No ordered products.");
            System.out.println(" ");
        } else {
            for (Product product : orderedProducts) {
                System.out.println("- " + product.getName());
            }
        }
    }

    public void showCreditCards() {
        System.out.println("\n Saved Credit Cards of " + this.username + ": ");
        if (creditCards.isEmpty()) {
            System.out.println("No credit cards saved.");
        } else {
            for (CreditCard card : creditCards) {
                System.out.println("- Card ending with: ************" + card.getCcNumber().substring(card.getCcNumber().length() - 4));
            }
        }
    }
}
