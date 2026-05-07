package dao;

import java.sql.*;
import com.shop.DBConnection;

public class CartDAO {

    // ADD TO CART
    public void addToCart(int userId, int productId, int qty) {
        try {
            Connection con = DBConnection.getConnection();
            String sql = "INSERT INTO cart(user_id,product_id,quantity) VALUES(?,?,?)";
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, userId);
            ps.setInt(2, productId);
            ps.setInt(3, qty);

            ps.executeUpdate();
            System.out.println("Added to cart!");
        } catch(Exception e) { e.printStackTrace(); }
    }

    // VIEW CART
    public void viewCart(int userId) {
        try {
            Connection con = DBConnection.getConnection();
            String sql =
            "SELECT c.cart_id,p.name,p.price,c.quantity " +
            "FROM cart c JOIN products p ON c.product_id=p.product_id " +
            "WHERE c.user_id=?";

            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, userId);
            ResultSet rs = ps.executeQuery();

            double total=0;
            System.out.println("\n---- YOUR CART ----");

            while(rs.next()){
                double price = rs.getDouble("price") * rs.getInt("quantity");
                total += price;

                System.out.println(
                    rs.getInt("cart_id")+" | "+
                    rs.getString("name")+" | Qty:"+rs.getInt("quantity")+" | ₹"+price
                );
            }
            System.out.println("Total = ₹"+total);

        } catch(Exception e) { e.printStackTrace(); }
    }
}