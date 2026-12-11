public class typeDeDemande {

    private int id;
    private String nom;
    private String description;

    public typeDeDemande(int id, String nom, String description) {
        this.id = id;
        this.nom = nom;
        this.description = description;
    }

    // Getters
    public int getId() {
        return id;
    }

    public String getNom() {
        return nom;
    }

    public String getDescription() {
        return description;
    }

    // Setters
    public void setNom(String nom) {
        this.nom = nom;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    // Afficher le type de demande
    public void afficherTypeDemande() {
        System.out.println("ID : " + id);
        System.out.println("Nom : " + nom);
        System.out.println("Description : " + description);
    }

    @Override
    public String toString() {
        return nom + " : " + description;
    }
    
}
