package com.jspiders.project;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;

public class HqlDemo {

    public static void main(String[] args) {
        Configuration config =new Configuration();
config.configure("hibernate.cfg.xml");

        //build session factory
SessionFactory sessionFactory = config.buildSessionFactory();

        System.out.println("sessionFactory created..");

        //get session from session factory
        Session session = sessionFactory.openSession();//connect to db
        System.out.println("session created..");

        //logics FROM Entity ref WHERE ref.dataMember = value;
        String selectUsersByName_HQL = "FROM Audi adi WHERE adi.name = 'Audi-1'";

        Query<Audi> query = session.createQuery(selectUsersByName_HQL,Audi.class);
        Audi a1 = query.uniqueResult();
        System.out.println(a1);


        //close session
        session.close();
        System.out.println("session closed..");
        //close session factory
        sessionFactory.close();
        System.out.println("sessionFactory closed..");

        System.out.println("Program ends...");
    }
}
