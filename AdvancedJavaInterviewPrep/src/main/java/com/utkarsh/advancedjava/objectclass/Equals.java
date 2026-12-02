package com.utkarsh.advancedjava.objectclass;

import java.util.Objects;

public class Equals {
    public static void main(String[] args) {
        Student s1 = new Student();
        s1.name = "Sam";
        s1.age = 23;
        System.out.println(s1.toString());

        Student s2 = new Student();
        s2.name = "Sam";
        s2.age = 23;

        System.out.println(s1 == s2);
        System.out.println(s2.equals(s1));
    }

}

class Student {
    String name;
    int age;


    @Override
    public String toString() {
        return "Student [name=" + name + ", age=" + age + "]";
    }

    @Override
    public boolean equals(Object obj) {

        if (obj == null)
            return false;

        //check if both classes are of student class
        if (obj.getClass() != getClass())
            return false;

        Student s = (Student) obj;
        return (this.name == s.name && this.age == s.age);
    }

}
