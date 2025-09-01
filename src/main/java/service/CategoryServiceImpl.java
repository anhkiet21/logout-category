package service;

import java.io.File;
import java.util.List;

import model.Category;

public class CategoryServiceImpl implements CategoryService {
	CategoryDAO categoryDao = new CategoryDAOImpl();

	@Override
	public void insert(Category category) {
		categoryDao.insert(category);
	}

	@Override
	public void delete(int id) {
		categoryDao.delete(id);
	}

	@Override
	public Category get(int id) {
		return categoryDao.get(id);
	}

	@Override
	public void edit(Category newCategory) {
		Category oldCate = categoryDao.get(newCategory.getCateid());
		if(newCategory.getIcon()!=null) {
			oldCate.setIcon(newCategory.getIcon());
		}
		oldCate.setCatename(newCategory.getCatename());
		categoryDao.edit(oldCate);
	}

	@Override
	public Category get(String name) {
		return categoryDao.get(name);
	}

	@Override
	public List<Category> getAll() {
		return categoryDao.getAll();
	}

	@Override
	public List<Category> search(String catename) {
		return categoryDao.search(catename);
	}
}
