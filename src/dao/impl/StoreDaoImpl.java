package dao.impl;

import dao.StoreDao;
import db.Database;
import models.Store;

import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.stream.Collectors;

public class StoreDaoImpl implements StoreDao<Store> {
    private final List<Store> stores = new ArrayList<>();

    @Override
    public List<Store> add(Store store) {
        try {
            if (store != null) stores.add(store);
        } catch (Exception e) {
            System.out.println("Error adding store: " + e.getMessage());
        }
        return new ArrayList<>(stores);
    }

    @Override
    public Store findById(Long id) {
        try {
            if (id == null) return null;
            return stores.stream()
                    .filter(s -> s.getId().equals(id))
                    .findFirst()
                    .orElse(null);
        } catch (Exception e) {
            System.out.println("Error finding store by ID: " + e.getMessage());
            return null;
        }
    }

    @Override
    public String removeByBrand(String brand) {
        try {
            if (brand == null || brand.isEmpty()) return "Invalid brand!";
            stores.forEach(store -> store.setProducts(
                    store.getProducts().stream()
                            .filter(p -> !p.getBrand().equalsIgnoreCase(brand))
                            .collect(Collectors.toList())
            ));
            return "Products with brand " + brand + " removed from all stores";
        } catch (Exception e) {
            return "Error removing products by brand: " + e.getMessage();
        }
    }

    @Override
    public List<Store> filterByBrand(List<Store> t, String brand) {
        try {
            if (t == null || brand == null) return new ArrayList<>();
            return t.stream()
                    .map(store -> {
                        store.setProducts(
                                store.getProducts().stream()
                                        .filter(p -> p.getBrand().equalsIgnoreCase(brand))
                                        .collect(Collectors.toList())
                        );
                        return store;
                    })
                    .collect(Collectors.toList());
        } catch (Exception e) {
            System.out.println("Error filtering stores by brand: " + e.getMessage());
            return new ArrayList<>();
        }
    }

    @Override
    public List<Store> getAllTovar() {
        try {
            return new ArrayList<>(stores);
        } catch (Exception e) {
            System.out.println("Error getting all stores: " + e.getMessage());
            return new ArrayList<>();
        }
    }
}