package com.jspiders.project;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;

import java.util.List;

public class HqlDemo2 {
    public static void main(String[] args) {
        Configuration config=new Configuration();
        config.configure("hibernate.cfg.xml");

        SessionFactory sessionFactory=config.buildSessionFactory();
        Session session=sessionFactory.openSession();

        String selectUsersByName_HQL = "FROM Audi adi WHERE adi.name = 'Audi-1'";

        Query<Audi> query = session.createQuery(selectUsersByName_HQL,Audi.class);
        List<Audi> resultList= query.getResultList();
        System.out.println(resultList);
        for (Audi a1:resultList){
            System.out.println(a1);
        }


        //close session
        session.close();
        System.out.println("session closed..");
        //close session factory
        sessionFactory.close();
        System.out.println("sessionFactory closed..");

        System.out.println("Program ends...");
    }
}
