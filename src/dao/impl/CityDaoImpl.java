package dao.impl;

import dao.CityDao;
import db.Database;
import enums.StoreType;
import models.City;
import models.Product;
import models.Store;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.stream.Collectors;

public class CityDaoImpl implements CityDao<City> {
    private final List<City> cities = new ArrayList<>();

    @Override
    public List<Store> getAllStoresByBrand(String brand) {
        if (brand == null || brand.isEmpty()) return new ArrayList<>();

        return cities.stream()
                .filter(city -> city.getStores() != null)
                .flatMap(city -> city.getStores().stream())
                .filter(store -> store.getProducts() != null &&
                        store.getProducts().stream()
                                .anyMatch(product -> product.getBrand().equalsIgnoreCase(brand)))
                .collect(Collectors.toList());
    }

    @Override
    public List<Store> similarStoreTypes(StoreType type, City city) {
        if (city == null || city.getStores() == null || type == null) return new ArrayList<>();

        return city.getStores().stream()
                .filter(store -> store.getStoreType().equals(type))
                .collect(Collectors.toList());
    }

    @Override
    public List<Product> quantityTovar(int x, String ascDesc) {
        if (ascDesc == null) ascDesc = "asc";

        Comparator<Product> comparator = Comparator.comparingInt(Product::getQuantity);
        if (ascDesc.equalsIgnoreCase("desc")) {
            comparator = comparator.reversed();
        }

        return cities.stream()
                .filter(city -> city.getStores() != null)
                .flatMap(city -> city.getStores().stream())
                .filter(store -> store.getProducts() != null)
                .flatMap(store -> store.getProducts().stream())
                .filter(product -> product.getQuantity() >= x)
                .sorted(comparator)
                .collect(Collectors.toList());
    }
}
