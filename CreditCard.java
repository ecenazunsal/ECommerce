/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.ecommerce;

public class CreditCard {

private String ccNumber;
private String ccUser;
private String ccSecurityCode;
private String ccExpiration;

public CreditCard(String ccNumber, String ccUser, String ccSecurityCode, String ccExpiration) {
    this.ccNumber = ccNumber;
    this.ccUser = ccUser;
    this.ccSecurityCode = ccSecurityCode;
    this.ccExpiration = ccExpiration;
    }

    public String getCcNumber() {
        return ccNumber;
    }

    public void setCcNumber(String ccNumber) {
        this.ccNumber = ccNumber;
    }

    public String getCcUser() {
        return ccUser;
    }

    public void setCcUser(String ccUser) {
        this.ccUser = ccUser;
    }

    public String getCcSecurityCode() {
        return ccSecurityCode;
    }

    public void setCcSecurityCode(String ccSecurityCode) {
        this.ccSecurityCode = ccSecurityCode;
    }

    public String getCcExpiration() {
        return ccExpiration;
    }

    public void setCcExpiration(String ccExpiration) {
        this.ccExpiration = ccExpiration;
    }


}

