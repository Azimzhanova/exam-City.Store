package service;

import java.util.List;

public interface StoreService<T>{
    List<T> add(T t );
    T findById(Long id);
    String removeByBrand(String brand);
    List<T> filterByBrand(List<T> t, String brand);
    List<T> getAllTovar();
}
