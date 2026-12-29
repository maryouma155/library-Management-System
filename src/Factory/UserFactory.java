package Factory;

import Models.User;

public class UserFactory {

    public static User createUser(int id, String username, String password, String role) {
        return new User(id, username, password, role);
    }
}