package service;

import java.rmi.Remote;
import java.rmi.RemoteException;
import java.util.List;
import model.User;

/**
 *
 * @author Tessy
 */

public interface UserService extends Remote {

    String registerUser(User user) throws RemoteException;

    User loginUser(String username, String password) throws RemoteException;

    String updateUser(User user) throws RemoteException;

    String deleteUser(Integer userId) throws RemoteException;

    User getUserById(Integer userId) throws RemoteException;

    List<User> getAllUsers() throws RemoteException;
}