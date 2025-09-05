package com.tnsif.basicprograms.demo;

public class AccessDemo {

	public static void main(String[] args) {
		  // Access within the same class
        AccessExample obj = new AccessExample();
        obj.showAll();

        // Access through subclass
        SubClassExample subObj = new SubClassExample();
        subObj.showInSubclass();

        // Access from non-subclass
        System.out.println("\nInside AccessDemo (non-subclass):");
        System.out.println("Public: " + obj.publicVar);      // ✅ Accessible
        System.out.println("Protected: " + obj.protectedVar); // ✅ Accessible (same package)
        System.out.println("Default: " + obj.defaultVar);     // ✅ Accessible (same package)
        System.out.println("Private: Cannot access (different class)");
        // System.out.println(obj.privateVar); // ❌ Error if uncommented

	}

}
