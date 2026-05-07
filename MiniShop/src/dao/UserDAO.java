package dao;

import java.sql.*;
import model.User;
import com.shop.DBConnection;

public class UserDAO {

    // REGISTER USER
    public boolean register(User user) {
        try {
            Connection con = DBConnection.getConnection();
            String sql = "INSERT INTO users(name,email,password,role) VALUES(?,?,?,?)";
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, user.getName());
            ps.setString(2, user.getEmail());
            ps.setString(3, user.getPassword());
            ps.setString(4, user.getRole());

            ps.executeUpdate();
            return true;
        } 
        catch(Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    // LOGIN USER
    public String login(String email, String password) {
        try {
            Connection con = DBConnection.getConnection();
            String sql = "SELECT role FROM users WHERE email=? AND password=?";
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, email);
            ps.setString(2, password);

            ResultSet rs = ps.executeQuery();

            if(rs.next())
                return rs.getString("role");

        } 
        catch(Exception e) {
            e.printStackTrace();
        }
        return null;
    }

    // ⭐ GET USER ID (must be inside class)
    public int getUserId(String email){
        try{
            Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(
                "SELECT user_id FROM users WHERE email=?");
            ps.setString(1,email);

            ResultSet rs = ps.executeQuery();
            if(rs.next())
                return rs.getInt("user_id");

        }catch(Exception e){
            e.printStackTrace();
        }
        return -1;
    }
}