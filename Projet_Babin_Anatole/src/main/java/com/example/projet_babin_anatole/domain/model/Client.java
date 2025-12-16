package com.example.projet_babin_anatole.domain.model;

import java.util.ArrayList;
import java.util.List;

/**
 * Domain model representing a bank client.
 */
public class Client {

    private Long id;
    private String name;
    private String surname;
    private String address;
    private String postalCode;
    private String city;
    private String phone;
    private Long advisorId;
    private List<Long> accountIds;
    private List<Long> bankCardIds;

    public Client() {
        this.accountIds = new ArrayList<>();
        this.bankCardIds = new ArrayList<>();
    }

    public Client(Long id, String name, String surname, String address, String postalCode, 
                  String city, String phone, Long advisorId) {
        this.id = id;
        this.name = name;
        this.surname = surname;
        this.address = address;
        this.postalCode = postalCode;
        this.city = city;
        this.phone = phone;
        this.advisorId = advisorId;
        this.accountIds = new ArrayList<>();
        this.bankCardIds = new ArrayList<>();
    }

    // Getters and Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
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

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getPostalCode() {
        return postalCode;
    }

    public void setPostalCode(String postalCode) {
        this.postalCode = postalCode;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public Long getAdvisorId() {
        return advisorId;
    }

    public void setAdvisorId(Long advisorId) {
        this.advisorId = advisorId;
    }

    public List<Long> getAccountIds() {
        return accountIds;
    }

    public void setAccountIds(List<Long> accountIds) {
        this.accountIds = accountIds;
    }

    public List<Long> getBankCardIds() {
        return bankCardIds;
    }

    public void setBankCardIds(List<Long> bankCardIds) {
        this.bankCardIds = bankCardIds;
    }
}
