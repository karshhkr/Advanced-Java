

package com.utkarsh.advancedjava.constructor;
public class Constructor1 {

    public static void main(String[] args) {

        System.out.println("MAIN METHOD CALLED!");
        // Creating an object using parameterized constructor
        Student s1 = new Student("raj", 19, "utu", 64);

        System.out.println(s1.name);
        System.out.println(s1.age);
        System.out.println(s1.college);
        System.out.println(s1.rollNo);
    }
}

class Student {

    String name;
    int age;
    String college;
    int rollNo;

    // No-argument constructor
    /*
    Student() {
        name = "Karsh";
        age = 23;
        college = "utu";
        rollNo = 64;
    }
    */

    // Parameterized constructor
    Student(String n, int a, String c, int r) {

        System.out.println("Constructor executed!");

        this.name = n;
        this.age = a;
        this.college = c;
        this.rollNo = r;
    }
}
