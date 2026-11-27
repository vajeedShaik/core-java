package com.collections.set;
//
//
//import java.util.TreeSet;
//import java.util.Comparator;
//
//class Student {
//
//    int id;
//    String name;
//    int age;
//
//    Student(int id, String name, int age) {
//        this.id = id;
//        this.name = name;
//        this.age = age;
//    }
//
//    @Override
//    public String toString() {
//        return id + " " + name + " " + age;
//    }
//}
//
//public class Main {
//    public static void main(String[] args) {
//
//        Comparator<Student> byAge = (s1,s2) -> Integer.compare(s2.age, s1.age);
//        Comparator<Student> byname = (s1,s2) -> s1.name.compareTo(s2.name);
//        
//        TreeSet<Student> students = new TreeSet<>(byname);
//
//        students.add(new Student(103, "Rahul", 22));
//        students.add(new Student(101, "Amit", 20));
//        students.add(new Student(102, "John", 21));
//
//        for (Student s : students) {
//            System.out.println(s);
//        }
//    }
//}


import java.util.TreeSet;

class Student implements Comparable<Student> {

    int id;
    String name;
    int age;

    Student(int id, String name, int age) {
        this.id = id;
        this.name = name;
        this.age = age;
    }

    @Override
    public int compareTo(Student other) {
        return Integer.compare(this.id, other.id);
    }

    @Override
    public String toString() {
        return id + " " + name + " " + age;
    }
}

public class Main {
    public static void main(String[] args) {

        TreeSet<Student> students = new TreeSet<>();

        students.add(new Student(103, "Rahul", 22));
        students.add(new Student(101, "Amit", 20));
        students.add(new Student(102, "John", 21));

        for (Student s : students) {
            System.out.println(s);
        }
    }
}

