package org.example;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import org.hibernate.query.Query;

import java.util.Arrays;
import java.util.List;

public class Main {
    public static void main(String[] args) {

        SessionFactory sf = new Configuration()
                .addAnnotatedClass(org.example.Alien.class)
                .addAnnotatedClass(org.example.Laptop.class)
                .configure()
                .buildSessionFactory();
        Session session = sf.openSession();

        //Select * From laptop where ram = 32; ->Sql
        //From Laptop where ram=32; -> Hql
        String brand = "Apple";
        Query query = session.createQuery("select model from Laptop where brand like ?1", Laptop.class);
        query.setParameter(1, brand);
        List<Laptop> laptops = query.getResultList();


        System.out.println(laptops);
        session.close();

        sf.close();


    }
}