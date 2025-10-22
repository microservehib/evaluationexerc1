package org.example.classes;

import javax.persistence.*;
import java.util.List;

@Entity
@NamedQuery(
        name = "Produit.findByPriceSup100",
        query = "SELECT p FROM Produit p WHERE p.prix > 100"
)
public class Produit {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String reference ;
    private Float prix;
    @ManyToOne(fetch = FetchType.EAGER, optional = false)
    @JoinColumn(name = "categorie_id")
    private Categorie categorie;
//    @OneToMany(mappedBy = "produit")
//    private List<LigneCommandeProduit> lignes;
    public Produit(Float prix, String reference, int id) {
        this.prix = prix;
        this.reference = reference;
        this.id = (long) id;
    }
    public Produit(Float prix, String reference) {
        this.prix = prix;
        this.reference = reference;
    }


    public Produit() {

    }

    public Float getPrix() {
        return prix;
    }

    public void setPrix(Float prix) {
        this.prix = prix;
    }

    public String getReference() {
        return reference;
    }

    public void setReference(String reference) {
        this.reference = reference;
    }


    public void setCategorie(Categorie c1) {
        this.categorie = c1;
    }
    public Categorie getCategorie() {
        return categorie;
    }
}
