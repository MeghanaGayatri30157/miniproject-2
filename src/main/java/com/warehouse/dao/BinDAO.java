package com.warehouse.dao;


import com.warehouse.entity.Bin;
import com.warehouse.util.HibernateUtil;
import org.hibernate.*;

public class BinDAO {

    public void save(Bin bin) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();
        session.save(bin);
        tx.commit();
        session.close();
    }
}

