package serviceimpl;

import dao.UserDao;
import daoimpl.UserDaoImpl;
import java.rmi.RemoteException;
import java.rmi.server.UnicastRemoteObject;
import java.util.List;
import model.User;
import service.UserService;

/**
 *
 * @author Tessy
 */

public class UserServiceImpl extends UnicastRemoteObject implements UserService {

    private UserDao userDao = new UserDaoImpl();

    public UserServiceImpl() throws RemoteException {
        super();
    }

    @Override
    public String registerUser(User user) throws RemoteException {

        if (user.getFullName() == null || user.getFullName().trim().isEmpty()) {
            return "Full name is required";
        }

        if (user.getEmail() == null || !user.getEmail().contains("@")) {
            return "Valid email is required";
        }

        if (user.getUsername() == null || user.getUsername().trim().isEmpty()) {
            return "Username is required";
        }

        if (user.getPassword() == null || user.getPassword().length() < 4) {
            return "Password must be at least 4 characters";
        }

        User existingUser = userDao.findUserByUsername(user.getUsername());

        if (existingUser != null) {
            return "Username already exists";
        }

        user.setStatus("ACTIVE");
        userDao.saveUser(user);

        return "User registered successfully";
    }

    @Override
    public User loginUser(String username, String password) throws RemoteException {

    User user = userDao.findUserByUsername(username);

    if (user != null && user.getPassword().equals(password)) {

        User safeUser = new User();
        safeUser.setUserId(user.getUserId());
        safeUser.setFullName(user.getFullName());
        safeUser.setEmail(user.getEmail());
        safeUser.setUsername(user.getUsername());
        safeUser.setPassword(user.getPassword());
        safeUser.setPhone(user.getPhone());
        safeUser.setStatus(user.getStatus());

        return safeUser;
    }

    return null;
}

    @Override
    public String updateUser(User user) throws RemoteException {

        if (user.getUserId() == null) {
            return "User ID is required for update";
        }

        userDao.updateUser(user);
        return "User updated successfully";
    }

    @Override
    public String deleteUser(Integer userId) throws RemoteException {

        User user = userDao.findUserById(userId);

        if (user == null) {
            return "User not found";
        }

        userDao.deleteUser(user);
        return "User deleted successfully";
    }

    @Override
    public User getUserById(Integer userId) throws RemoteException {
        return userDao.findUserById(userId);
    }

    @Override
    public List<User> getAllUsers() throws RemoteException {
        return userDao.findAllUsers();
    }
}