import ma.projet.classes.*;
import ma.projet.service.*;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

public class TestApplication {

    public static void main(String[] args) {
        try {
            // Services
            CategorieService categorieService = new CategorieService();
            ProduitService produitService = new ProduitService();
            CommandeService commandeService = new CommandeService();
            LigneCommandeService ligneCommandeService = new LigneCommandeService();

            // Format de date
            SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");

            // 1. Création des catégories
            System.out.println("=== Création des catégories ===");
            Categorie cat1 = new Categorie("CAT1", "Électronique");
            Categorie cat2 = new Categorie("CAT2", "Informatique");
            categorieService.create(cat1);
            categorieService.create(cat2);

            // 2. Création des produits
            System.out.println("\n=== Création des produits ===");
            Produit p1 = new Produit("ES12", 120, cat1);
            Produit p2 = new Produit("ZR85", 100, cat1);
            Produit p3 = new Produit("EE85", 200, cat2);
            Produit p4 = new Produit("AB12", 80, cat2);
            produitService.create(p1);
            produitService.create(p2);
            produitService.create(p3);
            produitService.create(p4);

            // 3. Création des commandes
            System.out.println("\n=== Création des commandes ===");
            Commande cmd1 = new Commande(sdf.parse("10/03/2013"));
            Commande cmd2 = new Commande(sdf.parse("14/03/2013"));
            commandeService.create(cmd1);
            commandeService.create(cmd2);

            // 4. Création des lignes de commande
            System.out.println("\n=== Création des lignes de commande ===");
            LigneCommande lc1 = new LigneCommande(7, cmd1, p1);
            LigneCommande lc2 = new LigneCommande(14, cmd1, p2);
            LigneCommande lc3 = new LigneCommande(5, cmd2, p3);
            LigneCommande lc4 = new LigneCommande(3, cmd2, p1);
            ligneCommandeService.create(lc1);
            ligneCommandeService.create(lc2);
            ligneCommandeService.create(lc3);
            ligneCommandeService.create(lc4);

            // 5. Test des fonctionnalités

            // a. Produits par catégorie
            System.out.println("\n=== Produits par catégorie (Électronique) ===");
            List<Produit> produitsParCategorie = produitService.getProduitsByCategorie(cat1);
            for (Produit p : produitsParCategorie) {
                System.out.println(p.getReference() + " - " + p.getPrix() + " DH");
            }

            // b. Produits commandés entre deux dates
            System.out.println("\n=== Produits commandés entre 01/03/2013 et 15/03/2013 ===");
            List<Object[]> produitsCommandes = produitService.getProduitsCommandesBetweenDates(
                    sdf.parse("01/03/2013"), sdf.parse("15/03/2013"));
            for (Object[] row : produitsCommandes) {
                System.out.println(row[0] + " - " + row[1] + " DH - Quantité totale: " + row[2]);
            }

            // c. Produits d'une commande spécifique
            System.out.println("\n=== Produits de la commande " + cmd1.getId() + " ===");
            produitService.afficherProduitsParCommande(cmd1);

            System.out.println("\n=== Produits de la commande " + cmd2.getId() + " ===");
            produitService.afficherProduitsParCommande(cmd2);

            // d. Produits avec prix > 100 DH (requête nommée)
            System.out.println("\n=== Produits avec prix > 100 DH ===");
            List<Produit> produitsChers = produitService.getProduitsPrixSuperieurA100();
            for (Produit p : produitsChers) {
                System.out.println(p.getReference() + " - " + p.getPrix() + " DH");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}