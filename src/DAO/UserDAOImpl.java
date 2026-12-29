package DAO;

import DBConnection.DatabaseConnection;
import Models.User;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class UserDAOImpl implements UserDAO {

    private final Connection conn;

    public UserDAOImpl() {
        conn = DatabaseConnection.getInstance().getConnection();
    }

    @Override
    public boolean addUser(User user) {
        try {
            // Check if ID exists
            PreparedStatement pstCheck = conn.prepareStatement("SELECT id FROM users WHERE id=?");
            pstCheck.setInt(1, user.getId());
            ResultSet rs = pstCheck.executeQuery();

            if (rs.next()) return false; // already exists

            // Insert User
            PreparedStatement pst = conn.prepareStatement(
                "INSERT INTO users (id, username, password, role) VALUES (?, ?, ?, ?)");

            pst.setInt(1, user.getId());
            pst.setString(2, user.getUsername());
            pst.setString(3, user.getPassword());
            pst.setString(4, user.getRole());

            return pst.executeUpdate() > 0;

        } catch (Exception e) {
            System.out.println("Add User Error: " + e.getMessage());
            return false;
        }
    }

    @Override
    public boolean deleteUser(int userId) {
    try {
      

        // 2. حذف اليوزر نفسه
        PreparedStatement pstUser = conn.prepareStatement("DELETE FROM users WHERE id=?");
        pstUser.setInt(1, userId);
        return pstUser.executeUpdate() > 0;

    } catch(Exception e){
        
        System.out.println("Delete Error: " + e.getMessage());
        return false;
    }
}


    @Override
    public boolean updateUser(User user) {
        try {
            PreparedStatement pst = conn.prepareStatement(
                "UPDATE users SET username=?, password=?, role=? WHERE id=?");

            pst.setString(1, user.getUsername());
            pst.setString(2, user.getPassword());
            pst.setString(3, user.getRole());
            pst.setInt(4, user.getId());

            return pst.executeUpdate() > 0;

        } catch (Exception e) {
            System.out.println("Update User Error: " + e.getMessage());
            return false;
        }
    }

    @Override
    public User getUserById(int id) {
        try {
            PreparedStatement pst = conn.prepareStatement("SELECT * FROM users WHERE id=?");
            pst.setInt(1, id);
            ResultSet rs = pst.executeQuery();

            if (rs.next()) {
                return new User(rs.getInt("id"), rs.getString("username"),
                        rs.getString("password"), rs.getString("role"));
            }

        } catch (Exception e) {
            System.out.println("Get User Error: " + e.getMessage());
        }
        return null;
    }

    @Override
    public List<User> getAllUsers() {
        List<User> list = new ArrayList<>();

        try {
            PreparedStatement pst = conn.prepareStatement("SELECT * FROM users ORDER BY id");
            ResultSet rs = pst.executeQuery();

            while (rs.next()) {
                list.add(new User(
                        rs.getInt("id"),
                        rs.getString("username"),
                        rs.getString("password"),
                        rs.getString("role")));
            }

        } catch (Exception e) {
            System.out.println("Load Users Error: " + e.getMessage());
        }

        return list;
    }

    @Override
    public User login(String username, String password) {
        try {
            PreparedStatement pst = conn.prepareStatement(
                "SELECT * FROM users WHERE username=? AND password=?");

            pst.setString(1, username);
            pst.setString(2, password);

            ResultSet rs = pst.executeQuery();

            if (rs.next()) {
                return new User(
                        rs.getInt("id"),
                        rs.getString("username"),
                        rs.getString("password"),
                        rs.getString("role"));
            }

        } catch (Exception e) {
            System.out.println("Login Error: " + e.getMessage());
        }
        return null;
    }
    
    @Override
    public User getUserByUsername(String username) {
    try {
        PreparedStatement pst = conn.prepareStatement("SELECT * FROM users WHERE username=?");
        pst.setString(1, username);
        ResultSet rs = pst.executeQuery();

        if(rs.next()){
            return new User(
                rs.getInt("id"),
                rs.getString("username"),
                rs.getString("password"),
                rs.getString("role")
            );
        }
    } catch(Exception e){
        System.out.println("Get User by Username Error: " + e.getMessage());
    }
    return null;
}

    @Override
    public boolean updateProfile(String oldUsername, String newUsername, String newPassword) {
    try {
        PreparedStatement pst = conn.prepareStatement(
            "UPDATE users SET username=?, password=? WHERE username=?"
        );
        pst.setString(1, newUsername);
        pst.setString(2, newPassword);
        pst.setString(3, oldUsername);

        return pst.executeUpdate() > 0;

    } catch(Exception e){
        System.out.println("Update Profile Error: " + e.getMessage());
        return false;
    }
}

     @Override
    public int getUserIdByUsername(String username) {
        int userId = -1;
        try {
            Connection con = DatabaseConnection.getInstance().getConnection();
            PreparedStatement pst = con.prepareStatement("SELECT id FROM users WHERE username=?");
            pst.setString(1, username);
            ResultSet rs = pst.executeQuery();
            if(rs.next()) {
                userId = rs.getInt("id");
            }
            rs.close();
            pst.close();
        } catch(Exception e) {
            e.printStackTrace();
        }
        return userId;
    }
    
}
