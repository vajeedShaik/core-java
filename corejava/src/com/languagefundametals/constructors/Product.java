package com.languagefundametals.constructors;

public class Product {

    int pid;
    String pname;
    int price;

    Product(int p, String pn, int pr) {
      pid = p;
     pname = pn;
     price = pr;
    }

    void display() {
        System.out.println("Product ID   : " + pid);
        System.out.println("Product Name : " + pname);
        System.out.println("Price        : " + price);
    }

    public static void main(String[] args) {

        Product p = new Product(101, "Scraper", 2000);
        Product p1 = new Product(102,"sweater",3000);
        Product p2 = new Product(103,"ring",15000);
        

        p.display();
        p1.display();
        p2.display();
    }
}