package service;

import enums.StoreType;
import models.City;
import models.Product;
import models.Store;

import java.util.List;

public interface CityService <T> {
    //Шаардагы конкретный бренддин товарлары сатылган магазиндерди чыгаруу
     List<Store> getAllStoresByBrand(String brand);

    //Бир шаардын ичиндеги тиби бир магазиндерди чыгаруу
     List<Store> similarStoreTypes(StoreType type, City city);

    //Конкретный магазиндин ичинен товарлардын саны x ке берилген сандан жогору же андан кичине болгон товарларды осуу же кемуу тартибинде чыгаруу
     List<Product> quantityTovar(int x, String ascDesc);
}
