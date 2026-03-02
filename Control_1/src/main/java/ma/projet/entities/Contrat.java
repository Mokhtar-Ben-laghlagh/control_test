package ma.projet.entities;


import javax.persistence.*;
import java.util.Date;

enum StatutContrat {
    ACTIF, INACTIF, SUSPENDU
}


@Entity
@Table(name = "contrat")
public class Contrat {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private Date dateDebut ;
    private Date dateFin ;


    @ManyToOne
    @JoinColumn(name = "client_id")
    private Client client;


    @ManyToOne
    @JoinColumn(name = "assurance_id")
    private Assurance assurance;

    @Enumerated(EnumType.STRING)
    private StatutContrat statut;


    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Contrat() {

    }

    public Contrat(Date dateDebut, Date dateFin, Client client, Assurance assurance, StatutContrat statut) {
        this.dateDebut = dateDebut;
        this.dateFin = dateFin;
        this.client = client;
        this.assurance = assurance;
        this.statut = statut;
    }

    public Date getDateDebut() {
        return dateDebut;
    }

    public void setDateDebut(Date dateDebut) {
        this.dateDebut = dateDebut;
    }

    public Date getDateFin() {
        return dateFin;
    }

    public void setDateFin(Date dateFin) {
        this.dateFin = dateFin;
    }

    public Client getClient() {
        return client;
    }

    public void setClient(Client client) {
        this.client = client;
    }

    public Assurance getAssurance() {
        return assurance;
    }

    public void setAssurance(Assurance assurance) {
        this.assurance = assurance;
    }

    public StatutContrat getStatut() {
        return statut;
    }

    public void setStatut(StatutContrat statut) {
        this.statut = statut;
    }
}
