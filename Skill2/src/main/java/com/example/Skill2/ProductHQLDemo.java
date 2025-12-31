package com.example.Skill2;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.query.Query;

public class ProductHQLDemo {

    public static void main(String[] args) {

        // STEP 1: Open session
        Session session = HibernateUtil.getSessionFactory().openSession();

        // ================================
        // TASK 1: Sort products by price (ASC)
        // ================================
        System.out.println("Products sorted by price (Ascending):");

        String hql1 = "FROM Product p ORDER BY p.price ASC";
        Query<Product> query1 = session.createQuery(hql1, Product.class);
        List<Product> products1 = query1.list();

        for (Product p : products1) {
            System.out.println(p.getName() + " - " + p.getPrice());
        }

        // ================================
        // TASK 2: Count total number of products
        // ================================
        String hql2 = "SELECT COUNT(p) FROM Product p";
        Query<Long> query2 = session.createQuery(hql2, Long.class);
        Long count = query2.uniqueResult();

        System.out.println("\nTotal number of products: " + count);

        // ================================
        // TASK 3: LIKE query (name contains 'lap')
        // ================================
        System.out.println("\nProducts with name containing 'lap':");

        String hql3 = "FROM Product p WHERE p.name LIKE :pattern";
        Query<Product> query3 = session.createQuery(hql3, Product.class);
        query3.setParameter("pattern", "%lap%");
        List<Product> products3 = query3.list();

        for (Product p : products3) {
            System.out.println(p.getName());
        }

        // STEP 4: Close session
        session.close();
        HibernateUtil.getSessionFactory().close();
    }
}
