public class Etudiant extends Utilisateur{
	private int numeroEtudiant;
	private String filiere;
	private String niveau;
	
	public Etudiant  (int id, String nom, String prenom,String email, String motDePasse, int numeroEtudiant, String filiere, String niveau) {
		super(id,nom,prenom,email,motDePasse);
		this.numeroEtudiant=numeroEtudiant;
        this.filiere=filiere;
        this.niveau=niveau;
	}
	public int getNumeroEtudiant() {
		return numeroEtudiant;
	}
	public void setNumeroEtudiant(int numeroEtudiant) {
		this.numeroEtudiant =numeroEtudiant;
	}
	public String getFiliere() {
		return filiere;
	}
	public void setFiliere(String filiere) {
		this.filiere = filiere;
	}
    public String getNiveau() {
		return niveau;
	}
	public void setNiveau(String niveau) {
		this.niveau= niveau;
    }

    public void envoyerDemande() {
	    System.out.println("L'étudiant " + getNom() + " envoie une demande.");
	} 
	public void consulterDemandes() {
	    System.out.println("Consultation des demandes de l'étudiant.");
	}
	
	public void consulterNotifications() {
	    System.out.println("Consultation des notifications.");
	}
	@Override
	public void afficherInformations() {
	    System.out.println("Étudiant : " + getNom() + " " + getPrenom());
	    System.out.println("Filière : " + filiere);
	    System.out.println("Niveau : " + niveau);
	}

    @Override
    public void seConnecter() {
        System.out.println("L'administrateur " + getNom() + " est connecté.");
    }
}