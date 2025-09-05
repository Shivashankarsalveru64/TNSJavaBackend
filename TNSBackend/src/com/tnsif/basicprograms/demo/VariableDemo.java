package com.tnsif.basicprograms.demo;

public class VariableDemo {
    String name; // INSTANCE VARIABLE
    static String collegeName = "KPRIT"; // STATIC VARIABLE

    void display() {
        name = "Shiva";  // or this.name = "Shiva";
        System.out.println("DATA IN INSTANCE VARIABLE: " + name);
        System.out.println("DATA IN STATIC VARIABLE: " + VariableDemo.collegeName);
    }
}

