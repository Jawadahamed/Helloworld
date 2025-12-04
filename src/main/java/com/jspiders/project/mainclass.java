package com.jspiders.project;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class mainclass {

    private static SessionFactory sessionFactory=null;
    static {
        Configuration configuration=new Configuration();
       configuration.configure("hibernate.cfg.xml");
       sessionFactory=configuration.buildSessionFactory();
    }

    public static void Add(){
       Session session= sessionFactory.openSession();
       Transaction transaction =session.beginTransaction();
        Audi a1=new Audi();
        a1.setName("Audi-123");
        a1.setSeat_rows(25);
        a1.setSeat_columns(22);

        Audi_Adderss ad=new Audi_Adderss();
        ad.setArea("HsR");
        ad.setCity("bombay");
        ad.setStreet("Street-143");
        ad.setPincode(123356);

        a1.setAddress(ad);

        session.persist(a1);
        transaction.commit();
        session.close();
    }

    public static void get(Long id){
        Session session=sessionFactory.openSession();
        Transaction transaction= session.beginTransaction();
        Audi a=session.find(Audi.class,1);
        System.out.println("name :"+a.getName());
        System.out.println("Seatrows:"+a.getSeat_rows());
        System.out.println("Seatcolumns"+a.getSeat_columns());
        System.out.println("---------------------------------");
        System.out.println("Street:"+a.getAddress().getStreet());
        System.out.println("Area:"+a.getAddress().getArea());
        System.out.println("City:"+a.getAddress().getCity());
        System.out.println("Pincode:"+a.getAddress().getPincode());
        System.out.println("-------------------------------------");
        System.out.println("-------------------------------------");

        Audi_Adderss aa1=session.find(Audi_Adderss.class,1);
        System.out.println("ID:"+aa1.getId());
        System.out.println("StreetName:"+aa1.getStreet());
        System.out.println("Area:"+aa1.getArea());
        System.out.println("City:"+aa1.getCity());
        System.out.println("Pincode:"+aa1.getPincode());
        System.out.println("-------------------------");
        System.out.println("ID:"+aa1.getAudi().getId());
        System.out.println("name:"+aa1.getAudi().getName());
        System.out.println("seatrows"+aa1.getAudi().getSeat_rows());
        System.out.println("seatcolumns"+aa1.getAudi().getSeat_columns());


    }

    public static void main(String[] args) {
        Add();
//        get(1l);
    }
}
