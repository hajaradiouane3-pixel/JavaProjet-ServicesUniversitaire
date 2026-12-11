public class Administrateur extends Utilisateur {
    private String matricule;
    private String service;

    public Administrateur(int id, String nom, String prenom, String email, String motDePasse, String matricule, String service){
        super(id, nom, prenom, email, motDePasse);
        this.matricule = matricule;
        this.service = service;
    }

    public String getMatricule(){
        return matricule;
    }
    public String getService(){
        return service;
    }

    public void setMatricule(String matricule){
        this.matricule = matricule;
    }
    public void setService(String service){
        this.service = service;
    }

    @Override
    public void afficherInformations() {
        System.out.println("Nom : " + getNom());
        System.out.println("Prénom : " + getPrenom());
        System.out.println("Email : " + getEmail());
        System.out.println("Matricule : " + matricule);
        System.out.println("Service : " + service);
    }

    @Override
    public void seConnecter() {
        System.out.println("L'administrateur " + getNom() + " est connecté.");
    }
    
    public void traiterDemande() {
        System.out.println("Traitement de la demande.");
    }
    public void modifierStatut() {
        System.out.println("Modification du statut de la demande.");
    }
    public void ajouterMiseAJour() {
        System.out.println("Ajout d'une mise à jour.");
    }

}
