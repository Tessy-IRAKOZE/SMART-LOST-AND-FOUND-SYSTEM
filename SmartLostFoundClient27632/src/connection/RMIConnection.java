package connection;

import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;
import service.UserService;
import service.RoleService;
import service.CategoryService;
import service.ItemService;
import service.ClaimService;
import service.NotificationService;

/**
 *
 * @author Tessy
 */

public class RMIConnection {

    private static Registry registry;

    static {
        try {
            registry = LocateRegistry.getRegistry("localhost", 4000);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static UserService getUserService() {
        try {
            return (UserService) registry.lookup("UserService");
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public static RoleService getRoleService() {
        try {
            return (RoleService) registry.lookup("RoleService");
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public static CategoryService getCategoryService() {
        try {
            return (CategoryService) registry.lookup("CategoryService");
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public static ItemService getItemService() {
        try {
            return (ItemService) registry.lookup("ItemService");
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public static ClaimService getClaimService() {
        try {
            return (ClaimService) registry.lookup("ClaimService");
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public static NotificationService getNotificationService() {
        try {
            return (NotificationService) registry.lookup("NotificationService");
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}