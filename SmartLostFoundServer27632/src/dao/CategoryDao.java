package dao;

import java.util.List;
import model.Category;

/**
 *
 * @author Tessy
 */

public interface CategoryDao {

    void saveCategory(Category category);

    void updateCategory(Category category);

    void deleteCategory(Category category);

    Category findCategoryById(Integer categoryId);

    Category findCategoryByName(String categoryName);

    List<Category> findAllCategories();
}