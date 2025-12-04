package com.jspiders.project;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import java.time.LocalDate;
import java.util.List;

public class OneToMany {
     static SessionFactory sessionFactory = null;

    static {
        Configuration configuration = new Configuration();
        configuration.configure("hibernate.cfg.xml");
        sessionFactory = configuration.buildSessionFactory();
    }

public static void addAudiandShows(){
        Session session=sessionFactory.openSession();
        Transaction transaction=session.beginTransaction();

    System.out.println("creating Auditorium");
    Audi a1=new Audi();
    a1.setName("Rohit");
    a1.setSeat_columns(20);
    a1.setSeat_rows(25);

    System.out.println("creating show1");
    Shows s1=new Shows();
    s1.setShowtime(LocalDate.now());
    s1.setEndtime(LocalDate.now());
    s1.setStatus("Avaliable");

    System.out.println("creating Show2");
    Shows s2=new Shows();
    s2.setShowtime(LocalDate.now());
    s2.setEndtime(LocalDate.now());
    s2.setStatus("Avaliable");

    System.out.println("creating Show3");
    Shows s3=new Shows();
    s3.setShowtime(LocalDate.now());
    s3.setEndtime(LocalDate.now());
    s3.setStatus("Avaliable");


    transaction.commit();
    session.close();

}

public static void getShowsByAudi(Long audiId){
    Session session=sessionFactory.openSession();
    Transaction transaction=session.beginTransaction();

    System.out.println("Finding Audi with id :"+audiId);
    Audi audi=session.find(Audi.class,audiId);
    List<Shows>shows=audi.getShows();
    System.out.println("=========Show Details ========");
    for (int i=0;i<shows.size()-1;i++){
        System.out.println();
        System.out.println("=========Show Details ========");
        System.out.println("ShowsId:"+shows.get(i).getId());
        System.out.println("ShowStartTime:"+shows.get(i).getShowtime());
        System.out.println("ShowEndTime:"+shows.get(i).getEndtime());
        System.out.println("ShowStatus:"+shows.get(i).getStatus());
    }
    transaction.commit();
    session.close();

}
public static void addShow(Long audiId){
    Session session=sessionFactory.openSession();
    Transaction transaction=session.beginTransaction();
    System.out.println("Creating show");
    Shows s1 = new Shows();
    s1.setShowtime(LocalDate.now());
    s1.setEndtime(LocalDate.now());
    s1.setStatus("NEW-SHOW-S2");

    System.out.println("Finding Audi with id : "+audiId);
    Audi a1 = session.find(Audi.class,audiId);

    System.out.println("Linking show to audi");
    a1.getShows().add(s1);

    session.persist(a1);
    transaction.commit();
    System.out.println("Show added Successfully");

    session.close();
}
    public static void deleteAudi(Long audiId, Long showId)
    {
        System.out.println("Delete auditorium by id : "+audiId);
        Session session = sessionFactory.openSession();
        Transaction transaction = session.beginTransaction();

        System.out.println("Finding Audi with id : "+audiId);
        Audi a2 = session.find(Audi.class,audiId);
     List<Shows>shows=a2.getShows();
     for(int i=0;i<shows.size()-1;i++){
         if(shows.get(i).getId()==showId){
             System.out.println("show find with id "+showId);
             shows.remove(i);
         }
     }
        session.merge(a2);
        transaction.commit();

        System.out.println("Auditorium with given id deleted "+audiId);
        session.close();
    }


    public static void main(String[] args) {
//addAudiandShows();
//    getShowsByAudi(1l);
//addShow(1l);
       deleteAudi(1l,1l);

       sessionFactory.close();



    }
}
