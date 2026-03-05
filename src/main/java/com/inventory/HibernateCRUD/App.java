package com.inventory.HibernateCRUD;

import org.hibernate.Transaction;
//import org.hibernate.Criteria;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.boot.Metadata;
import org.hibernate.boot.MetadataSources;
import org.hibernate.boot.registry.StandardServiceRegistry;
import org.hibernate.boot.registry.StandardServiceRegistryBuilder;


/**
 * Hello world!
 */
/**
 * 
 */
public class App {
    public static void main(String[] args) {
        System.out.println("Hello World!");
        StandardServiceRegistry ssr = new StandardServiceRegistryBuilder().configure("hibernate.config.xml").build();
        Metadata md = new MetadataSources(ssr).getMetadataBuilder().build();
        
        
        SessionFactory sf = md.getSessionFactoryBuilder().build();
        Session s = sf.openSession();
        
        Transaction t = s.beginTransaction();
        Product p1 = new Product("Laptop","HP Laptop",5500,10);
        Product p2 = new Product("Mouse","Wireless Mouse",800,50);
        
        Session session = HibernateUtil.getSessionFactory().openSession();
        Product product = session.get(Product.class, 1);
        
        System.out.println(product.getName());
        //session.close();

        s.save(p1);
        s.save(p2);
        t.commit();
        s.getTransaction().commit();
        s.close();
        sf.close();
        
    }
}
