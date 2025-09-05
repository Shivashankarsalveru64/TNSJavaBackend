package com.tnsif.basicprograms.demo;

class SubClassExample extends AccessExample
{
    public void showInSubclass()
    {
        System.out.println("\nInside SubClassExample (subclass):");
        System.out.println("Public: " + publicVar);     // ✅ Accessible
        System.out.println("Protected: " + protectedVar); // ✅ Accessible
        System.out.println("Default: Cannot access (different class)");
        // System.out.println(defaultVar); // ❌ Error if uncommented
        System.out.println("Private: Cannot access (different class)");
        // System.out.println(privateVar); // ❌ Error if uncommented
    }
}
