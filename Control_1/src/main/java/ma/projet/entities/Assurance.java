package ma.projet.entities;


import javax.persistence.*;
import java.util.List;

@Entity
@Table(name = "assurance")
public class Assurance {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)

    private Long id;
    private String type;
    private String nom;
    private String prenom;
    private String telephone;


    @OneToMany(mappedBy = "assurance" , fetch = FetchType.EAGER)
    private List<Contrat> contrat ;



    public Assurance(String type, String nom, String prenom, String telephone) {
        this.type = type;
        this.nom = nom;
        this.prenom = prenom;
        this.telephone = telephone;
    }

    public Assurance() {

    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public String getPrenom() {
        return prenom;
    }

    public void setPrenom(String prenom) {
        this.prenom = prenom;
    }

    public String getTelephone() {
        return telephone;
    }

    public void setTelephone(String telephone) {
        this.telephone = telephone;
    }

    public List<Contrat> getContrat() {
        return contrat;
    }

    public void setContrat(List<Contrat> contrat) {
        this.contrat = contrat;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }
}
