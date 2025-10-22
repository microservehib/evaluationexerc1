package org.example.service;

import org.example.classes.Comande;
import org.example.classes.LigneCommandeProduit;
import org.example.dao.IDao;
import org.example.util.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;

import java.util.List;

public class LigneCommandeService implements IDao<LigneCommandeProduit> {
    @Override
    public boolean create(LigneCommandeProduit o) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();
        session.save(o);
        tx.commit();
        session.close();
        return true;
    }


    @Override
    public LigneCommandeProduit getById(int id) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        LigneCommandeProduit c = session.get(LigneCommandeProduit.class, id);
        session.close();
        return c;
    }

    @Override
    public List<LigneCommandeProduit> getAll() {
        Session session = HibernateUtil.getSessionFactory().openSession();
        List<LigneCommandeProduit> list = session.createQuery("from LigneCommandeProduit", LigneCommandeProduit.class).list();
        session.close();
        return list;
    }





    @Override
    public boolean update(LigneCommandeProduit o) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();
        session.update(o);
        tx.commit();
        session.close();
        return true;
    }

    @Override
    public boolean delete(LigneCommandeProduit o) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();
        session.delete(o);
        tx.commit();
        session.close();
        return true;
    }

    public LigneCommandeProduit[] getAllByCommande(Comande commande) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        List<LigneCommandeProduit> list = session.createQuery(
                        "from LigneCommandeProduit where commande.id = :commande_id",
                        LigneCommandeProduit.class
                )
                .setParameter("commande_id", commande.getId())
                .list();
        session.close();
        return list.toArray(new LigneCommandeProduit[0]);
    }



}
