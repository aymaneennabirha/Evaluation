package ma.projet.service;

import ma.projet.beans.Mariage;
import ma.projet.dao.IDao;
import ma.projet.beans.Homme;
import ma.projet.beans.Femme;
import ma.projet.util.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.query.Query;
import javax.persistence.criteria.*;
import java.util.Date;
import java.util.List;

public class HommeService implements IDao<Homme> {

    @Override
    public boolean create(Homme o) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        session.beginTransaction();
        session.save(o);
        session.getTransaction().commit();
        session.close();
        return true;
    }

    @Override
    public boolean update(Homme o) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        session.beginTransaction();
        session.update(o);
        session.getTransaction().commit();
        session.close();
        return true;
    }

    @Override
    public boolean delete(Homme o) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        session.beginTransaction();
        session.delete(o);
        session.getTransaction().commit();
        session.close();
        return true;
    }

    @Override
    public Homme findById(int id) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Homme homme = session.get(Homme.class, id);
        session.close();
        return homme;
    }

    @Override
    public List<Homme> findAll() {
        Session session = HibernateUtil.getSessionFactory().openSession();
        List<Homme> hommes = session.createQuery("FROM Homme", Homme.class).list();
        session.close();
        return hommes;
    }

    // Afficher les épouses d'un homme entre deux dates
    public List<Femme> getEpousesEntreDates(Homme homme, Date dateDebut, Date dateFin) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Query<Femme> query = session.createQuery(
                "SELECT m.femme FROM Mariage m WHERE m.homme = :homme " +
                        "AND m.dateDebut BETWEEN :dateDebut AND :dateFin", Femme.class);
        query.setParameter("homme", homme);
        query.setParameter("dateDebut", dateDebut);
        query.setParameter("dateFin", dateFin);
        List<Femme> epouses = query.list();
        session.close();
        return epouses;
    }

    // Afficher les mariages d'un homme avec détails
    public void afficherMariagesHomme(Homme homme) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Query<Object[]> query = session.createQuery(
                "SELECT m.femme, m.dateDebut, m.dateFin, m.nbrEnfant " +
                        "FROM Mariage m WHERE m.homme = :homme " +
                        "ORDER BY m.dateDebut", Object[].class);
        query.setParameter("homme", homme);
        List<Object[]> mariages = query.list();
        session.close();

        System.out.println("Nom : " + homme.getNom() + " " + homme.getPrenom());
        System.out.println("Mariages En Cours :");

        int countEnCours = 1;
        int countEchoues = 1;

        for (Object[] row : mariages) {
            Femme femme = (Femme) row[0];
            Date dateDebut = (Date) row[1];
            Date dateFin = (Date) row[2];
            int nbrEnfants = (int) row[3];

            if (dateFin == null) { // Mariage en cours
                System.out.printf("%d. Femme : %s %s   Date Début : %td/%<tm/%<tY    Nbr Enfants : %d%n",
                        countEnCours++, femme.getNom(), femme.getPrenom(), dateDebut, nbrEnfants);
            }
        }

        System.out.println("\nMariages échoués :");
        for (Object[] row : mariages) {
            Femme femme = (Femme) row[0];
            Date dateDebut = (Date) row[1];
            Date dateFin = (Date) row[2];
            int nbrEnfants = (int) row[3];

            if (dateFin != null) { // Mariage terminé
                System.out.printf("%d. Femme : %s %s  Date Début : %td/%<tm/%<tY    %n",
                        countEchoues++, femme.getNom(), femme.getPrenom(), dateDebut);
                System.out.printf("Date Fin : %td/%<tm/%<tY    Nbr Enfants : %d%n",
                        dateFin, nbrEnfants);
            }
        }
    }

    // API Criteria : Hommes mariés à 4 femmes entre deux dates
    public List<Homme> getHommesMariesQuatreFemmesEntreDates(Date dateDebut, Date dateFin) {
        Session session = HibernateUtil.getSessionFactory().openSession();

        CriteriaBuilder cb = session.getCriteriaBuilder();
        CriteriaQuery<Homme> cq = cb.createQuery(Homme.class);
        Root<Mariage> mariage = cq.from(Mariage.class);

        // Joindre avec Homme
        Join<Mariage, Homme> homme = mariage.join("homme");

        // Conditions
        Predicate dateCondition = cb.between(mariage.get("dateDebut"), dateDebut, dateFin);

        cq.select(homme)
                .where(dateCondition)
                .groupBy(homme)
                .having(cb.ge(cb.countDistinct(mariage.get("femme")), 4));

        Query<Homme> query = session.createQuery(cq);
        List<Homme> hommes = query.list();
        session.close();

        return hommes;
    }
}