package com.fullstack.FullStack.domain;

import jakarta.persistence.*;

@Entity
public class Car {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    private String brand, model, color, registration;

    private int price, modelYear;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name ="owner")
    private Owner owner;

    //required for hibernate (Idk why, but it does :/)
    public Car() {}

    public Car(String brand, String model, String color, String registration, int price, int modelYear, Owner owner) {
        super();
        this.brand = brand;
        this.model = model;
        this.color = color;
        this.registration = registration;
        this.price = price;
        this.modelYear = modelYear;
        this.owner = owner;
    }

    public Long getId() {
        return id;
    }

    /* not using setter for 'id' as it is auto-generated
    public void setId(Long id) {
        this.id = id;
    }
     */

    public String getBrand() {
        return brand;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public String getRegistration() {
        return registration;
    }

    public void setRegistration(String registration) {
        this.registration = registration;
    }

    public int getPrice() {
        return price;
    }

    public void setPrice(int price) {
        this.price = price;
    }

    public int getModelYear() {
        return modelYear;
    }

    public void setModelYear(int modelYear) {
        this.modelYear = modelYear;
    }

    public Owner getOwner() {
        return owner;
    }

    public void setOwner(Owner owner) {
        this.owner = owner;
    }
}
