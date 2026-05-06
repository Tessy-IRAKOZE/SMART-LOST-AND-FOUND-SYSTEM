package service;

import java.rmi.Remote;
import java.rmi.RemoteException;
import java.util.List;
import model.Item;

/**
 *
 * @author Tessy
 */

public interface ItemService extends Remote {

    String reportItem(Item item) throws RemoteException;

    String updateItem(Item item) throws RemoteException;

    String deleteItem(Integer itemId) throws RemoteException;

    Item getItemById(Integer itemId) throws RemoteException;

    List<Item> getAllItems() throws RemoteException;

    List<Item> getItemsByType(String itemType) throws RemoteException;

    List<Item> getItemsByStatus(String status) throws RemoteException;
}