package com.klef.fsad.exam;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import java.util.Date;

public class ClientDemo 
{
    public static void main(String[] args) 
    {
        SessionFactory factory = new Configuration().configure().buildSessionFactory();
        Session session = factory.openSession();

        Transaction tx1 = session.beginTransaction();

        CustomerAccount ca = new CustomerAccount();
        ca.setName("Aditya Singh");
        ca.setDescription("Premium Customer");
        ca.setDate(new Date());
        ca.setStatus("ACTIVE");

        session.save(ca);
        tx1.commit();

        Transaction tx2 = session.beginTransaction();

        CustomerAccount existing = session.get(CustomerAccount.class, ca.getId());
        if(existing != null)
        {
            existing.setName("Updated Name");
            existing.setStatus("INACTIVE");
            session.update(existing);
        }

        tx2.commit();

        session.close();
        factory.close();
    }
}
