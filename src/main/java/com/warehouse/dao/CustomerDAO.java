package com.warehouse.dao;


import com.warehouse.entity.Customer;
import com.warehouse.util.*;
import org.hibernate.*;

public class CustomerDAO {

    public void save(Customer customer) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();
        session.save(customer);
        tx.commit();
        session.close();
    }

    public Customer findById(int id) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Customer c = session.get(Customer.class, id);
        session.close();
        return c;
    }
}
