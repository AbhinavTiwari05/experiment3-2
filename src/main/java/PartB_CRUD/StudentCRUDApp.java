package PartB_CRUD;

import org.hibernate.Session;
import org.hibernate.Transaction;

public class StudentCRUDApp {
    public static void main(String[] args) {
        // Create
        StudentEntity s1 = new StudentEntity("Abhinav Tiwari", "Spring & Hibernate");
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();
        session.persist(s1);
        tx.commit();
        System.out.println("Inserted: " + s1);

        // Read
        session = HibernateUtil.getSessionFactory().openSession();
        StudentEntity fetched = session.get(StudentEntity.class, s1.getId());
        System.out.println("Fetched: " + fetched);
        session.close();

        // Update
        session = HibernateUtil.getSessionFactory().openSession();
        tx = session.beginTransaction();
        fetched.setCourse("Advanced Java");
        session.merge(fetched);
        tx.commit();
        System.out.println("Updated: " + fetched);
        session.close();

        // Delete
        session = HibernateUtil.getSessionFactory().openSession();
        tx = session.beginTransaction();
        StudentEntity toDelete = session.get(StudentEntity.class, fetched.getId());
        if (toDelete != null) session.remove(toDelete);
        tx.commit();
        System.out.println("Deleted id=" + fetched.getId());
        session.close();

        HibernateUtil.shutdown();
    }
}
