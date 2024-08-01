package com.irlix.presentation3.dao;

import com.irlix.presentation3.model.Owner;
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
 * Класс OwnerDao
 */
public class OwnerDao implements AutoCloseable{
    private static final SessionFactory sessionFactory;

    static {
        sessionFactory = new Configuration().configure().addAnnotatedClass(Owner.class).buildSessionFactory();
    }

    public void addOwner (Owner owner) throws Exception{
        try (Session session = sessionFactory.openSession()) {
            session.beginTransaction();
            session.save(owner);
            session.getTransaction().commit();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public List<Owner> listOwners () {
        List<Owner> owners = null;
        try (Session session = sessionFactory.openSession()) {
            session.beginTransaction();
            owners = session.createQuery("from owner", Owner.class).list();
            session.getTransaction().commit();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return owners;
    }

    public void updateOwner(int idOwner, Owner owner){
        try (Session session = sessionFactory.openSession()) {
            session.beginTransaction();
            Owner ownerDb = (Owner) session.get(Owner.class, idOwner);
            ownerDb = owner;
            session.update(ownerDb);
            session.getTransaction().commit();
        } catch (Exception e){
            e.printStackTrace();
        }
    }

    public void removeOwner(int idOwner){
        try (Session session = sessionFactory.openSession()) {
            session.beginTransaction();
            Owner owner = (Owner) session.get(Owner.class, idOwner);
            session.delete(owner);
            session.getTransaction().commit();
        }
    }

    @Override
    public void close() {
        sessionFactory.close();
    }
}
