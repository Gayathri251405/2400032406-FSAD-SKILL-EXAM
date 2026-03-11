package com.klef.fsad.exam;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;

public class ClientDemo
{
  public static void main(String[] args)
  {

    Configuration cfg = new Configuration();
    cfg.configure();

    SessionFactory sf = cfg.buildSessionFactory();
    Session session = sf.openSession();
    Transaction tx = session.beginTransaction();

    // Insert Record using Persistent Object
    Service s = new Service(1,"Cleaning","10-03-2026","Pending");

    session.save(s);

    System.out.println("Record Inserted Successfully");

    // HQL Update using Named Parameters
    String hql = "update Service set name=:n, status=:st where id=:i";

    Query q = session.createQuery(hql);

    q.setParameter("n","Repair");
    q.setParameter("st","Completed");
    q.setParameter("i",1);

    int result = q.executeUpdate();

    System.out.println(result + " Record Updated");

    tx.commit();

    session.close();
    sf.close();
  }
}