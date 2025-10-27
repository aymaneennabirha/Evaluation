
import ma.projet.classes.*;
import ma.projet.service.*;
import ma.projet.util.HibernateUtil;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

public class TestApplication {

    public static void main(String[] args) {
        try {
            System.out.println("=== DÉMARRAGE DE L'APPLICATION GESTION DE PROJETS ===");

            // Services
            EmployeService employeService = new EmployeService();
            ProjetService projetService = new ProjetService();
            TacheService tacheService = new TacheService();
            EmployeTacheService employeTacheService = new EmployeTacheService();

            // Format de date
            SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");

            // 1. Création des employés
            System.out.println("\n=== CRÉATION DES EMPLOYÉS ===");
            Employe emp1 = new Employe("ALAOUI", "Ahmed", "0612345678");
            Employe emp2 = new Employe("BENALI", "Fatima", "0623456789");
            Employe emp3 = new Employe("CHAFIK", "Karim", "0634567890");
            employeService.create(emp1);
            employeService.create(emp2);
            employeService.create(emp3);
            System.out.println("Employés créés avec succès!");

            // 2. Création des projets
            System.out.println("\n=== CRÉATION DES PROJETS ===");
            Projet proj1 = new Projet("Gestion de stock", sdf.parse("14/01/2013"), sdf.parse("30/06/2013"), emp1);
            Projet proj2 = new Projet("Site E-commerce", sdf.parse("01/02/2013"), sdf.parse("31/07/2013"), emp2);
            projetService.create(proj1);
            projetService.create(proj2);
            System.out.println("Projets créés avec succès!");

            // 3. Création des tâches
            System.out.println("\n=== CRÉATION DES TÂCHES ===");
            Tache tache1 = new Tache("Analyse", sdf.parse("01/02/2013"), sdf.parse("28/02/2013"), 1500.0, proj1);
            Tache tache2 = new Tache("Conception", sdf.parse("01/03/2013"), sdf.parse("31/03/2013"), 2000.0, proj1);
            Tache tache3 = new Tache("Développement", sdf.parse("01/04/2013"), sdf.parse("30/04/2013"), 5000.0, proj1);
            Tache tache4 = new Tache("Design", sdf.parse("15/02/2013"), sdf.parse("15/03/2013"), 800.0, proj2);
            tacheService.create(tache1);
            tacheService.create(tache2);
            tacheService.create(tache3);
            tacheService.create(tache4);
            System.out.println("Tâches créées avec succès!");

            // 4. Création des affectations employé-tâche
            System.out.println("\n=== AFFECTATION DES TÂCHES AUX EMPLOYÉS ===");
            EmployeTache et1 = new EmployeTache(sdf.parse("10/02/2013"), sdf.parse("20/02/2013"), emp1, tache1);
            EmployeTache et2 = new EmployeTache(sdf.parse("10/03/2013"), sdf.parse("15/03/2013"), emp2, tache2);
            EmployeTache et3 = new EmployeTache(sdf.parse("10/04/2013"), sdf.parse("25/04/2013"), emp3, tache3);
            EmployeTache et4 = new EmployeTache(sdf.parse("20/02/2013"), sdf.parse("10/03/2013"), emp1, tache4);
            employeTacheService.create(et1);
            employeTacheService.create(et2);
            employeTacheService.create(et3);
            employeTacheService.create(et4);
            System.out.println("Affectations créées avec succès!");

            // 5. TEST DES FONCTIONNALITÉS

            // a. Tâches réalisées par un employé
            System.out.println("\n=== TÂCHES RÉALISÉES PAR L'EMPLOYÉ " + emp1.getNom() + " ===");
            List<Object[]> tachesEmp1 = employeService.getTachesRealiseesParEmploye(emp1);
            for (Object[] row : tachesEmp1) {
                System.out.println("Tâche: " + row[0] + ", Début: " + sdf.format(row[1]) + ", Fin: " + sdf.format(row[2]));
            }

            // b. Projets gérés par un employé
            System.out.println("\n=== PROJETS GÉRÉS PAR L'EMPLOYÉ " + emp1.getNom() + " ===");
            List<Projet> projetsEmp1 = employeService.getProjetsGeresParEmploye(emp1);
            for (Projet p : projetsEmp1) {
                System.out.println("Projet: " + p.getNom() + ", Date début: " + sdf.format(p.getDateDebut()));
            }

            // c. Tâches planifiées pour un projet
            System.out.println("\n=== TÂCHES PLANIFIÉES POUR LE PROJET " + proj1.getNom() + " ===");
            List<Tache> tachesPlanifiees = projetService.getTachesPlanifieesPourProjet(proj1);
            for (Tache t : tachesPlanifiees) {
                System.out.println("Tâche: " + t.getNom() + ", Prix: " + t.getPrix() + " DH");
            }

            // d. Tâches réalisées avec dates réelles (affichage formaté)
            System.out.println("\n=== TÂCHES RÉALISÉES AVEC DATES RÉELLES ===");
            projetService.afficherTachesRealiseesAvecDatesReelles(proj1);

            // e. Tâches avec prix > 1000 DH
            System.out.println("\n=== TÂCHES AVEC PRIX > 1000 DH ===");
            List<Tache> tachesCheres = tacheService.getTachesPrixSuperieurA1000();
            for (Tache t : tachesCheres) {
                System.out.println("Tâche: " + t.getNom() + ", Prix: " + t.getPrix() + " DH");
            }

            // f. Tâches réalisées entre deux dates
            System.out.println("\n=== TÂCHES RÉALISÉES ENTRE 01/03/2013 ET 31/03/2013 ===");
            List<Object[]> tachesEntreDates = tacheService.getTachesRealiseesEntreDates(
                    sdf.parse("01/03/2013"), sdf.parse("31/03/2013"));
            for (Object[] row : tachesEntreDates) {
                System.out.println("Tâche: " + row[0] + ", Début: " + sdf.format(row[1]) +
                        ", Fin: " + sdf.format(row[2]) + ", Prix: " + row[3] + " DH");
            }

            System.out.println("\n=== TOUS LES TESTS ONT ÉTÉ EXÉCUTÉS AVEC SUCCÈS! ===");

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            HibernateUtil.shutdown();
        }
    }
}