package model;

public class Product {
    private int id;
    private String name;
    private String category;
    private double price;
    private int stock;

    public Product(String name,String category,double price,int stock){
        this.name=name;
        this.category=category;
        this.price=price;
        this.stock=stock;
    }

    public String getName(){ return name; }
    public String getCategory(){ return category; }
    public double getPrice(){ return price; }
    public int getStock(){ return stock; }
}