/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package main;

/**
 *
 * @author Dell
 */
public class Person {
    private String name;
    private int ID;

    // Constructor
    public Person(String name, int ID) {
        this.name = name;
        this.ID = ID;
    }

    // Getters
    public String getName() {
        return name;
    }

    public int getID() {
        return ID;
    }

    // Setters
    public void setName(String name) {
        this.name = name;
    }

    public void setID(int ID) {
        this.ID = ID;
    }

    @Override
    public String toString() {
        return "Name: " + name + ", ID number: " + ID;
    }
}
