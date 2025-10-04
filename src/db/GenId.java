package db;

public class GenId {
    public static Long cityId = 0L;
    public static Long productId = 0L;
    public static Long storeId = 0L;

    public static Long genCityId(){
        return ++cityId;
    }
    public static Long genProductId(){
        return ++productId;
    }
    public static Long genStoreId(){
        return ++storeId;
    }


}
