package com.klef.fsad.exam;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;
import java.util.Date;
import java.util.List;

public class ClientDemo {
    public static void main(String[] args) {
        SessionFactory factory = new Configuration().configure("hibernate.cfg.xml").addAnnotatedClass(Ticket.class).buildSessionFactory();
        
        // I. Insert records using persistent object
        insertRecords(factory);
        
        // Display all records
        displayAllRecords(factory);
        
        // II. Update fields using HQL with positional parameters
        updateRecordById(factory, 1, "Updated Ticket Name", "Closed");
        
        // Display all records after update
        System.out.println("\n--- After Update ---");
        displayAllRecords(factory);
        
        factory.close();
    }
    
    private static void insertRecords(SessionFactory factory) {
        Session session = factory.openSession();
        Transaction tx = null;
        
        try {
            tx = session.beginTransaction();
            
            Ticket t1 = new Ticket("Bug Fix - Login Issue", new Date(), "Open", "High");
            Ticket t2 = new Ticket("Feature Request - Dashboard", new Date(), "In Progress", "Medium");
            Ticket t3 = new Ticket("Support - Password Reset", new Date(), "Open", "Low");
            
            session.save(t1);
            session.save(t2);
            session.save(t3);
            
            tx.commit();
            System.out.println("Records inserted successfully!");
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            e.printStackTrace();
        } finally {
            session.close();
        }
    }
    
    private static void updateRecordById(SessionFactory factory, int id, String newName, String newStatus) {
        Session session = factory.openSession();
        Transaction tx = null;
        
        try {
            tx = session.beginTransaction();
            
            String hql = "UPDATE Ticket SET name = ?1, status = ?2 WHERE id = ?3";
            Query query = session.createQuery(hql);
            query.setParameter(1, newName);
            query.setParameter(2, newStatus);
            query.setParameter(3, id);
            
            int result = query.executeUpdate();
            tx.commit();
            System.out.println("Rows affected: " + result);
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            e.printStackTrace();
        } finally {
            session.close();
        }
    }
    
    private static void displayAllRecords(SessionFactory factory) {
        Session session = factory.openSession();
        
        try {
            List<Ticket> tickets = session.createQuery("FROM Ticket", Ticket.class).list();
            System.out.println("\n--- All Tickets ---");
            for (Ticket ticket : tickets) {
                System.out.println(ticket);
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            session.close();
        }
    }
}
