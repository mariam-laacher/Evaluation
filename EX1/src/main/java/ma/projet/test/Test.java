package ma.projet.test;

import ma.projet.classes.Categorie;
import ma.projet.classes.Produit;
import ma.projet.classes.Commande;
import ma.projet.classes.LigneCommandeProduit;
import ma.projet.service.ProduitService;
import ma.projet.service.CommandeService;
import ma.projet.service.LigneCommandeService;
import ma.projet.util.HibernateConfig;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import java.time.LocalDate;
import java.util.List;

public class Test {

    public static void main(String[] args) {
        AnnotationConfigApplicationContext context =
                new AnnotationConfigApplicationContext(HibernateConfig.class);

        ProduitService produitService = context.getBean(ProduitService.class);
        CommandeService commandeService = context.getBean(CommandeService.class);
        LigneCommandeService ligneService = context.getBean(LigneCommandeService.class);

        // --- Catégories ---
        Categorie cat1 = new Categorie();
        cat1.setCode("ELEC");
        cat1.setLibelle("Électronique");

        Categorie cat2 = new Categorie();
        cat2.setCode("MEUB");
        cat2.setLibelle("Mobilier");

        // --- Produits ---
        Produit p1 = new Produit();
        p1.setReference("TV43X");
        p1.setPrix(3500f);
        p1.setCategorie(cat1);

        Produit p2 = new Produit();
        p2.setReference("SMG-S24");
        p2.setPrix(9500f);
        p2.setCategorie(cat1);

        Produit p3 = new Produit();
        p3.setReference("CHAISE-LUX");
        p3.setPrix(850f);
        p3.setCategorie(cat2);

        Produit p4 = new Produit();
        p4.setReference("TABLE-BOIS");
        p4.setPrix(1200f);
        p4.setCategorie(cat2);

        produitService.create(p1);
        produitService.create(p2);
        produitService.create(p3);
        produitService.create(p4);

        // --- Commandes ---
        Commande c1 = new Commande();
        c1.setDate(LocalDate.of(2023, 11, 10));
        commandeService.create(c1);

        Commande c2 = new Commande();
        c2.setDate(LocalDate.of(2024, 2, 18));
        commandeService.create(c2);

        // --- Lignes de commande ---
        LigneCommandeProduit l1 = new LigneCommandeProduit();
        l1.setProduit(p1);
        l1.setCommande(c1);
        l1.setQuantite(2);

        LigneCommandeProduit l2 = new LigneCommandeProduit();
        l2.setProduit(p2);
        l2.setCommande(c1);
        l2.setQuantite(1);

        LigneCommandeProduit l3 = new LigneCommandeProduit();
        l3.setProduit(p3);
        l3.setCommande(c2);
        l3.setQuantite(4);

        LigneCommandeProduit l4 = new LigneCommandeProduit();
        l4.setProduit(p4);
        l4.setCommande(c2);
        l4.setQuantite(3);

        ligneService.create(l1);
        ligneService.create(l2);
        ligneService.create(l3);
        ligneService.create(l4);

        // --- Requêtes de test ---
        System.out.println("\n--- Produits de la catégorie Électronique ---");
        List<Produit> produitsCat1 = produitService.findByCategorie(cat1);
        for (Produit p : produitsCat1) {
            System.out.printf("Réf : %-10s Prix : %-8.2f Catégorie : %s%n",
                    p.getReference(), p.getPrix(), p.getCategorie().getLibelle());
        }

        System.out.println("\n--- Produits de la commande c1 ---");
        produitService.findByCommande(c1.getId());

        System.out.println("\n--- Produits commandés entre 2023-01-01 et 2024-12-31 ---");
        LocalDate start = LocalDate.of(2023, 1, 1);
        LocalDate end = LocalDate.of(2024, 12, 31);
        produitService.findByDateCommande(start, end);

        System.out.println("\n--- Produits avec prix > 1000 DH ---");
        produitService.findProduitsPrixSuperieur(1000f);

        context.close();
    }
}
