import db.GenId;
import enums.StoreType;
import models.City;
import models.Product;
import models.Store;
import service.impl.CityServiceImpl;
import service.impl.ProductServiceImpl;
import service.impl.StoreServiceImpl;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        /// 1. Онлайн магазин программасын тузунуз
        /// 2. 4 жаны пакет тузунуз - model, service, dao, enums
        /// 3. model пакетине класстарды тузунуз.
        /// 4. Класстар: Магазин(Store), Товар(Product), Город(City)
        /// 5. Store классынын свойствалары: id, name, storeType(enum), location(локация), List<Product>products
        /// 6. Product классынын свойствалары: id, name, brand(бренд), quantity(количество), price
        /// 7. City классынын свойствалары: id, name, List<Store>stores
        /// 8. service пакетине ар бир класска тиешелуу интерфейс тузуп, томонку методдорду жазыныз:

        ///     1. StoreService:
        /// - List<T> add(T t )
        /// - T findById(Long id)
        /// - String removeByBrand(String brand)
        /// - List<T> filterByBrand(List<T> t) asc desc
        /// - List<T> getAllTovar()

        ///     2. - CityService:
        /// //Шаардагы конкретный бренддин товарлары сатылган магазиндерди чыгаруу
        /// - List<Store> getAllStoresByBrand(String brand)
        /// //Бир шаардын ичиндеги тиби бир магазиндерди чыгаруу
        /// - List<T> similarStoreTypes(Enum type, City city)
        /// //Конкретный магазиндин ичинен товарлардын саны x ке берилген сандан жогору же андан кичине болгон товарларды осуу же кемуу тартибинде чыгаруу
        /// - List<T> quantityTovar(int x, String asc desc)

        /// 1. Реализацияларын impl класстарда кылабыз
        /// 2. Методдорду озгортууго болбойт, условияда кандай берилсе ошол бойдон иштегиле!

        Scanner scInt = new Scanner(System.in);
        Scanner scStr = new Scanner(System.in);

        boolean isRunning = true;

        CityServiceImpl cityService = new CityServiceImpl();
        StoreServiceImpl storeService = new StoreServiceImpl();
        ProductServiceImpl productService = new ProductServiceImpl();

        List<City> cities = new ArrayList<>();
        cities.add(new City(GenId.genCityId(), "Bishkek", new ArrayList<>()));
        cities.add(new City(GenId.genCityId(), "Osh", new ArrayList<>()));

        while (isRunning) {
            System.out.println("""
                    ======== MAIN MENU =========
                    1 -> Product Menu
                    2 -> Store Menu
                    3 -> City Menu
                    0 -> Exit
                    ============================
                    """);

            System.out.print("Choice: ");
            int mainChoice = scInt.nextInt();

            switch (mainChoice) {
                case 1 -> {                              /// PRODUCT MENU
                    boolean productLoop = true;
                    while (productLoop) {
                        System.out.println("""
                                --------- Product Menu ---------
                                1 -> Add product
                                2 -> Find product by id
                                3 -> Show all products
                                4 -> Remove products by brand
                                0 -> Back
                                -------------------------------
                                """);

                        System.out.print("Choose: ");
                        int pChoice = scInt.nextInt();
                        scInt.nextLine();

                        switch (pChoice) {
                            case 1 -> {
                                System.out.print("Enter product name: ");
                                String name = scStr.nextLine();

                                System.out.print("Enter brand: ");
                                String brand = scStr.nextLine();

                                System.out.print("Enter quantity: ");
                                int qty = scInt.nextInt();

                                System.out.print("Enter price: ");
                                int price = scInt.nextInt();
                                scInt.nextLine();

                                Product product = new Product(GenId.genProductId(), name, brand, qty, price);
                                productService.add(product);
                                System.out.println("Product added: " + product);
                            }
                            case 2 -> {
                                System.out.print("Enter product id: ");
                                Long id = scInt.nextLong();
                                scInt.nextLine();

                                Product product = productService.findById(id);
                                if (product != null) System.out.println("Found product: " + product);
                                else System.out.println("Product not found.");
                            }
                            case 3 -> {
                                List<Product> products = productService.getAllTovar();
                                if (products.isEmpty()) System.out.println("No products available.");
                                else products.forEach(System.out::println);
                            }
                            case 4 -> {
                                System.out.print("Enter brand to remove: ");
                                String brand = scStr.nextLine();
                                String msg = productService.removeByBrand(brand);
                                System.out.println(msg);
                            }
                            case 0 -> {
                                productLoop = false;
                                System.out.println("Returning to main menu...");
                            }
                            default -> System.out.println("Invalid option. Try again!");
                        }
                    }
                }



                case 2 -> {                                /// STORE MENU
                    boolean storeLoop = true;
                    while (storeLoop) {
                        System.out.println("""
                                --------- Store Menu ---------
                                1 -> Add store
                                2 -> Find store by id
                                3 -> Show all stores
                                4 -> Filter stores by brand
                                5 -> Remove store by id
                                0 -> Back
                                -----------------------------
                                """);

                        System.out.print("Choose: ");
                        int choice = scInt.nextInt();
                        scInt.nextLine();

                        switch (choice) {
                            case 1 -> {
                                try {
                                    System.out.print("Enter store name: ");
                                    String name = scStr.nextLine();
                                    System.out.print("Enter store type (BOOK/ELECTRONICS/CLOTHING/COSMETICS): ");
                                    StoreType type = StoreType.valueOf(scStr.nextLine().toUpperCase());
                                    System.out.print("Enter location: ");
                                    String location = scStr.nextLine();

                                    Store store = new Store(GenId.genStoreId(), name, type, location, List.of());
                                    storeService.add(store);
                                    System.out.println("Store added: " + store);
                                } catch (IllegalArgumentException e) {
                                    System.out.println("Invalid store type!");
                                } catch (Exception e) {
                                    System.out.println("Error adding store: " + e.getMessage());
                                }
                            }
                            case 2 -> {
                                try {
                                    System.out.print("Enter store id: ");
                                    Long id = scInt.nextLong();
                                    scInt.nextLine();
                                    Store store = storeService.findById(id);
                                    System.out.println(store != null ? store : "Store not found.");
                                } catch (Exception e) {
                                    System.out.println("Error finding store: " + e.getMessage());
                                }
                            }
                            case 3 -> {
                                try {
                                    List<Store> stores = storeService.getAllTovar();
                                    if (stores.isEmpty()) System.out.println("No stores available.");
                                    else stores.forEach(System.out::println);
                                } catch (Exception e) {
                                    System.out.println("Erroe listing stores: " + e.getMessage());
                                }
                            }
                            case 4 -> {
                                try {
                                    System.out.print("Enter brand: ");
                                    String brand = scStr.nextLine();
                                    List<Store> filtered = storeService.filterByBrand(storeService.getAllTovar(), brand);
                                    if (filtered.isEmpty()) System.out.println("No stores with this brand.");
                                    else filtered.forEach(System.out::println);
                                } catch (Exception e) {
                                    System.out.println("Error filtering stores: " + e.getMessage());
                                }
                            }
                            case 5 -> {
                                try {
                                    System.out.print("Enter store id to remove: ");
                                    Long id = scInt.nextLong();
                                    scInt.nextLine();
                                    Store store = storeService.findById(id);
                                    boolean removed = store != null && storeService.removeByBrand(store.getName()) != null;
                                    System.out.println(removed ? "Store removed." : "Store not found.");
                                } catch (Exception e) {
                                    System.out.println("Error removing store: " + e.getMessage());
                                }
                            }
                            case 0 -> storeLoop = false;
                            default -> System.out.println("Invalid option!");
                        }
                    }
                }



                case 3 -> {                                 //// CITY menu
                    boolean cityLoop = true;
                    while (cityLoop) {
                        System.out.println("""
                                --------- City Menu ---------
                                1 -> Get all stores by brand
                                2 -> Similar store types
                                3 -> Quantity of products
                                0 -> Back
                                -----------------------------
                                """);
                        System.out.print("Choose: ");
                        int cChoice = scInt.nextInt();
                        scInt.nextLine();

                        switch (cChoice) {
                            case 1 -> {
                                try {
                                    System.out.print("Enter brand name: ");
                                    String brandName = scStr.nextLine();
                                    List<Store> storesByBrand = cityService.getAllStoresByBrand(brandName);
                                    if (storesByBrand.isEmpty()) System.out.println(" No stores found!");
                                    else storesByBrand.forEach(System.out::println);
                                } catch (Exception e) {
                                    System.out.println("Error getting stores by brand: " + e.getMessage());
                                }
                            }
                            case 2 -> {
                                try {
                                    System.out.print("Enter store type (BOOK/ELECTRONICS/COSMETICS): ");
                                    StoreType type = StoreType.valueOf(scStr.nextLine().toUpperCase());
                                    System.out.print("Enter city name: ");
                                    String cityName = scStr.nextLine();

                                    City city = cities.stream()
                                            .filter(c -> c.getName().equalsIgnoreCase(cityName))
                                            .findFirst().orElse(null);

                                    if (city == null) System.out.println("City not found!");
                                    else {
                                        List<Store> stores = cityService.similarStoreTypes(type, city);
                                        if (stores.isEmpty()) System.out.println("No stores of this type!");
                                        else stores.forEach(System.out::println);
                                    }
                                } catch (IllegalArgumentException e) {
                                    System.out.println("Invalid store type!");
                                } catch (Exception e) {
                                    System.out.println("Error getting similar stores: " + e.getMessage());
                                }
                            }
                            case 3 -> {
                                try {
                                    System.out.print("Enter min quantity: ");
                                    int qty = scInt.nextInt();
                                    scInt.nextLine();
                                    System.out.print("Sort type (asc/desc): ");
                                    String sortType = scStr.nextLine();

                                    List<Product> products = cityService.quantityTovar(qty, sortType);
                                    if (products.isEmpty()) System.out.println("No products found.");
                                    else products.forEach(System.out::println);
                                } catch (Exception e) {
                                    System.out.println("Error filtering products: " + e.getMessage());
                                }
                            }
                            case 0 -> cityLoop = false;
                            default -> System.out.println("Invalid option!");
                        }
                    }
                }

                case 0 -> {
                    isRunning = false;
                    System.out.println("POKA!");
                }

                default -> System.out.println("Invalid choice!");
            }
        }
    }
}

















