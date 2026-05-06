package serviceimpl;

import dao.CategoryDao;
import daoimpl.CategoryDaoImpl;
import java.rmi.RemoteException;
import java.rmi.server.UnicastRemoteObject;
import java.util.List;
import model.Category;
import service.CategoryService;

/**
 *
 * @author Tessy
 */

public class CategoryServiceImpl extends UnicastRemoteObject implements CategoryService {

    private CategoryDao categoryDao = new CategoryDaoImpl();

    public CategoryServiceImpl() throws RemoteException {
        super();
    }

    @Override
    public String saveCategory(Category category) throws RemoteException {

        if (category.getCategoryName() == null || category.getCategoryName().trim().isEmpty()) {
            return "Category name is required";
        }

        categoryDao.saveCategory(category);
        return "Category saved successfully";
    }

    @Override
    public String updateCategory(Category category) throws RemoteException {

        if (category.getCategoryId() == null) {
            return "Category ID is required for update";
        }

        categoryDao.updateCategory(category);
        return "Category updated successfully";
    }

    @Override
    public String deleteCategory(Integer categoryId) throws RemoteException {

        Category category = categoryDao.findCategoryById(categoryId);

        if (category == null) {
            return "Category not found";
        }

        categoryDao.deleteCategory(category);
        return "Category deleted successfully";
    }

    @Override
    public Category getCategoryById(Integer categoryId) throws RemoteException {
        return categoryDao.findCategoryById(categoryId);
    }

    @Override
    public List<Category> getAllCategories() throws RemoteException {
        return categoryDao.findAllCategories();
    }
}