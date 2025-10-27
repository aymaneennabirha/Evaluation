package ma.projet.service;

import ma.projet.dao.IDao;
import ma.projet.classes.Employe;
import ma.projet.classes.Tache;
import ma.projet.classes.Projet;
import ma.projet.util.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.query.Query;
import java.util.List;

public class EmployeService implements IDao<Employe> {

    @Override
    public boolean create(Employe o) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        session.beginTransaction();
        session.save(o);
        session.getTransaction().commit();
        session.close();
        return true;
    }

    @Override
    public boolean update(Employe o) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        session.beginTransaction();
        session.update(o);
        session.getTransaction().commit();
        session.close();
        return true;
    }

    @Override
    public boolean delete(Employe o) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        session.beginTransaction();
        session.delete(o);
        session.getTransaction().commit();
        session.close();
        return true;
    }

    @Override
    public Employe findById(int id) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Employe employe = session.get(Employe.class, id);
        session.close();
        return employe;
    }

    @Override
    public List<Employe> findAll() {
        Session session = HibernateUtil.getSessionFactory().openSession();
        List<Employe> employes = session.createQuery("FROM Employe", Employe.class).list();
        session.close();
        return employes;
    }

    // Afficher la liste des tâches réalisées par un employé
    public List<Object[]> getTachesRealiseesParEmploye(Employe employe) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Query<Object[]> query = session.createQuery(
                "SELECT t.nom, et.dateDebutReelle, et.dateFinReelle " +
                        "FROM EmployeTache et " +
                        "JOIN et.tache t " +
                        "WHERE et.employe = :employe", Object[].class);
        query.setParameter("employe", employe);
        List<Object[]> result = query.list();
        session.close();
        return result;
    }

    // Afficher la liste des projets gérés par un employé
    public List<Projet> getProjetsGeresParEmploye(Employe employe) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Query<Projet> query = session.createQuery(
                "FROM Projet p WHERE p.chefProjet = :employe", Projet.class);
        query.setParameter("employe", employe);
        List<Projet> projets = query.list();
        session.close();
        return projets;
    }
}