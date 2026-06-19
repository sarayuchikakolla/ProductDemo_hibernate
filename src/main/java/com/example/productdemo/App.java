package com.example.productdemo;

import java.util.List;
import java.util.Scanner;

import org.hibernate.Session;
import org.hibernate.Transaction;

public class App {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Session session = Utility.getFactory().openSession();

        while (true) {

            System.out.println("\n===== PRODUCT MENU =====");
            System.out.println("1. Insert Product");
            System.out.println("2. View Product");
            System.out.println("3. Update Product");
            System.out.println("4. Delete Product");
            System.out.println("5. View All Products");
            System.out.println("6. Exit");
            System.out.print("Enter Choice: ");

            int choice = sc.nextInt();

            switch (choice) {

            case 1:
                Transaction tx1 = session.beginTransaction();

                System.out.print("Enter Product ID: ");
                int pid = sc.nextInt();

                System.out.print("Enter Product Name: ");
                String pname = sc.next();

                System.out.print("Enter Price: ");
                double price = sc.nextDouble();

                Product p = new Product(pid, pname, price);

                session.save(p);
                tx1.commit();

                System.out.println("Product Inserted Successfully");
                break;

            case 2:
                System.out.print("Enter Product ID: ");
                pid = sc.nextInt();

                Product p1 = session.get(Product.class, pid);

                if (p1 != null) {
                    System.out.println("ID : " + p1.getPid());
                    System.out.println("Name : " + p1.getPname());
                    System.out.println("Price : " + p1.getPrice());
                } else {
                    System.out.println("Product Not Found");
                }
                break;

            case 3:
                Transaction tx2 = session.beginTransaction();

                System.out.print("Enter Product ID: ");
                pid = sc.nextInt();

                Product p2 = session.get(Product.class, pid);

                if (p2 != null) {
                    System.out.print("Enter New Price: ");
                    double newPrice = sc.nextDouble();

                    p2.setPrice(newPrice);

                    tx2.commit();
                    System.out.println("Product Updated");
                } else {
                    System.out.println("Product Not Found");
                    tx2.rollback();
                }
                break;

            case 4:
                Transaction tx3 = session.beginTransaction();

                System.out.print("Enter Product ID: ");
                pid = sc.nextInt();

                Product p3 = session.get(Product.class, pid);

                if (p3 != null) {
                    session.delete(p3);
                    tx3.commit();
                    System.out.println("Product Deleted");
                } else {
                    System.out.println("Product Not Found");
                    tx3.rollback();
                }
                break;

            case 5:
                List<Product> list =
                        session.createQuery("from Product", Product.class).list();

                for (Product pr : list) {
                    System.out.println(
                            pr.getPid() + "  " +
                            pr.getPname() + "  " +
                            pr.getPrice());
                }
                break;

            case 6:
            	System.out.println("Thank You");
            	session.close();
                sc.close();
                System.exit(0);

            default:
                System.out.println("Invalid Choice");
            }
        }
    }
}