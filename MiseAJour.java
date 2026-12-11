import java.time.LocalDateTime;

public class MiseAJour {

    private int id;
    private String contenu;
    private LocalDateTime dateMiseAJour;
    private StatutDemande ancienStatut;
    private StatutDemande nouveauStatut;
    private Administrateur administrateur;

    public MiseAJour(int id, String contenu, StatutDemande ancienStatut, StatutDemande nouveauStatut, Administrateur administrateur) {
        this.id = id;
        this.contenu = contenu;
        this.ancienStatut = ancienStatut;
        this.nouveauStatut = nouveauStatut;
        this.administrateur = administrateur;
        this.dateMiseAJour = LocalDateTime.now();
    }

    public int getId() {
        return id;
    }

    public String getContenu() {
        return contenu;
    }

    public LocalDateTime getDateMiseAJour() {
        return dateMiseAJour;
    }

    public StatutDemande getAncienStatut() {
        return ancienStatut;
    }

    public StatutDemande getNouveauStatut() {
        return nouveauStatut;
    }

    public Administrateur getAdministrateur() {
        return administrateur;
    }

    public void afficherMiseAJour() {
        System.out.println("ID : " + id);
        System.out.println("Contenu : " + contenu);
        System.out.println("Date : " + dateMiseAJour);
        System.out.println("Ancien statut : " + ancienStatut.getLibelle());
        System.out.println("Nouveau statut : " + nouveauStatut.getLibelle());
        System.out.println("Administrateur : " + administrateur.getNom());
    }
}

