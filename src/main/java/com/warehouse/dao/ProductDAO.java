package com.warehouse.dao;


import com.warehouse.entity.Product;
import com.warehouse.util.HibernateUtil;
import org.hibernate.*;

public class ProductDAO {

    public void save(Product product) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();
        session.save(product);
        tx.commit();
        session.close();
    }

    public Product findById(int id) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Product p = session.get(Product.class, id);
        session.close();
        return p;
    }

    public void deactivate(int productId) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();

        Product p = session.get(Product.class, productId);
        if (p != null) {
            p.setStatus("INACTIVE");
            session.update(p);
        }

        tx.commit();
        session.close();
    }
}

