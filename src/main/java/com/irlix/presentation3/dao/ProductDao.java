package com.irlix.presentation3.dao;

import com.irlix.presentation3.model.Confectionery;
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
 * Класс ProductDao
 */
public class ProductDao implements AutoCloseable {
    private static final SessionFactory sessionFactory;

    static {
        sessionFactory = new Configuration().configure().addAnnotatedClass(Confectionery.class).buildSessionFactory();
    }

    public void addProduct (Confectionery confectionery){
        try (Session session = sessionFactory.openSession()) {
            session.beginTransaction();
            session.save(confectionery);
            session.getTransaction().commit();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public List<Confectionery> listProduct () {
        List<Confectionery> confectioneries = null;
        try (Session session = sessionFactory.openSession()) {
            session.beginTransaction();
            confectioneries = session.createQuery("from confectionery", Confectionery.class).list();
            session.getTransaction().commit();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return confectioneries;
    }

    public void updateProduct(int idConfectionery, Confectionery confectionery){
        try (Session session = sessionFactory.openSession()) {
            session.beginTransaction();
            Confectionery confectioneryDb = (Confectionery) session.get(Confectionery.class, idConfectionery);
            confectioneryDb = confectionery;
            session.update(confectioneryDb);
            session.getTransaction().commit();
        } catch (Exception e){
            e.printStackTrace();
        }
    }

    public void removeProduct(int idConfectionery){
        try (Session session = sessionFactory.openSession()) {
            session.beginTransaction();
            Confectionery confectionery = (Confectionery) session.get(Confectionery.class, idConfectionery);
            session.delete(confectionery);
            session.getTransaction().commit();
        }
    }

    @Override
    public void close() throws Exception {
        sessionFactory.close();
    }
}
