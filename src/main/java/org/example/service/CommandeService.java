package org.example.service;

import org.example.classes.Categorie;
import org.example.classes.Comande;
import org.example.classes.LigneCommandeProduit;
import org.example.classes.Produit;
import org.example.dao.IDao;
import org.example.util.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;

import java.text.SimpleDateFormat;
import java.util.List;

public class CommandeService implements IDao<Comande> {
    @Override
    public boolean create(Comande o) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();
        session.save(o);
        tx.commit();
        session.close();
        return true;
    }


    @Override
    public Comande getById(int id) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Comande c = session.get(Comande.class, id);
        session.close();
        return c;
    }

    @Override
    public List<Comande> getAll() {
        Session session = HibernateUtil.getSessionFactory().openSession();
        List<Comande> list = session.createQuery("from Comande", Comande.class).list();
        session.close();
        return list;
    }
    public void afficherCommandeAvecProduits(Long commandeId) {
        Session session = HibernateUtil.getSessionFactory().openSession();

        Comande commande = session.get(Comande.class, commandeId);
        if (commande != null) {
            SimpleDateFormat sdf = new SimpleDateFormat("dd MMMM yyyy");
            System.out.println("Commande : " + commande.getId() + "    Date : " + sdf.format(commande.getDateCommande()));
            System.out.println("Liste des produits :");
            System.out.println("Référence\tPrix\tQuantité");

            for (LigneCommandeProduit lc : commande.getLignesCommande()) {
                Produit p = lc.getProduit();
                System.out.println(p.getReference() + "\t" + p.getPrix() + " DH\t" + lc.getQuantite());
            }
        } else {
            System.out.println("Commande introuvable !");
        }

        session.close();
    }




    @Override
    public boolean update(Comande o) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();
        session.update(o);
        tx.commit();
        session.close();
        return true;
    }

    @Override
    public boolean delete(Comande o) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();
        session.delete(o);
        tx.commit();
        session.close();
        return true;
    }
}
