package org.example.test;

import org.example.classes.Categorie;
import org.example.classes.Produit;
import org.example.service.CategorieService;
import org.example.service.ProduitService;

public class TestProduit {
    public static void main(String[] args) {
        ProduitService ps = new ProduitService();
        CategorieService cs = new CategorieService();

        // 1️⃣ Créer la catégorie
        Categorie c1 = new Categorie();
        c1.setNom("Électronique");
        cs.create(c1);

        // 2️⃣ Créer les produits
        Produit p1 = new Produit();
        p1.setReference("ES12");
        p1.setPrix(120F);
        p1.setCategorie(c1);
        ps.create(p1);

        Produit p2 = new Produit();
        p2.setReference("ZR85");
        p2.setPrix(100F);
        p2.setCategorie(c1);
        ps.create(p2);

        Produit p3 = new Produit();
        p3.setReference("EE85");
        p3.setPrix(200F);
        p3.setCategorie(c1);
        ps.create(p3);

        // 3️⃣ Vérifications
        System.out.println("Produits par catégorie Électronique :");
        ps.getProduitsByCategorie(c1).forEach(p ->
                System.out.println(p.getReference() + " - " + p.getPrix() + " DH")
        );

        System.out.println("\nProduits prix > 100 DH :");
        ps.getProduitsPrixSup100().forEach(p ->
                System.out.println(p.getReference() + " - " + p.getPrix() + " DH")
        );
    }
}
