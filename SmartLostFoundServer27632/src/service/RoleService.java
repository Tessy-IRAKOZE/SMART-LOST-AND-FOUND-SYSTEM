package service;

import java.rmi.Remote;
import java.rmi.RemoteException;
import java.util.List;
import model.Role;

/**
 *
 * @author Tessy
 */

public interface RoleService extends Remote {

    String saveRole(Role role) throws RemoteException;

    String updateRole(Role role) throws RemoteException;

    String deleteRole(Integer roleId) throws RemoteException;

    Role getRoleById(Integer roleId) throws RemoteException;

    List<Role> getAllRoles() throws RemoteException;
}