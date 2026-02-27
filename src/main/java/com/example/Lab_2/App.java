package com.example.Lab_2;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import java.io.File;

public class App {

    public static void main(String[] args) {

        Product pd = new Product();
        pd.setId(1);
        pd.setName("Laptop");
        pd.setDescription("HP Laptop");
        pd.setPrice(55000.0);
        pd.setQuantity(10);

        SessionFactory factory = new Configuration()
                .configure(new File("src/main/java/com/example/Lab_2/hibernate.cfg.xml"))
                .addAnnotatedClass(Product.class)
                .buildSessionFactory();

        Session session = factory.openSession();

        Transaction tx = session.beginTransaction();

        session.persist(pd);

        tx.commit();

        session.close();
        factory.close();
    }
}