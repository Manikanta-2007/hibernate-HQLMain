package main;

import java.util.List;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.Query;
import entity.Product;
import util.HibernateUtil;

public class HQLMain {

    public static void main(String[] args) {

        Session session = HibernateUtil.getSessionFactory().openSession();

        Transaction tx = session.beginTransaction();

        Product p1 = new Product("Laptop", 90000, 5, "Gaming Laptop");
        Product p2 = new Product("Mobile", 30000, 10, "Smart Phone");
        Product p3 = new Product("Headphones", 2500, 15, "Wireless Headphones");

        session.save(p1);
        session.save(p2);
        session.save(p3);

        tx.commit();

        System.out.println("Records inserted successfully");

        List<Product> products = session.createQuery("from Product", Product.class).list();

        System.out.println("\nAll Products:");
        for (Product p : products) {
            System.out.println(p.getId() + " " + p.getName() + " " + p.getPrice());
        }

        Query<Product> query = session.createQuery("from Product where price > :minPrice", Product.class);
        query.setParameter("minPrice", 10000);
        List<Product> expensiveProducts = query.list();

        System.out.println("\nProducts with price > 10000:");
        for (Product p : expensiveProducts) {
            System.out.println(p.getId() + " " + p.getName() + " " + p.getPrice());
        
        }

        tx = session.beginTransaction();
        Query updateQuery = session.createQuery("update Product set price = :newPrice where name = :name");
        updateQuery.setParameter("newPrice", 60000);
        updateQuery.setParameter("name", "Laptop");
        int updatedRows = updateQuery.executeUpdate();
        tx.commit();

        System.out.println("\nUpdated rows: " + updatedRows);

        Transaction tx3 = session.beginTransaction();

        Query deleteQuery = session.createQuery("delete from Product where name = :pname");
        deleteQuery.setParameter("pname", "Headphones");

        int rowsDeleted = deleteQuery.executeUpdate();
        tx3.commit();

        System.out.println("Deleted rows: " + rowsDeleted);

        List<Product> finalProducts = session.createQuery("from Product", Product.class).list();

        System.out.println("\nFinal Products:");
        for (Product p : finalProducts) {
            System.out.println(p.getId() + " " + p.getName() + " " + p.getPrice());
        }

        session.close();
        HibernateUtil.getSessionFactory().close();

        System.out.println("\nHQL Operations Done Successfully");
    }
}
