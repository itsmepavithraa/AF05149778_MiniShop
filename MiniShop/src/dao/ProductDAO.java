package dao;

import java.sql.*;
import com.shop.DBConnection;
import model.Product;

public class ProductDAO {

    // VIEW PRODUCTS
    public void viewProducts() {
        try {
            Connection con = DBConnection.getConnection();
            String sql = "SELECT * FROM products";
            PreparedStatement ps = con.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            System.out.println("\n---- PRODUCT LIST ----");
            while(rs.next()) {
                System.out.println(
                    rs.getInt("product_id")+" | "+
                    rs.getString("name")+" | "+
                    rs.getString("category")+" | ₹"+
                    rs.getDouble("price")+" | Stock:"+ 
                    rs.getInt("stock")
                );
            }

        } catch(Exception e) { e.printStackTrace(); }
    }

    // ADD PRODUCT (ADMIN)
    public void addProduct(Product p) {
        try {
            Connection con = DBConnection.getConnection();
            String sql = "INSERT INTO products(name,category,price,stock) VALUES(?,?,?,?)";
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, p.getName());
            ps.setString(2, p.getCategory());
            ps.setDouble(3, p.getPrice());
            ps.setInt(4, p.getStock());

            ps.executeUpdate();
            System.out.println("Product Added!");
        } catch(Exception e) { e.printStackTrace(); }
    }

    // DELETE PRODUCT
    public void deleteProduct(int id) {
        try {
            Connection con = DBConnection.getConnection();
            String sql = "DELETE FROM products WHERE product_id=?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, id);
            ps.executeUpdate();
            System.out.println("Product Deleted!");
        } catch(Exception e) { e.printStackTrace(); }
    }
}