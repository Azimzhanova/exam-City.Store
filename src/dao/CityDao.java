package dao;

import enums.StoreType;
import models.City;
import models.Product;
import models.Store;

import java.util.List;

public interface CityDao <T>{
    List<Store> getAllStoresByBrand(String brand);
    List<Store> similarStoreTypes(StoreType type, City city);
    List<Product> quantityTovar(int x, String ascDesc);

}
