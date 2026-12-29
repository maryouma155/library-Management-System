package Controller;

import DAO.UserDAO;
import DAO.UserDAOImpl;
import Factory.UserFactory;
import Models.User;
import java.util.List;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import session.Session;

public class UserController {

    private UserDAO userDAO = new UserDAOImpl();

        public boolean validateUserFields(String userId, String userName, String userPassword) {
         // validation
        if (userId.isEmpty()) {
            JOptionPane.showMessageDialog(null, "Please, Enter User ID");
            return false;
        }
        if (userName.isEmpty()) {
            JOptionPane.showMessageDialog(null, "Please, Enter Username");
            return false;
        }
        if (userPassword.isEmpty()) {
            JOptionPane.showMessageDialog(null, "Please, Enter Password");
            return false;
        }
        return true;
        }


    // ---------------------- 1) ADD USER ----------------------
    public void addUser(JTextField userId, JTextField userName, JTextField userPassword, JComboBox<String> roleCombo) {

        String user_Id = userId.getText().trim();
        String user_Name = userName.getText().trim();
        String user_Password = userPassword.getText().trim();
        String role = roleCombo.getSelectedItem().toString();

     if (!validateUserFields(user_Id, user_Name, user_Password)) return;
     
     
        int id ;
        try {
            id = Integer.parseInt(user_Id);
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(null, "User ID must be a number!");
            return;
        }

        User user = UserFactory.createUser(id, user_Name, user_Password, role);

        if (userDAO.addUser(user)) {
            JOptionPane.showMessageDialog(null, "User added!"); 
            resetFields( userId,  userName,  userPassword);
        } else {
            JOptionPane.showMessageDialog(null, "User already exists!");
        }
    }



    // ---------------------- 2) UPDATE USER ----------------------
    public void updateUser(JTextField userId, JTextField userName, JTextField userPassword, JComboBox<String> roleCombo) {

        
        String user_Id = userId.getText().trim();
        String user_Name = userName.getText().trim();
        String user_Password = userPassword.getText().trim();
        String role = roleCombo.getSelectedItem().toString();
        
        if (!validateUserFields(user_Id, user_Name, user_Password)) return;

        int id;
        try {
            id = Integer.parseInt(user_Id);
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(null, "User ID must be a number!");
            return;
        }

        User user = UserFactory.createUser(id, user_Name, user_Password, role);

        try {
            boolean success = userDAO.updateUser(user);
            if (success) {
                JOptionPane.showMessageDialog(null, "User updated successfully!");
              resetFields( userId,  userName,  userPassword);
            } else {
                JOptionPane.showMessageDialog(null, "Error updating user!");
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Unexpected error: " + e.getMessage());
        }
    }



    // ---------------------- 3) DELETE USER ----------------------
    public void deleteUser(JTable userTable) {

        int selectedRow = userTable.getSelectedRow();

        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(null, "Please select a user to delete!");
            return;
        }

        DefaultTableModel model = (DefaultTableModel) userTable.getModel();
        int userId = (int) model.getValueAt(selectedRow, 0);

        if (userDAO.deleteUser(userId)) {
            JOptionPane.showMessageDialog(null, "User deleted successfully!");
        } else {
            JOptionPane.showMessageDialog(null, "Error: User not found!");
        }
    }



    // ---------------------- 4) LOAD USERS INTO TABLE ----------------------
    public void loadUsers(JTable userTable) {

        List<User> users = userDAO.getAllUsers();
        DefaultTableModel model = (DefaultTableModel) userTable.getModel();

        model.setRowCount(0);

        for (User u : users) {
            model.addRow(new Object[]{u.getId(), u.getUsername(), u.getRole()});
        }
    }



    // ---------------------- 5) LOGIN ----------------------
    public User login(String username, String password) {

        if (username.isEmpty()) {
            JOptionPane.showMessageDialog(null, "Please, enter your username");
            return null;
        }

        if (password.isEmpty()) {
            JOptionPane.showMessageDialog(null, "Please, enter your password");
            return null;
        }

        User user = userDAO.login(username, password);

        if (user == null) {
            JOptionPane.showMessageDialog(null, "Invalid username or password!");
        }

        return user;
    }



    // ---------------------- 6) LOAD USER DATA FOR PROFILE ----------------------
    public void loadCurrentUserData(String username, JTextField usernameField, JTextField passwordField) {
        User currentUser = userDAO.getUserByUsername(username);
        if (currentUser != null) {
            usernameField.setText(currentUser.getUsername());
            passwordField.setText(currentUser.getPassword());
        }
    }



    // ---------------------- 7) UPDATE PROFILE ----------------------
    public boolean updateProfile(User user, String newUsername, String newPassword) {

    if (newUsername.isEmpty() || newPassword.isEmpty()) {
        JOptionPane.showMessageDialog(null, "Please fill in all fields!");
        return false;
    }

    user.setUsername(newUsername);
    user.setPassword(newPassword);

    boolean updated = userDAO.updateUser(user); // هنا بيعمل update في DB

    if (updated) {
        // 🔥 تحديث السيشن بعد التعديل
        User refreshedUser = userDAO.getUserById(user.getId());
        Session.setCurrentUser(refreshedUser);

        JOptionPane.showMessageDialog(null, "Profile updated successfully!");
    } else {
        JOptionPane.showMessageDialog(null, "Update failed!");
    }

    return updated;
}
  
// ----------------- Reset Fields -----------------
    public static void resetFields(JTextField userId, JTextField userName, JTextField userPassword) {
    userId.setText("");
    userName.setText("");
    userPassword.setText("");
}

}
