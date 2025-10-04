package service.impl;

import dao.StoreDao;
import dao.impl.ProductDaoImpl;
import models.Product;
import service.StoreService;

import java.util.List;

public class ProductServiceImpl implements StoreService<Product> {
    private final StoreDao<Product> productDao = new ProductDaoImpl();

    @Override
    public List<Product> add(Product product) {
        return productDao.add(product);
    }

    @Override
    public Product findById(Long id) {
        return productDao.findById(id);
    }

    @Override
    public String removeByBrand(String brand) {
        return productDao.removeByBrand(brand);
    }

    @Override
    public List<Product> filterByBrand(List<Product> t, String brand) {
        return productDao.filterByBrand(t,brand);
    }

    @Override
    public List<Product> getAllTovar() {
        return productDao.getAllTovar();
    }
}


