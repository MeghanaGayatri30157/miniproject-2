package com.warehouse.dao;


import com.warehouse.util.HibernateUtil;
import com.warehouse.entity.PurchaseItem;
import org.hibernate.Session;
import org.hibernate.Transaction;

public class PurchaseItemsDAO {

    public void save(PurchaseItem item) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();

        try {
            session.save(item);
            tx.commit();
        } catch (Exception e) {
            tx.rollback();
            throw e;
        } finally {
            session.close();
        }
    }
}

