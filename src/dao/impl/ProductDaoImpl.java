package dao.impl;

import dao.StoreDao;
import db.Database;
import models.City;
import models.Product;
import models.Store;

import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.stream.Collectors;

public class ProductDaoImpl implements StoreDao<Product> {
    private final List<Product> products = new ArrayList<>();

    @Override
    public List<Product> add(Product product) {
        try {
            if (product != null) products.add(product);
        } catch (Exception e) {
            System.out.println("Error adding product: " + e.getMessage());
        }
        return new ArrayList<>(products);
    }

    @Override
    public Product findById(Long id) {
        try {
            if (id == null) return null;
            return products.stream()
                    .filter(p -> p.getId().equals(id))
                    .findFirst()
                    .orElse(null);
        } catch (Exception e) {
            System.out.println("Error finding product by ID: " + e.getMessage());
            return null;
        }
    }

    @Override
    public String removeByBrand(String brand) {
        try {
            if (brand == null || brand.isEmpty()) return "Invalid brand!";
            boolean removed = products.removeIf(p -> p.getBrand().equalsIgnoreCase(brand));
            return removed ? "Products with brand " + brand + " removed"
                    : "No products found for brand " + brand;
        } catch (Exception e) {
            return "Error removing products by brand: " + e.getMessage();
        }
    }

    @Override
    public List<Product> filterByBrand(List<Product> t, String brand) {
        try {
            if (t == null || brand == null) return new ArrayList<>();
            return t.stream()
                    .filter(p -> p.getBrand().equalsIgnoreCase(brand))
                    .collect(Collectors.toList());
        } catch (Exception e) {
            System.out.println("Error filtering products by brand: " + e.getMessage());
            return new ArrayList<>();
        }
    }

    @Override
    public List<Product> getAllTovar() {
        try {
            return new ArrayList<>(products);
        } catch (Exception e) {
            System.out.println("Error getting all products: " + e.getMessage());
            return new ArrayList<>();
        }
    }
}