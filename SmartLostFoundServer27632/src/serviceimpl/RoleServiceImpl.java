package serviceimpl;

import dao.RoleDao;
import daoimpl.RoleDaoImpl;
import java.rmi.RemoteException;
import java.rmi.server.UnicastRemoteObject;
import java.util.List;
import model.Role;
import service.RoleService;

/**
 *
 * @author Tessy
 */

public class RoleServiceImpl extends UnicastRemoteObject implements RoleService {

    private RoleDao roleDao = new RoleDaoImpl();

    public RoleServiceImpl() throws RemoteException {
        super();
    }

    @Override
    public String saveRole(Role role) throws RemoteException {
        if (role.getRoleName() == null || role.getRoleName().trim().isEmpty()) {
            return "Role name is required";
        }

        roleDao.saveRole(role);
        return "Role saved successfully";
    }

    @Override
    public String updateRole(Role role) throws RemoteException {
        if (role.getRoleId() == null) {
            return "Role ID is required for update";
        }

        roleDao.updateRole(role);
        return "Role updated successfully";
    }

    @Override
    public String deleteRole(Integer roleId) throws RemoteException {
        Role role = roleDao.findRoleById(roleId);

        if (role == null) {
            return "Role not found";
        }

        roleDao.deleteRole(role);
        return "Role deleted successfully";
    }

    @Override
    public Role getRoleById(Integer roleId) throws RemoteException {
        return roleDao.findRoleById(roleId);
    }

    @Override
    public List<Role> getAllRoles() throws RemoteException {
        return roleDao.findAllRoles();
    }
}