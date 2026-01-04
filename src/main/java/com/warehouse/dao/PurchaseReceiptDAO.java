package com.warehouse.dao;



import com.warehouse.util.HibernateUtil;
import com.warehouse.entity.PurchaseReceipt;
import org.hibernate.Session;
import org.hibernate.Transaction;

public class PurchaseReceiptDAO {

    public void save(PurchaseReceipt receipt) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();

        try {
            session.save(receipt);
            tx.commit();
        } catch (Exception e) {
            tx.rollback();
            throw e;
        } finally {
            session.close();
        }
    }

    public PurchaseReceipt findById(int receiptId) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        PurchaseReceipt receipt = session.get(PurchaseReceipt.class, receiptId);
        session.close();
        return receipt;
    }
}

