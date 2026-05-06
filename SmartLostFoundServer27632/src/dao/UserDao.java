package dao;

import java.util.List;
import model.User;

/**
 *
 * @author Tessy
 */

public interface UserDao {

    void saveUser(User user);

    void updateUser(User user);

    void deleteUser(User user);

    User findUserById(Integer userId);

    User findUserByUsername(String username);

    List<User> findAllUsers();
}