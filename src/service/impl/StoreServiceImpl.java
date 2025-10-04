package service.impl;

import dao.StoreDao;
import dao.impl.StoreDaoImpl;
import db.Database;
import models.Store;
import service.StoreService;

import java.util.List;

public class StoreServiceImpl implements StoreService<Store> {
    private final StoreDao<Store> storeDao = new StoreDaoImpl();
    @Override
    public List<Store> add(Store store) {
        return storeDao.add(store);
    }

    @Override
    public Store findById(Long id) {
        return storeDao.findById(id);
    }

    @Override
    public String removeByBrand(String brand) {
        return storeDao.removeByBrand(brand);
    }

    @Override
    public List<Store> filterByBrand(List<Store> t, String brand) {
        return storeDao.filterByBrand(t,brand);
    }

    @Override
    public List<Store> getAllTovar() {
        return storeDao.getAllTovar();
    }
}

