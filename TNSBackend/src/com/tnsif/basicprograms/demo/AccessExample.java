package com.tnsif.basicprograms.demo;

class AccessExample {
    // Fields with different access levels
    public int publicVar = 10;
    protected int protectedVar = 20;
    int defaultVar = 30; // package-private (no keyword)
    private int privateVar = 40;

    // Method to access all fields inside the same class
    public void showAll() {
        System.out.println("Inside AccessExample class:");
        System.out.println("Public: " + publicVar);
        System.out.println("Protected: " + protectedVar);
        System.out.println("Default: " + defaultVar);
        System.out.println("Private: " + privateVar);
    }
}

