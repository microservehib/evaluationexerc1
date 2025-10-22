package org.example.classes;

import javax.persistence.Entity;
import javax.persistence.*;

@Entity
public class LigneCommandeProduit {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    private int quantite;
    @ManyToOne
    @JoinColumn(name = "produit_id", nullable = false)
    private Produit produit;

    @ManyToOne
    @JoinColumn(name = "commande_id", nullable = false)
    private Comande commande;

    public LigneCommandeProduit() {

    }

    public LigneCommandeProduit(Produit p1, Comande commande, int i) {
        produit= p1;
        commande= commande;
    }

    public int getQuantite() {
        return quantite;
    }

    public void setQuantite(int quantite) {
        this.quantite = quantite;
    }

    public LigneCommandeProduit(int quantite) {
        this.quantite = quantite;
    }


    public Produit getProduit() { return produit; }
    public void setProduit(Produit produit) { this.produit = produit; }

    public Comande getCommande() { return commande; }
    public void setCommande(Comande commande) { this.commande = commande; }
}
