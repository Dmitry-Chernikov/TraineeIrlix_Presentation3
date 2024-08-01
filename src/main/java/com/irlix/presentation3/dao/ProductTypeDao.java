package com.irlix.presentation3.dao;

import com.irlix.presentation3.model.TypeConfectionery;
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
 * Класс ProductTypeDao
 */
public class ProductTypeDao implements AutoCloseable {
    private static final SessionFactory sessionFactory;

    static {
        sessionFactory = new Configuration().configure().addAnnotatedClass(TypeConfectionery.class).buildSessionFactory();
    }

    public void addProductType (TypeConfectionery typeConfectionery){
        try (Session session = sessionFactory.openSession()) {
            session.beginTransaction();
            session.save(typeConfectionery);
            session.getTransaction().commit();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public List<TypeConfectionery> listProductType () {
        List<TypeConfectionery> typeConfectioneries = null;
        try (Session session = sessionFactory.openSession()) {
            session.beginTransaction();
            typeConfectioneries = session.createQuery("from type_confectionery", TypeConfectionery.class).list();
            session.getTransaction().commit();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return typeConfectioneries;
    }

    public void updateProductType(int idTypeConfectionery, TypeConfectionery typeConfectionery){
        try (Session session = sessionFactory.openSession()) {
            session.beginTransaction();
            TypeConfectionery typeConfectioneryDb = (TypeConfectionery) session.get(TypeConfectionery.class, idTypeConfectionery);
            typeConfectioneryDb = typeConfectionery;
            session.update(typeConfectioneryDb);
            session.getTransaction().commit();
        } catch (Exception e){
            e.printStackTrace();
        }
    }

    public void removeProductType(int idTypeConfectionery){
        try (Session session = sessionFactory.openSession()) {
            session.beginTransaction();
            TypeConfectionery typeConfectionery = (TypeConfectionery) session.get(TypeConfectionery.class, idTypeConfectionery);
            session.delete(typeConfectionery);
            session.getTransaction().commit();
        }
    }

    @Override
    public void close() throws Exception {
        sessionFactory.close();
    }
}
