
import ma.projet.beans.*;
import ma.projet.service.*;
import ma.projet.util.HibernateUtil;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

public class TestApplication {

    public static void main(String[] args) {
        try {
            System.out.println("=== DÉMARRAGE DE L'APPLICATION GESTION ÉTAT CIVIL ===");

            // Services
            HommeService hommeService = new HommeService();
            FemmeService femmeService = new FemmeService();
            MariageService mariageService = new MariageService();

            // Format de date
            SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");

            // 1. Création de 5 hommes
            System.out.println("\n=== CRÉATION DES HOMMES ===");
            Homme h1 = new Homme("SAFI", "SAID", "0612345678", "Casablanca", sdf.parse("15/05/1960"));
            Homme h2 = new Homme("ALAOUI", "MOHAMED", "0623456789", "Rabat", sdf.parse("20/08/1970"));
            Homme h3 = new Homme("BENALI", "AHMED", "0634567890", "Marrakech", sdf.parse("10/12/1965"));
            Homme h4 = new Homme("CHAFIK", "KARIM", "0645678901", "Fès", sdf.parse("05/03/1975"));
            Homme h5 = new Homme("RAMI", "HASSAN", "0656789012", "Tanger", sdf.parse("25/07/1980"));

            hommeService.create(h1);
            hommeService.create(h2);
            hommeService.create(h3);
            hommeService.create(h4);
            hommeService.create(h5);
            System.out.println("5 hommes créés avec succès!");

            // 2. Création de 10 femmes
            System.out.println("\n=== CRÉATION DES FEMMES ===");
            Femme f1 = new Femme("SALIMA", "RAMI", "0667890123", "Casablanca", sdf.parse("10/06/1965"));
            Femme f2 = new Femme("AMAL", "ALI", "0678901234", "Rabat", sdf.parse("15/09/1970"));
            Femme f3 = new Femme("WAFA", "ALAOUI", "0689012345", "Marrakech", sdf.parse("20/11/1975"));
            Femme f4 = new Femme("KARIMA", "ALAMI", "0690123456", "Fès", sdf.parse("05/01/1968"));
            Femme f5 = new Femme("FATIMA", "BENNANI", "0601234567", "Tanger", sdf.parse("12/04/1972"));
            Femme f6 = new Femme("NADIA", "CHERKAOUI", "0612345670", "Casablanca", sdf.parse("18/07/1978"));
            Femme f7 = new Femme("SOUAD", "DAHBI", "0623456701", "Rabat", sdf.parse("22/10/1980"));
            Femme f8 = new Femme("LATIFA", "ELAMI", "0634567012", "Marrakech", sdf.parse("30/03/1963"));
            Femme f9 = new Femme("HIND", "FAHMI", "0645670123", "Fès", sdf.parse("08/12/1976"));
            Femme f10 = new Femme("ZINEB", "GHARBI", "0656701234", "Tanger", sdf.parse("14/02/1982"));

            femmeService.create(f1);
            femmeService.create(f2);
            femmeService.create(f3);
            femmeService.create(f4);
            femmeService.create(f5);
            femmeService.create(f6);
            femmeService.create(f7);
            femmeService.create(f8);
            femmeService.create(f9);
            femmeService.create(f10);
            System.out.println("10 femmes créées avec succès!");

            // 3. Création des mariages
            System.out.println("\n=== CRÉATION DES MARIAGES ===");
            // Mariages pour SAFI SAID (4 femmes)
            Mariage m1 = new Mariage(sdf.parse("03/09/1989"), sdf.parse("03/09/1990"), 0, h1, f4);
            Mariage m2 = new Mariage(sdf.parse("03/09/1990"), null, 4, h1, f1);
            Mariage m3 = new Mariage(sdf.parse("03/09/1995"), null, 2, h1, f2);
            Mariage m4 = new Mariage(sdf.parse("04/11/2000"), null, 3, h1, f3);

            // Mariages pour ALAOUI MOHAMED (3 femmes)
            Mariage m5 = new Mariage(sdf.parse("01/01/1995"), null, 2, h2, f5);
            Mariage m6 = new Mariage(sdf.parse("01/01/2000"), null, 1, h2, f6);
            Mariage m7 = new Mariage(sdf.parse("01/01/2005"), sdf.parse("01/01/2010"), 0, h2, f7);

            // Mariages pour BENALI AHMED (2 femmes)
            Mariage m8 = new Mariage(sdf.parse("15/06/1998"), null, 3, h3, f8);
            Mariage m9 = new Mariage(sdf.parse("15/06/2005"), null, 2, h3, f9);

            // Mariage pour CHAFIK KARIM (1 femme)
            Mariage m10 = new Mariage(sdf.parse("20/08/2002"), null, 1, h4, f10);

            mariageService.create(m1);
            mariageService.create(m2);
            mariageService.create(m3);
            mariageService.create(m4);
            mariageService.create(m5);
            mariageService.create(m6);
            mariageService.create(m7);
            mariageService.create(m8);
            mariageService.create(m9);
            mariageService.create(m10);
            System.out.println("10 mariages créés avec succès!");

            // 4. TESTS DES FONCTIONNALITÉS

            // a. Afficher la liste des femmes
            System.out.println("\n=== LISTE DES FEMMES ===");
            List<Femme> femmes = femmeService.findAll();
            for (Femme f : femmes) {
                System.out.println(f.getNom() + " " + f.getPrenom() + " - " + sdf.format(f.getDateNaissance()));
            }

            // b. Afficher la femme la plus âgée
            System.out.println("\n=== FEMME LA PLUS ÂGÉE ===");
            Femme femmeAgee = femmeService.getFemmeLaPlusAgee();
            System.out.println(femmeAgee.getNom() + " " + femmeAgee.getPrenom() +
                    " - Née le: " + sdf.format(femmeAgee.getDateNaissance()));

            // c. Afficher les épouses d'un homme donné
            System.out.println("\n=== ÉPOUSES DE " + h1.getNom() + " " + h1.getPrenom() + " (1990-2000) ===");
            List<Femme> epouses = hommeService.getEpousesEntreDates(h1, sdf.parse("01/01/1990"), sdf.parse("31/12/2000"));
            for (Femme epouse : epouses) {
                System.out.println(epouse.getNom() + " " + epouse.getPrenom());
            }

            // d. Afficher le nombre d'enfants d'une femme entre deux dates
            System.out.println("\n=== NOMBRE D'ENFANTS DE " + f1.getNom() + " " + f1.getPrenom() + " (1990-2000) ===");
            int nbrEnfants = femmeService.getNombreEnfantsEntreDates(f1, sdf.parse("01/01/1990"), sdf.parse("31/12/2000"));
            System.out.println("Nombre d'enfants: " + nbrEnfants);

            // e. Afficher les femmes mariées deux fois ou plus
            System.out.println("\n=== FEMMES MARIÉES AU MOINS DEUX FOIS ===");
            List<Femme> femmesMultiMaries = femmeService.getFemmesMarieesAuMoinsDeuxFois();
            for (Femme f : femmesMultiMaries) {
                System.out.println(f.getNom() + " " + f.getPrenom() + " - " + f.getMariages().size() + " mariages");
            }

            // f. Afficher les hommes mariés à quatre femmes entre deux dates
            System.out.println("\n=== HOMMES MARIÉS À 4 FEMMES (1985-2005) ===");
            List<Homme> hommesQuatreFemmes = hommeService.getHommesMariesQuatreFemmesEntreDates(
                    sdf.parse("01/01/1985"), sdf.parse("31/12/2005"));
            for (Homme h : hommesQuatreFemmes) {
                System.out.println(h.getNom() + " " + h.getPrenom());
            }

            // g. Afficher les mariages d'un homme avec tous les détails
            System.out.println("\n=== DÉTAILS DES MARIAGES DE " + h1.getNom() + " " + h1.getPrenom() + " ===");
            hommeService.afficherMariagesHomme(h1);

            System.out.println("\n=== TOUS LES TESTS ONT ÉTÉ EXÉCUTÉS AVEC SUCCÈS! ===");

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            HibernateUtil.shutdown();
        }
    }
}