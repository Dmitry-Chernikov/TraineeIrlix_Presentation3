package com.irlix.presentation3.dao;

import com.irlix.presentation3.model.Supplier;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

import java.util.List;

/**
 * Create by dmitry on 27.07.2024
 *
 * @author : Dmitry Chernikov
 * @date : 27.07.2024
 * @project : ConfectioneryFactory
 * Класс SupplierDao
 */
public class SupplierDao implements AutoCloseable{
    private static final SessionFactory sessionFactory;

    static {
        sessionFactory = new Configuration().configure().addAnnotatedClass(Supplier.class).buildSessionFactory();
    }

    public void addSupplier (Supplier supplier){
        try (Session session = sessionFactory.openSession()) {
            session.beginTransaction();
            session.save(supplier);
            session.getTransaction().commit();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public List<Supplier> listSuppliers () {
        List<Supplier> suppliers = null;
        try (Session session = sessionFactory.openSession()) {
            session.beginTransaction();
            suppliers = session.createQuery("from supplier", Supplier.class).list();
            session.getTransaction().commit();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return suppliers;
    }

    public void updateSupplier (int idSupplier, Supplier supplier){
        try (Session session = sessionFactory.openSession()) {
            session.beginTransaction();
            Supplier supplierDb = (Supplier) session.get(Supplier.class, idSupplier);
            supplierDb = supplier;
            session.update(supplierDb);
            session.getTransaction().commit();
        } catch (Exception e){
            e.printStackTrace();
        }
    }

    public void removeSupplier (int idSupplier){
        try (Session session = sessionFactory.openSession()) {
            session.beginTransaction();
            Supplier supplier = (Supplier) session.get(Supplier.class, idSupplier);
            session.delete(supplier);
            session.getTransaction().commit();
        }
    }

    @Override
    public void close() {
        sessionFactory.close();
    }
}
