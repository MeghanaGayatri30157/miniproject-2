package com.warehouse.dao;


import com.warehouse.entity.*;
import com.warehouse.util.HibernateUtil;
import org.hibernate.*;

import java.util.List;

public class DispatchDAO {

    public void dispatchOrder(Dispatch dispatch,
                              SalesOrder order,
                              List<StockLedger> ledgers) {

        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();

        try {
            session.save(dispatch);
            order.setStatus("DISPATCHED");
            session.update(order);

            for (StockLedger ledger : ledgers) {
                session.save(ledger);
            }

            tx.commit();
        } catch (Exception e) {
            tx.rollback();
            throw e;
        } finally {
            session.close();
        }
    }

    public void confirmDelivery(int dispatchId) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();

        Dispatch d = session.get(Dispatch.class, dispatchId);
        if (d != null) {
            d.setStatus("DELIVERED");
            session.update(d);
        }

        tx.commit();
        session.close();
    }
}

