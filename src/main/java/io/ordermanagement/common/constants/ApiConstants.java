package io.ordermanagement.common.constants;

public final class ApiConstants {
    
    private ApiConstants() {}
    
    public static final String API_BASE_PATH = "/api/v1";
    public static final String ORDERS_PATH = API_BASE_PATH + "/orders";
    public static final String CUSTOMERS_PATH = API_BASE_PATH + "/customers";
    public static final String PRODUCTS_PATH = API_BASE_PATH + "/products";
    public static final String ANALYTICS_PATH = API_BASE_PATH + "/analytics";
    
    public static final int DEFAULT_PAGE_SIZE = 10;
    public static final int MAX_PAGE_SIZE = 100;
    public static final String DEFAULT_SORT_FIELD = "id";
    public static final String DEFAULT_SORT_DIRECTION = "desc";
}