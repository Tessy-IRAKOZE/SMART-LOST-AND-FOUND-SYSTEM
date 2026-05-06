package serviceimpl;

import dao.CategoryDao;
import dao.ItemDao;
import daoimpl.CategoryDaoImpl;
import daoimpl.ItemDaoImpl;
import java.rmi.RemoteException;
import java.rmi.server.UnicastRemoteObject;
import java.util.Date;
import java.util.List;
import model.Category;
import model.Item;
import service.ItemService;

/**
 *
 * @author Tessy
 */

public class ItemServiceImpl extends UnicastRemoteObject implements ItemService {

    private ItemDao itemDao = new ItemDaoImpl();
    private CategoryDao categoryDao = new CategoryDaoImpl();

    public ItemServiceImpl() throws RemoteException {
        super();
    }

    @Override
    public String reportItem(Item item) throws RemoteException {

        if (item.getItemName() == null || item.getItemName().trim().isEmpty()) {
            return "Item name is required";
        }

        if (item.getDescription() == null || item.getDescription().trim().length() < 5) {
            return "Description must be at least 5 characters";
        }

        if (item.getLocation() == null || item.getLocation().trim().isEmpty()) {
            return "Location is required";
        }

        if (item.getItemType() == null ||
                !(item.getItemType().equalsIgnoreCase("LOST") || item.getItemType().equalsIgnoreCase("FOUND"))) {
            return "Item type must be LOST or FOUND";
        }

        if (item.getCategory() == null || item.getCategory().getCategoryName().trim().isEmpty()) {
            return "Item category is required";
        }

        if (item.getReportedBy() == null) {
            return "Reporter user is required";
        }

        Category category = categoryDao.findCategoryByName(item.getCategory().getCategoryName());

        if (category == null) {
            category = new Category();
            category.setCategoryName(item.getCategory().getCategoryName());
            category.setDescription("Auto created category");
            categoryDao.saveCategory(category);
        }

        item.setCategory(category);
        item.setDateReported(new Date());
        item.setStatus("PENDING");

        itemDao.saveItem(item);

        return "Item reported successfully";
    }

    @Override
    public String updateItem(Item item) throws RemoteException {
        if (item.getItemId() == null) {
            return "Item ID is required for update";
        }

        itemDao.updateItem(item);
        return "Item updated successfully";
    }

    @Override
    public String deleteItem(Integer itemId) throws RemoteException {
        Item item = itemDao.findItemById(itemId);

        if (item == null) {
            return "Item not found";
        }

        itemDao.deleteItem(item);
        return "Item deleted successfully";
    }

    @Override
    public Item getItemById(Integer itemId) throws RemoteException {
        return itemDao.findItemById(itemId);
    }

    @Override
    public List<Item> getAllItems() throws RemoteException {

    List<Item> originalItems = itemDao.findAllItems();
    List<Item> safeItems = new java.util.ArrayList<>();

    for (Item item : originalItems) {
        Item safeItem = new Item();

        safeItem.setItemId(item.getItemId());
        safeItem.setItemName(item.getItemName());
        safeItem.setDescription(item.getDescription());
        safeItem.setLocation(item.getLocation());
        safeItem.setDateReported(item.getDateReported());
        safeItem.setItemType(item.getItemType());
        safeItem.setStatus(item.getStatus());

        safeItems.add(safeItem);
    }

    return safeItems;
}

    @Override
    public List<Item> getItemsByType(String itemType) throws RemoteException {

    List<Item> originalItems = itemDao.findItemsByType(itemType);
    List<Item> safeItems = new java.util.ArrayList<>();

    for (Item item : originalItems) {
        Item safeItem = new Item();

        safeItem.setItemId(item.getItemId());
        safeItem.setItemName(item.getItemName());
        safeItem.setDescription(item.getDescription());
        safeItem.setLocation(item.getLocation());
        safeItem.setDateReported(item.getDateReported());
        safeItem.setItemType(item.getItemType());
        safeItem.setStatus(item.getStatus());

        safeItems.add(safeItem);
    }

    return safeItems;
    }

    @Override
     public List<Item> getItemsByStatus(String status) throws RemoteException {

    List<Item> originalItems = itemDao.findItemsByStatus(status);
    List<Item> safeItems = new java.util.ArrayList<>();

    for (Item item : originalItems) {
        Item safeItem = new Item();

        safeItem.setItemId(item.getItemId());
        safeItem.setItemName(item.getItemName());
        safeItem.setDescription(item.getDescription());
        safeItem.setLocation(item.getLocation());
        safeItem.setDateReported(item.getDateReported());
        safeItem.setItemType(item.getItemType());
        safeItem.setStatus(item.getStatus());

        safeItems.add(safeItem);
    }

    return safeItems;
   }
}