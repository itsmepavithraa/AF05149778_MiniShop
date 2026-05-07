package com.shop;

import java.util.Scanner;
import dao.UserDAO;
import dao.ProductDAO;
import dao.CartDAO;
import dao.OrderDAO;
import model.User;
import model.Product;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        UserDAO userDAO = new UserDAO();

        while(true) {
            System.out.println("\n===== MINI SHOP =====");
            System.out.println("1 Register");
            System.out.println("2 Login");
            System.out.println("3 Exit");

            int choice = sc.nextInt();
            sc.nextLine();

            // ================= REGISTER =================
            if(choice == 1) {
                System.out.print("Name: ");
                String name = sc.nextLine();

                System.out.print("Email: ");
                String email = sc.nextLine();

                System.out.print("Password: ");
                String pass = sc.nextLine();

                User user = new User(name,email,pass,"customer");

                if(userDAO.register(user))
                    System.out.println("Registration Successful!");
                else
                    System.out.println("Registration Failed!");
            }

            // ================= LOGIN =================
            else if(choice == 2) {

                System.out.print("Email: ");
                String email = sc.nextLine();

                System.out.print("Password: ");
                String pass = sc.nextLine();

                String role = userDAO.login(email, pass);

                if(role == null){
                    System.out.println("Invalid Login!");
                }

                // ⭐ ADMIN LOGIN
                else if(role.equals("admin")){
                    adminMenu(sc);
                }

                // ⭐ CUSTOMER LOGIN
                else{
                    int userId = userDAO.getUserId(email);
                    customerMenu(sc, userId);
                }
            }

            else {
                System.out.println("Goodbye!");
                break;
            }
        }
    }

    // ================= ADMIN MENU (UPDATED) =================
    static void adminMenu(Scanner sc){

        ProductDAO productDAO = new ProductDAO();
        OrderDAO orderDAO = new OrderDAO();

        while(true){
            System.out.println("\n--- ADMIN MENU ---");
            System.out.println("1 View Products");
            System.out.println("2 Add Product");
            System.out.println("3 Delete Product");
            System.out.println("4 View All Orders");
            System.out.println("5 Logout");

            int ch=sc.nextInt();
            sc.nextLine();

            if(ch==1){
                productDAO.viewProducts();
            }

            else if(ch==2){
                System.out.print("Name: ");
                String n=sc.nextLine();

                System.out.print("Category: ");
                String c=sc.nextLine();

                System.out.print("Price: ");
                double p=sc.nextDouble();

                System.out.print("Stock: ");
                int s=sc.nextInt();
                sc.nextLine();

                productDAO.addProduct(new Product(n,c,p,s));
            }

            else if(ch==3){
                System.out.print("Enter Product ID: ");
                int id=sc.nextInt();
                sc.nextLine();
                productDAO.deleteProduct(id);
            }

            // ⭐ NEW FEATURE
            else if(ch==4){
                orderDAO.viewAllOrders();
            }

            else{
                break;
            }
        }
    }

    // ================= CUSTOMER MENU (FINAL FINAL) =================
    static void customerMenu(Scanner sc, int userId){

        ProductDAO productDAO = new ProductDAO();
        CartDAO cartDAO = new CartDAO();
        OrderDAO orderDAO = new OrderDAO();

        while(true){
            System.out.println("\n--- CUSTOMER MENU ---");
            System.out.println("1 View Products");
            System.out.println("2 Add to Cart");
            System.out.println("3 View Cart");
            System.out.println("4 Checkout");
            System.out.println("5 My Orders");
            System.out.println("6 Logout");

            int ch=sc.nextInt();

            if(ch==1){
                productDAO.viewProducts();
            }

            else if(ch==2){
                System.out.print("Enter Product ID: ");
                int pid=sc.nextInt();

                System.out.print("Enter Quantity: ");
                int qty=sc.nextInt();

                cartDAO.addToCart(userId,pid,qty);
            }

            else if(ch==3){
                cartDAO.viewCart(userId);
            }

            else if(ch==4){
                orderDAO.checkout(userId);
            }

            // ⭐ NEW FEATURE
            else if(ch==5){
                orderDAO.viewMyOrders(userId);
            }

            else{
                break;
            }
        }
    }
}