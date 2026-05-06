package server;

import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;
import service.UserService;
import service.RoleService;
import service.CategoryService;
import service.ItemService;
import service.ClaimService;
import service.NotificationService;
import serviceimpl.UserServiceImpl;
import serviceimpl.RoleServiceImpl;
import serviceimpl.CategoryServiceImpl;
import serviceimpl.ItemServiceImpl;
import serviceimpl.ClaimServiceImpl;
import serviceimpl.NotificationServiceImpl;

/**
 *
 * @author Tessy
 */

public class RMIServer {

    public static void main(String[] args) {

        try {
            int port = 4000;

            Registry registry = LocateRegistry.createRegistry(port);

            UserService userService = new UserServiceImpl();
            RoleService roleService = new RoleServiceImpl();
            CategoryService categoryService = new CategoryServiceImpl();
            ItemService itemService = new ItemServiceImpl();
            ClaimService claimService = new ClaimServiceImpl();
            NotificationService notificationService = new NotificationServiceImpl();

            registry.rebind("UserService", userService);
            registry.rebind("RoleService", roleService);
            registry.rebind("CategoryService", categoryService);
            registry.rebind("ItemService", itemService);
            registry.rebind("ClaimService", claimService);
            registry.rebind("NotificationService", notificationService);

            System.out.println("Smart Lost and Found RMI Server is running on port " + port);
            System.out.println("UserService registered");
            System.out.println("RoleService registered");
            System.out.println("CategoryService registered");
            System.out.println("ItemService registered");
            System.out.println("ClaimService registered");
            System.out.println("NotificationService registered");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}