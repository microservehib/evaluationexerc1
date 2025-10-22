package org.example.service;

import org.example.classes.Categorie;
import org.example.classes.Comande;
import org.example.classes.LigneCommandeProduit;
import org.example.classes.Produit;
import org.example.dao.IDao;
import org.example.util.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;

import java.util.Date;
import java.util.List;

public class ProduitService implements IDao<Produit> {

    @Override
    public boolean create(Produit o) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();
        session.save(o);
        tx.commit();
        session.close();
        return true;
    }

    @Override
    public Produit getById(int id) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Produit p = session.get(Produit.class, id);
        session.close();
        return p;
    }

    @Override
    public List<Produit> getAll() {
        Session session = HibernateUtil.getSessionFactory().openSession();
        List<Produit> produits = session.createQuery("from Produit", Produit.class).list();
        session.close();
        return produits;
    }

    @Override
    public boolean update(Produit o) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();
        session.update(o);
        tx.commit();
        session.close();
        return true;
    }

    @Override
    public boolean delete(Produit o) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();
        session.delete(o);
        tx.commit();
        session.close();
        return true;
    }

    // ✅ Produits par catégorie
    public List<Produit> getProduitsByCategorie(Categorie c) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        List<Produit> produits = session.createQuery(
                        "FROM Produit WHERE categorie = :cat", Produit.class)
                .setParameter("cat", c)
                .list();
        session.close();
        return produits;
    }

//     ✅ Produits commandés entre deux dates
public List<Produit> getProduitsCommandesEntreDates(Date d1, Date d2) {
    Session session = HibernateUtil.getSessionFactory().openSession();
    List<Produit> produits = session.createQuery(
                    "SELECT DISTINCT lc.produit FROM LigneCommandeProduit lc " +
                            "WHERE lc.commande.dateCommande BETWEEN :d1 AND :d2",
                    Produit.class)
            .setParameter("d1", d1)
            .setParameter("d2", d2)
            .list();
    session.close();
    return produits;
}

    // ✅ Produits d’une commande donnée
    public void afficherProduitsParCommande(Comande cmd) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        List<LigneCommandeProduit> lignes = session.createQuery(
                        "FROM LigneCommandeProduit WHERE commande = :cmd", LigneCommandeProduit.class)
                .setParameter("cmd", cmd)
                .list();

        System.out.println("Commande : " + cmd.getId() + "    Date : " + cmd.getDateCommande());
        System.out.println("Liste des produits :");
        System.out.println("Référence\tPrix\tQuantité");

        for (LigneCommandeProduit lc : lignes) {
            System.out.println(lc.getProduit().getReference() + "\t" +
                    lc.getProduit().getPrix() + " DH\t" +
                    lc.getQuantite());
        }
        session.close();
    }

    // ✅ Produits dont le prix > 100 DH (requête nommée)
    public List<Produit> getProduitsPrixSup100() {
        Session session = HibernateUtil.getSessionFactory().openSession();
        List<Produit> produits = session.createNamedQuery("Produit.findByPriceSup100", Produit.class).list();
        session.close();
        return produits;
    }
    public List<Object[]> produitsDansCommande(int idCommande) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.createQuery(
                            "SELECT lc.produit.reference, lc.produit.prix, lc.quantite " +
                                    "FROM LigneCommandeProduit lc " +
                                    "WHERE lc.commande.id = :idCommande", Object[].class)
                    .setParameter("idCommande", idCommande)
                    .list();
        }
    }

}
