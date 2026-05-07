package dao;

import java.sql.*;
import com.shop.DBConnection;

public class OrderDAO {

    // ⭐ CHECKOUT (already working)
    public void checkout(int userId){
        try {
            Connection con = DBConnection.getConnection();
            con.setAutoCommit(false);

            // calculate total
            String totalSQL =
            "SELECT SUM(p.price*c.quantity) AS total " +
            "FROM cart c JOIN products p ON c.product_id=p.product_id WHERE user_id=?";
            PreparedStatement ps1 = con.prepareStatement(totalSQL);
            ps1.setInt(1,userId);
            ResultSet rs = ps1.executeQuery();
            rs.next();
            double total = rs.getDouble("total");

            if(total == 0){
                System.out.println("Cart is empty!");
                return;
            }

            // insert order
            String orderSQL = "INSERT INTO orders(user_id,total_amount) VALUES(?,?)";
            PreparedStatement ps2 = con.prepareStatement(orderSQL);
            ps2.setInt(1,userId);
            ps2.setDouble(2,total);
            ps2.executeUpdate();

            // clear cart
            PreparedStatement ps3 = con.prepareStatement("DELETE FROM cart WHERE user_id=?");
            ps3.setInt(1,userId);
            ps3.executeUpdate();

            con.commit();
            System.out.println("Order placed! Amount ₹"+total);

        } catch(Exception e){
            e.printStackTrace();
        }
    }

    // ⭐ CUSTOMER → VIEW MY ORDERS
    public void viewMyOrders(int userId){
        try{
            Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(
                "SELECT * FROM orders WHERE user_id=? ORDER BY order_id DESC"
            );
            ps.setInt(1,userId);
            ResultSet rs = ps.executeQuery();

            System.out.println("\n---- MY ORDERS ----");
            while(rs.next()){
                System.out.println(
                    "OrderID: "+rs.getInt("order_id")+
                    " | Amount: ₹"+rs.getDouble("total_amount")+
                    " | Date: "+rs.getTimestamp("order_date"));
            }

        }catch(Exception e){ e.printStackTrace(); }
    }

    // ⭐ ADMIN → VIEW ALL ORDERS
    public void viewAllOrders(){
        try{
            Connection con = DBConnection.getConnection();
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery(
                "SELECT * FROM orders ORDER BY order_id DESC"
            );

            System.out.println("\n---- ALL CUSTOMER ORDERS ----");
            while(rs.next()){
                System.out.println(
                    "OrderID: "+rs.getInt("order_id")+
                    " | UserID: "+rs.getInt("user_id")+
                    " | Amount: ₹"+rs.getDouble("total_amount")+
                    " | Date: "+rs.getTimestamp("order_date"));
            }

        }catch(Exception e){ e.printStackTrace(); }
    }
}