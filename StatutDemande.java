public class StatutDemande {

    private int code;
    private String libelle;
    
    public StatutDemande(int code, String libelle) {
        this.code = code;
        this.libelle = libelle;
    }
    public int getCode() {
        return code;
    }
    public void setCode(int code) {
        this.code = code;
    }
    public String getLibelle() {
        return libelle;
    }
    public void setLibelle(String libelle) {
        this.libelle = libelle;
    }

    // Afficher le statut
    public void afficherStatut() {
        System.out.println("Code : " + code);
        System.out.println("Statut : " + libelle);
    }

    @Override
    public String toString() {
        return libelle;
    }
}
