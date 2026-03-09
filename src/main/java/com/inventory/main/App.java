package com.inventory.main;

import com.inventory.dao.ProductDAO;
import com.inventory.entity.Product;

public class App {

    public static void main(String[] args) {

        ProductDAO dao = new ProductDAO();

        // Insert
        dao.saveProduct(new Product("Laptop", "Electronics", 75000, 5));
        dao.saveProduct(new Product("Mouse", "Electronics", 1500, 20));
        dao.saveProduct(new Product("Chair", "Furniture", 3500, 10));

        System.out.println("---- All Products ----");
        dao.getAllProducts();

        System.out.println("---- Count ----");
        dao.countProducts();

        System.out.println("---- Sum ----");
        dao.sumPrices();

        System.out.println("---- Average ----");
        dao.averagePrice();

        System.out.println("---- Order by Price Desc ----");
        dao.orderByPriceDesc();
    }
}