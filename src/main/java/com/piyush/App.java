package com.piyush;

import com.piyush.entity.Alien;
import com.piyush.entity.Laptop;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args )
    {

        Laptop l1 = new Laptop();
        l1.setLid(5);
        l1.setBrand("Lenovo");
        l1.setModel("Rog");
        l1.setRam(16);

        Alien alien = new Alien();
        alien.setAid(105);
        alien.setName("Navin");
        alien.setTech("Java");
        alien.setLaptop(l1);

        SessionFactory sf = new Configuration()
                .addAnnotatedClass(com.piyush.entity.Alien.class)
                .addAnnotatedClass(com.piyush.entity.Laptop.class)
                .configure()
                .buildSessionFactory();

        Session session = sf.openSession();

        Transaction trn = session.beginTransaction();

        session.persist(l1);
        session.persist(alien);

        trn.commit();
        session.close();

    }
}
