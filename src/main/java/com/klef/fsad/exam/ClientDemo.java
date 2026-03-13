package com.klef.fsad.exam;

import java.util.Scanner;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.MutationQuery;

public class ClientDemo 
{
    public static void main(String[] args) 
    {
        ClientDemo demo = new ClientDemo();

        //demo.insertPayment();
        demo.deletePayment();
    }

    // Insert Record using Persistent Object
    public void insertPayment()
    {
        Configuration cfg = new Configuration();
        cfg.configure("hibernate.cfg.xml");

        SessionFactory sf = cfg.buildSessionFactory();
        Session session = sf.openSession();

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter Payment ID:");
        int id = sc.nextInt();

        System.out.println("Enter Name:");
        String name = sc.next();

        System.out.println("Enter Date:");
        String date = sc.next();

        System.out.println("Enter Status:");
        String status = sc.next();

        Payment p = new Payment();
        p.setId(id);
        p.setName(name);
        p.setDate(date);
        p.setStatus(status);

        Transaction t = session.beginTransaction();

        session.persist(p);

        t.commit();

        System.out.println("Payment Inserted Successfully");

        session.close();
        sf.close();
        sc.close();
    }

    // Delete Record using Named Parameter
    public void deletePayment()
    {
        Configuration cfg = new Configuration();
        cfg.configure("hibernate.cfg.xml");

        SessionFactory sf = cfg.buildSessionFactory();
        Session session = sf.openSession();

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter Payment ID to Delete:");
        int pid = sc.nextInt();

        Transaction t = session.beginTransaction();

        String hql = "delete from Payment where id=:pid";

        MutationQuery qry = session.createMutationQuery(hql);

        qry.setParameter("pid", pid);

        int n = qry.executeUpdate();

        t.commit();

        if(n>0)
            System.out.println("Payment Deleted Successfully");
        else
            System.out.println("Payment ID Not Found");

        session.close();
        sf.close();
        sc.close();
    }
}