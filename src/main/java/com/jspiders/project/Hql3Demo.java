package com.jspiders.project;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

import java.util.Scanner;

public class Hql3Demo {
    static Scanner sc=new Scanner(System.in);
   static SessionFactory sessionFactory;

    public static void login(){
        Configuration config=new Configuration();
        config.configure("hibernate.cfg.xml");

        SessionFactory sessionFactory=config.buildSessionFactory();
        Session session=sessionFactory.openSession();
        System.out.println("Enter your choice");


    }

}
