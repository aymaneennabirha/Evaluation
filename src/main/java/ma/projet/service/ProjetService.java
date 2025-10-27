package ma.projet.service;

import ma.projet.dao.IDao;
import ma.projet.classes.Projet;
import ma.projet.classes.Tache;
import ma.projet.util.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.query.Query;
import java.util.List;

public class ProjetService implements IDao<Projet> {

    @Override
    public boolean create(Projet o) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        session.beginTransaction();
        session.save(o);
        session.getTransaction().commit();
        session.close();
        return true;
    }

    @Override
    public boolean update(Projet o) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        session.beginTransaction();
        session.update(o);
        session.getTransaction().commit();
        session.close();
        return true;
    }

    @Override
    public boolean delete(Projet o) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        session.beginTransaction();
        session.delete(o);
        session.getTransaction().commit();
        session.close();
        return true;
    }

    @Override
    public Projet findById(int id) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Projet projet = session.get(Projet.class, id);
        session.close();
        return projet;
    }

    @Override
    public List<Projet> findAll() {
        Session session = HibernateUtil.getSessionFactory().openSession();
        List<Projet> projets = session.createQuery("FROM Projet", Projet.class).list();
        session.close();
        return projets;
    }

    // Afficher la liste des tâches planifiées pour un projet
    public List<Tache> getTachesPlanifieesPourProjet(Projet projet) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Query<Tache> query = session.createQuery(
                "FROM Tache t WHERE t.projet = :projet", Tache.class);
        query.setParameter("projet", projet);
        List<Tache> taches = query.list();
        session.close();
        return taches;
    }

    // Afficher la liste des tâches réalisées avec les dates réelles
    public void afficherTachesRealiseesAvecDatesReelles(Projet projet) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Query<Object[]> query = session.createQuery(
                "SELECT t.id, t.nom, et.dateDebutReelle, et.dateFinReelle " +
                        "FROM EmployeTache et " +
                        "JOIN et.tache t " +
                        "WHERE t.projet = :projet " +
                        "ORDER BY t.id", Object[].class);
        query.setParameter("projet", projet);
        List<Object[]> result = query.list();
        session.close();

        // Affichage formaté selon l'exemple demandé
        System.out.println("Projet : " + projet.getId() + "\tNom : " + projet.getNom() +
                "\tDate début : " + projet.getDateDebut());
        System.out.println("Liste des tâches:");
        System.out.println("Num Nom\t\t\tDate Début Réelle\tDate Fin Réelle");
        for (Object[] row : result) {
            int id = (int) row[0];
            String nom = (String) row[1];
            java.util.Date dateDebut = (java.util.Date) row[2];
            java.util.Date dateFin = (java.util.Date) row[3];

            System.out.printf("%-3d %-15s %-15s %-15s%n",
                    id, nom,
                    new java.text.SimpleDateFormat("dd/MM/yyyy").format(dateDebut),
                    new java.text.SimpleDateFormat("dd/MM/yyyy").format(dateFin));
        }
    }
}