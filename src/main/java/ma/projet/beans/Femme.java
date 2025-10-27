package ma.projet.beans;

import javax.persistence.*;
import java.util.List;

@Entity
@Table(name = "Femme")
@NamedQuery(name = "Femme.findFemmesMarieesAuMoinsDeuxFois",
        query = "SELECT f FROM Femme f WHERE SIZE(f.mariages) >= 2")
public class Femme extends Personne {

    @OneToMany(mappedBy = "femme")
    private List<Mariage> mariages;

    public Femme() {}

    public Femme(String nom, String prenom, String telephone, String adresse, java.util.Date dateNaissance) {
        super(nom, prenom, telephone, adresse, dateNaissance);
    }

    public List<Mariage> getMariages() { return mariages; }
    public void setMariages(List<Mariage> mariages) { this.mariages = mariages; }
}