package org.example.classes;

import javax.persistence.*;
import java.util.Date;
import java.util.List;

@Entity
public class Comande {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @Temporal(TemporalType.DATE)
    private Date dateCommande;

    @OneToMany(mappedBy = "commande", cascade = CascadeType.ALL)
    private List<LigneCommandeProduit> lignes;

    // Constructors
    public Comande() {
    }

    public Comande(Date date) {
        this.dateCommande = date;
    }

    public Comande(int id, Date date) {
        this.id = id;
        this.dateCommande = date;
    }

    // Getters and Setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public Date getDate() {
        return dateCommande;
    }

    public void setDate(Date date) {
        this.dateCommande = date;
    }

    public List<LigneCommandeProduit> getLignes() {
        return lignes;
    }

    public void setLignes(List<LigneCommandeProduit> lignes) {
        this.lignes = lignes;
    }

    // Optional custom getter for formatted date
    public String getDateCommande() {
        return dateCommande != null ? dateCommande.toString() : null;
    }

    public List<LigneCommandeProduit> getLignesCommande() {
        return lignes; // retourne la liste existante
    }

}
