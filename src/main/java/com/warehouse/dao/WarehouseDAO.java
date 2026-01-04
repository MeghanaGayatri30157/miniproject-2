package com.warehouse.dao;

import com.warehouse.entity.Warehouse;
import com.warehouse.util.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;

import java.util.List;

public class WarehouseDAO {

    // Save a warehouse to the database
    public void saveWarehouse(Warehouse warehouse) {
        Transaction tx = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            tx = session.beginTransaction();   // start transaction
            session.save(warehouse);           // save entity
            tx.commit();                       // commit transaction ✅
            System.out.println("Warehouse saved successfully!");
        } catch (Exception e) {
            if (tx != null) tx.rollback();     // rollback on error
            e.printStackTrace();
        }
    }

    // Get all warehouses from the database
    public List<Warehouse> getAllWarehouses() {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.createQuery("FROM Warehouse", Warehouse.class).list();
        }
    }

    // Find warehouse by ID
    public Warehouse getWarehouseById(int id) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.get(Warehouse.class, id);
        }
    }

    // Update warehouse
    public void updateWarehouse(Warehouse warehouse) {
        Transaction tx = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            tx = session.beginTransaction();
            session.update(warehouse);
            tx.commit();
            System.out.println("Warehouse updated successfully!");
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            e.printStackTrace();
        }
    }

    // Delete warehouse
    public void deleteWarehouse(Warehouse warehouse) {
        Transaction tx = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            tx = session.beginTransaction();
            session.delete(warehouse);
            tx.commit();
            System.out.println("Warehouse deleted successfully!");
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            e.printStackTrace();
        }
    }
    public void save(Warehouse w) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();

        try {
            session.save(w);
            tx.commit();
        } catch (Exception e) {
            tx.rollback();
            throw e;
        } finally {
            session.close();
        }
    }
}
