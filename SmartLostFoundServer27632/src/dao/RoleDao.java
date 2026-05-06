package dao;

import java.util.List;
import model.Role;

/**
 *
 * @author Tessy
 */

public interface RoleDao {

    void saveRole(Role role);

    void updateRole(Role role);

    void deleteRole(Role role);

    Role findRoleById(Integer roleId);

    Role findRoleByName(String roleName);

    List<Role> findAllRoles();
}