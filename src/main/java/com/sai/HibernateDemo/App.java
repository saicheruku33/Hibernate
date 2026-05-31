package com.sai.HibernateDemo;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class App {

    public static void main(String[] args) {

        Configuration config = new Configuration()
                .configure("hibernate.cfg.xml")
                .addAnnotatedClass(Student.class);

        SessionFactory factory = config.buildSessionFactory();
        Session session = factory.openSession();

        Transaction transaction = session.beginTransaction();

        // CREATE
        Student s1 = new Student();
        s1.setId(1);
        s1.setName("Sai");
        s1.setTech("Java");

        session.persist(s1);

        // READ
        Student student = session.find(Student.class, 1);
        System.out.println(student);

        // UPDATE
        student.setTech("Java_GENAI");
        session.merge(student);

        // DELETE
        // session.remove(student);

        transaction.commit();

        session.close();
        factory.close();
    }
}