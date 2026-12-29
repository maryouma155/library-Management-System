package DAO;

import Models.User;
import java.util.List;

public interface UserDAO {

    boolean addUser(User user);
    boolean updateUser(User user);
    boolean deleteUser(int userId);
    User getUserById(int id);
    List<User> getAllUsers();
    User login(String username, String password);
     User getUserByUsername(String username);
     boolean updateProfile(String oldUsername, String newUsername, String newPassword);
     
     
         int getUserIdByUsername(String username);

}
