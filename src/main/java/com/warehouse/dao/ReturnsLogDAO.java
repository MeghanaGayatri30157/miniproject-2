package com.warehouse.dao;


import com.warehouse.entity.ReturnLog;
import com.warehouse.entity.StockLedger;
import com.warehouse.util.HibernateUtil;
import org.hibernate.*;

public class ReturnsLogDAO {

    public void processReturn(ReturnLog returnLog, StockLedger ledger) {

        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();

        try {
            session.save(returnLog);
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
