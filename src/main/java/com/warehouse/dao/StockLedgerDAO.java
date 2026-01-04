package com.warehouse.dao;


import com.warehouse.util.HibernateUtil;
import com.warehouse.entity.StockLedger;
import org.hibernate.Session;
import org.hibernate.Transaction;

public class StockLedgerDAO {

    public void save(StockLedger ledger) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();

        try {
            session.save(ledger);
            tx.commit();
        } catch (Exception e) {
            tx.rollback();
            throw e;
        } finally {
            session.close();
        }
    }
}
