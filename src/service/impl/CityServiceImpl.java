package service.impl;

import dao.CityDao;
import dao.impl.CityDaoImpl;
import enums.StoreType;
import models.City;
import models.Product;
import models.Store;
import service.CityService;

import java.util.List;

public class CityServiceImpl implements CityService<City>{
    private final CityDao<City> cityDao = new CityDaoImpl();

    @Override
    public List<Store> getAllStoresByBrand(String brand) {
        return cityDao.getAllStoresByBrand(brand);
    }

    @Override
    public List<Store> similarStoreTypes(StoreType type, City city) {
        return cityDao.similarStoreTypes(type,city);
    }

    @Override
    public List<Product> quantityTovar(int x, String ascDesc) {
        return cityDao.quantityTovar(x,ascDesc);
    }
}
