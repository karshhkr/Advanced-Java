
package com.utkarsh.advancedjava.objectclass;

import java.util.Objects;

public class Hashcode {

    String name;
    int age;

    public static void main(String[] args) {

        Hashcode s1 = new Hashcode();
        s1.name = "Sam";
        s1.age = 23;

        Hashcode s2 = new Hashcode();
        s2.name = "Sam";
        s2.age = 23;

        System.out.println(s1.toString());
        System.out.println(s2.equals(s1));

        System.out.println(s1.hashCode());
        System.out.println(s2.hashCode());

        System.out.println(s1.hashCode() == s2.hashCode());
    }

    @Override
    public String toString() {
        return "Hashcode [name=" + name + ", age=" + age + "]";
    }

    @Override
    public boolean equals(Object obj) {

        if (this == obj)
            return true;

        if (obj == null || getClass() != obj.getClass())
            return false;

        Hashcode other = (Hashcode) obj;

        return age == other.age &&
                Objects.equals(name, other.name);
    }

    @Override
    public int hashCode() {

//        int result = 17;
//
//        result = result * 31 + age;
//        result = result * 31 + ((name==null)? 0:name.hashCode() );
//
//        return result;

        return Objects.hash(name, age);

    }
}
