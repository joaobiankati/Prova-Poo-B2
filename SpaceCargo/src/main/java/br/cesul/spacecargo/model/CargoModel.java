package br.cesul.spacecargo.model;

import java.util.Objects;
import java.util.UUID;

//Classe pronta, nao precisa mexer
public class CargoModel {
    private String id;
    private String description;
    private String destination;
    private double weight;
    private boolean fragile;

    public CargoModel() {
        this.id = UUID.randomUUID().toString();
        this.description = "";
        this.destination = "";
        this.weight = 0.0;
        this.fragile = false;
    }

    public CargoModel(String description, String destination, double weight, boolean fragile) {
        this();
        this.description = description;
        this.destination = destination;
        this.weight = weight;
        this.fragile = fragile;
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public String getDestination() { return destination; }
    public void setDestination(String destination) { this.destination = destination; }

    public double getWeight() { return weight; }
    public void setWeight(double weight) { this.weight = weight; }

    public boolean isFragile() { return fragile; }
    public void setFragile(boolean fragile) { this.fragile = fragile; }

}