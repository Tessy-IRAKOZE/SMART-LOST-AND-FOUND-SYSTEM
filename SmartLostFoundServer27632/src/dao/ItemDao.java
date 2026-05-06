package dao;

import java.util.List;
import model.Item;

/**
 *
 * @author Tessy
 */

public interface ItemDao {

    void saveItem(Item item);

    void updateItem(Item item);

    void deleteItem(Item item);

    Item findItemById(Integer itemId);

    List<Item> findAllItems();

    List<Item> findItemsByType(String itemType);   // LOST or FOUND

    List<Item> findItemsByStatus(String status);   // PENDING, CLAIMED, RETURNED
}