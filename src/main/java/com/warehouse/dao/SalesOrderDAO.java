package com.warehouse.dao;

import com.warehouse.entity.OrderItem;
import com.warehouse.entity.SalesOrder;
import com.warehouse.util.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;

import java.util.List;

public class SalesOrderDAO {

    // Used when creating order WITH items
    public void saveOrder(SalesOrder order, List<OrderItem> items) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();

        try {
            session.save(order);
            for (OrderItem item : items) {
                session.save(item);
            }
            tx.commit();
        } catch (Exception e) {
            tx.rollback();
            throw e;
        } finally {
            session.close();
        }
    }

    // Used by MainApp (single order save)
    public void save(SalesOrder o) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();

        try {
            session.save(o);
            tx.commit();
        } catch (Exception e) {
            tx.rollback();
            throw e;
        } finally {
            session.close();
        }
    }

    public SalesOrder findById(int orderId) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        SalesOrder o = session.get(SalesOrder.class, orderId);
        session.close();
        return o;
    }
}
