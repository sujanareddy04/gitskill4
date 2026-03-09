package com.inventory.dao;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.Query;

import com.inventory.entity.Product;
import com.inventory.util.HibernateUtil;

public class ProductDAO {

    // Insert Product
    public void saveProduct(Product product) {
        Transaction tx = null;

        try (Session session = HibernateUtil.getSessionFactory().openSession()) {

            tx = session.beginTransaction();
            session.save(product);
            tx.commit();

            System.out.println("Product inserted successfully");

        } catch (Exception e) {
            if (tx != null) tx.rollback();
            e.printStackTrace();
        }
    }

    // HQL: Fetch all products
    public void getAllProducts() {

        try (Session session = HibernateUtil.getSessionFactory().openSession()) {

            Query<Product> query = session.createQuery("from Product", Product.class);
            List<Product> products = query.list();

            for (Product p : products) {
                System.out.println(p);
            }
        }
    }

    // HQL: Count products
    public void countProducts() {

        try (Session session = HibernateUtil.getSessionFactory().openSession()) {

            Long count = session.createQuery(
                    "select count(p) from Product p", Long.class)
                    .uniqueResult();

            System.out.println("Total products: " + count);
        }
    }

    // HQL: Sum of prices
    public void sumPrices() {

        try (Session session = HibernateUtil.getSessionFactory().openSession()) {

            Double sum = session.createQuery(
                    "select sum(p.price) from Product p", Double.class)
                    .uniqueResult();

            System.out.println("Total price sum: " + sum);
        }
    }

    // HQL: Average price
    public void averagePrice() {

        try (Session session = HibernateUtil.getSessionFactory().openSession()) {

            Double avg = session.createQuery(
                    "select avg(p.price) from Product p", Double.class)
                    .uniqueResult();

            System.out.println("Average price: " + avg);
        }
    }

    // HQL: Order by price
    public void orderByPriceDesc() {

        try (Session session = HibernateUtil.getSessionFactory().openSession()) {

            List<Product> list = session.createQuery(
                    "from Product p order by p.price desc", Product.class)
                    .list();

            for (Product p : list) {
                System.out.println(p);
            }
        }
    }
}