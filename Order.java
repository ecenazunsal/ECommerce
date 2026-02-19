/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.ecommerce;

public class Order {
    private User user;
    private Product product;
    private int quantity;
    private CreditCard creditCard;

    public Order(User user, Product product, int quantity, CreditCard creditCard) {
        this.user = user;
        this.product = product;
        this.quantity = quantity;
        this.creditCard = creditCard;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public Product getProduct() {
        return product;
    }

    public void setProduct(Product product) {
        this.product = product;
    }

    public CreditCard getCreditCard() {
        return creditCard;
    }

    public void setCreditCard(CreditCard creditCard) {
        this.creditCard = creditCard;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public void placeOrder() {
        System.out.println("Placing order using credit card: " + creditCard.getCcNumber() + " by this user: " + user.getUsername());
        user.orderProduct(product, quantity);
    }
}