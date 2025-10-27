package ma.projet.service;

import ma.projet.dao.IDao;
import ma.projet.classes.Produit;
import ma.projet.classes.Categorie;
import ma.projet.classes.Commande;
import ma.projet.util.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.query.Query;
import java.util.Date;
import java.util.List;

public class ProduitService implements IDao<Produit> {

    @Override
    public boolean create(Produit o) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        session.beginTransaction();
        session.save(o);
        session.getTransaction().commit();
        session.close();
        return true;
    }

    @Override
    public boolean update(Produit o) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        session.beginTransaction();
        session.update(o);
        session.getTransaction().commit();
        session.close();
        return true;
    }

    @Override
    public boolean delete(Produit o) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        session.beginTransaction();
        session.delete(o);
        session.getTransaction().commit();
        session.close();
        return true;
    }

    @Override
    public Produit findById(int id) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Produit produit = session.get(Produit.class, id);
        session.close();
        return produit;
    }

    @Override
    public List<Produit> findAll() {
        Session session = HibernateUtil.getSessionFactory().openSession();
        List<Produit> produits = session.createQuery("FROM Produit", Produit.class).list();
        session.close();
        return produits;
    }

    // Méthode pour afficher la liste des produits par catégorie
    public List<Produit> getProduitsByCategorie(Categorie categorie) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Query<Produit> query = session.createQuery("FROM Produit p WHERE p.categorie = :categorie", Produit.class);
        query.setParameter("categorie", categorie);
        List<Produit> produits = query.list();
        session.close();
        return produits;
    }

    // Méthode pour afficher les produits commandés entre deux dates
    public List<Object[]> getProduitsCommandesBetweenDates(Date dateDebut, Date dateFin) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Query<Object[]> query = session.createQuery(
                "SELECT p.reference, p.prix, SUM(lc.quantite) " +
                        "FROM LigneCommande lc " +
                        "JOIN lc.commande c " +
                        "JOIN lc.produit p " +
                        "WHERE c.date BETWEEN :dateDebut AND :dateFin " +
                        "GROUP BY p.id, p.reference, p.prix", Object[].class);
        query.setParameter("dateDebut", dateDebut);
        query.setParameter("dateFin", dateFin);
        List<Object[]> result = query.list();
        session.close();
        return result;
    }

    // Méthode pour afficher les produits commandés dans une commande donnée
    public void afficherProduitsParCommande(Commande commande) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Query<Object[]> query = session.createQuery(
                "SELECT p.reference, p.prix, lc.quantite " +
                        "FROM LigneCommande lc " +
                        "JOIN lc.produit p " +
                        "WHERE lc.commande = :commande", Object[].class);
        query.setParameter("commande", commande);
        List<Object[]> result = query.list();
        session.close();

        // Affichage formaté
        System.out.println("Commande : " + commande.getId() + "\tDate : " + commande.getDate());
        System.out.println("Liste des produits :");
        System.out.println("Référence\tPrix\tQuantité");
        for (Object[] row : result) {
            String reference = (String) row[0];
            float prix = (float) row[1];
            int quantite = (int) row[2];
            System.out.println(reference + "\t\t" + prix + " DH\t" + quantite);
        }
    }

    // Méthode pour afficher les produits dont le prix est supérieur à 100 DH (requête nommée)
    public List<Produit> getProduitsPrixSuperieurA100() {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Query<Produit> query = session.createNamedQuery("Produit.findByPrixGreaterThan", Produit.class);
        query.setParameter("prix", 100.0f);
        List<Produit> produits = query.list();
        session.close();
        return produits;
    }
}