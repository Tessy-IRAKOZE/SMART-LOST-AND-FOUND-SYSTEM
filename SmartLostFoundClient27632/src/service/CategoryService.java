package service;

import java.rmi.Remote;
import java.rmi.RemoteException;
import java.util.List;
import model.Category;

/**
 *
 * @author Tessy
 */

public interface CategoryService extends Remote {

    String saveCategory(Category category) throws RemoteException;

    String updateCategory(Category category) throws RemoteException;

    String deleteCategory(Integer categoryId) throws RemoteException;

    Category getCategoryById(Integer categoryId) throws RemoteException;

    List<Category> getAllCategories() throws RemoteException;
}