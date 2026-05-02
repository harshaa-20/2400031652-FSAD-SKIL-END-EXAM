package com.klef.fsad.exam;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

import java.util.Date;

public class ClientDemo {

    public static void main(String[] args) {

        SessionFactory factory = new Configuration()
                .configure("hibernate.cfg.xml")
                .buildSessionFactory();

        Session session = factory.openSession();

        // INSERT
        session.beginTransaction();

        Project p = new Project();
        p.setName("Final Year Project");
        p.setDescription("Hibernate Project");
        p.setDate(new Date());
        p.setStatus("Completed");

        session.save(p);
        session.getTransaction().commit();

        System.out.println("Inserted ID: " + p.getId());

        // FETCH BY ID
        Project p2 = session.get(Project.class, p.getId());

        System.out.println("\nFetched Record:");
        System.out.println(p2.getId() + " " + p2.getName());

        session.close();
        factory.close();
    }
}