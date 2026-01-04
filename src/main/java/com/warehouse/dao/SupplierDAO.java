package com.warehouse.dao;


import com.warehouse.entity.Supplier;
import com.warehouse.util.HibernateUtil;
import org.hibernate.*;

public class SupplierDAO {

    public void save(Supplier supplier) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();
        session.save(supplier);
        tx.commit();
        session.close();
    }

    public Supplier findById(int id) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Supplier s = session.get(Supplier.class, id);
        session.close();
        return s;
    }
}
