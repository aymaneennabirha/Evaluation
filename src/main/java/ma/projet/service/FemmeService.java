package ma.projet.service;

import ma.projet.dao.IDao;
import ma.projet.beans.Femme;
import ma.projet.util.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.query.Query;
import java.util.Date;
import java.util.List;

public class FemmeService implements IDao<Femme> {

    @Override
    public boolean create(Femme o) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        session.beginTransaction();
        session.save(o);
        session.getTransaction().commit();
        session.close();
        return true;
    }

    @Override
    public boolean update(Femme o) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        session.beginTransaction();
        session.update(o);
        session.getTransaction().commit();
        session.close();
        return true;
    }

    @Override
    public boolean delete(Femme o) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        session.beginTransaction();
        session.delete(o);
        session.getTransaction().commit();
        session.close();
        return true;
    }

    @Override
    public Femme findById(int id) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Femme femme = session.get(Femme.class, id);
        session.close();
        return femme;
    }

    @Override
    public List<Femme> findAll() {
        Session session = HibernateUtil.getSessionFactory().openSession();
        List<Femme> femmes = session.createQuery("FROM Femme", Femme.class).list();
        session.close();
        return femmes;
    }

    public int getNombreEnfantsEntreDates(Femme femme, Date dateDebut, Date dateFin) {
        Session session = HibernateUtil.getSessionFactory().openSession();

        // CORRECTION : Utiliser Long comme type de retour pour SUM
        Query<Long> query = session.createQuery(
                "SELECT SUM(m.nbrEnfant) FROM Mariage m WHERE m.femme = :femme AND m.dateDebut BETWEEN :dateDebut AND :dateFin",
                Long.class
        );
        query.setParameter("femme", femme);
        query.setParameter("dateDebut", dateDebut);
        query.setParameter("dateFin", dateFin);

        Long result = query.getSingleResult();
        session.close();

        return result != null ? result.intValue() : 0;
    }

    public List<Femme> getFemmesMarieesAuMoinsDeuxFois() {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Query<Femme> query = session.createNamedQuery("Femme.findFemmesMarieesAuMoinsDeuxFois", Femme.class);
        List<Femme> femmes = query.list();
        session.close();
        return femmes;
    }

    public Femme getFemmeLaPlusAgee() {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Query<Femme> query = session.createQuery(
                "FROM Femme f ORDER BY f.dateNaissance ASC", Femme.class);
        query.setMaxResults(1);
        Femme femme = query.getSingleResult();
        session.close();
        return femme;
    }
}