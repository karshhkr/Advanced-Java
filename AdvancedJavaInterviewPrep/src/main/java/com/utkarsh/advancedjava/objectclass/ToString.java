package com.utkarsh.advancedjava.objectclass;

public class ToString {
    public static void main(String[] args) {
        Student s1 = new  Student();
        s1.name = "Sam";
        s1.age=23;
        System.out.println(s1.toString());


        Student s2 = new  Student();
        s2.name = "Sam";
        s2.age=23;
        System.out.println(s2.equals(s1));
        System.out.println(s1.hashCode()==s2.hashCode());
    }

}
class Student1 {
    String name ;
    int age;


    @Override
    public String toString() {
        return "Student [name=" + name + ", age=" + age + "]";
    }

}
