
import java.time.LocalDate; //enregistrer la date de création de la demande
import java.util.ArrayList;

public class Demande {

    private int id;
    private String titre;
    private String description;
    private LocalDate dateCreation;
    private StatutDemande statut;
    private Etudiant etudiant;
    private typeDeDemande typeDemande;

    private ArrayList<MiseAJour> historique;

    
    public Demande(int id, String titre, String description,
                   Etudiant etudiant, typeDeDemande typeDemande) {

        this.id = id;
        this.titre = titre;
        this.description = description;
        this.etudiant = etudiant;
        this.typeDemande = typeDemande;

        this.dateCreation = LocalDate.now();
        this.statut = new StatutDemande(1, "En attente");

        this.historique = new ArrayList<>();
    }

    public int getId() {
        return id;
    }

    public String getTitre() {
        return titre;
    }

    public String getDescription() {
        return description;
    }

    public LocalDate getDateCreation() {
        return dateCreation;
    }

    public StatutDemande getStatut() {
        return statut;
    }

    public Etudiant getEtudiant() {
        return etudiant;
    }

    public typeDeDemande getTypeDemande() {
        return typeDemande;
    }

    public ArrayList<MiseAJour> getHistorique() {
        return historique;
    }

    public void ajouterMiseAJour(MiseAJour m) {
        historique.add(m);
    }

    public void changerStatut(StatutDemande nouveauStatut) {
        this.statut = nouveauStatut;
    }

    public void afficherHistorique() {
        for (MiseAJour m : historique) {
            m.afficherMiseAJour();
        }
    }

    public void afficherDemande() {
        System.out.println("===== Informations de la demande =====");
        System.out.println("ID : " + id);
        System.out.println("Titre : " + titre);
        System.out.println("Description : " + description);
        System.out.println("Date de création : " + dateCreation);
        System.out.println("Statut : " + statut.getLibelle());
        System.out.println("Etudiant : " + etudiant.getNom());
        System.out.println("Type : " + typeDemande.getNom());
    }
}
