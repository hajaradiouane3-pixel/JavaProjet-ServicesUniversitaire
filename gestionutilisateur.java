import java.util.ArrayList;

public class gestionutilisateur {

    private ArrayList<Utilisateur> utilisateurs;

    public gestionutilisateur() {
        utilisateurs = new ArrayList<>();
    }
    public void ajouterUtilisateur(Utilisateur u) {
        utilisateurs.add(u);
    }

    public boolean supprimerUtilisateur(int id) {
        for (Utilisateur u : utilisateurs) {
            if (u.getId() == id) {
                utilisateurs.remove(u);
                return true;
            }
        }
        return false;
    }

    public Utilisateur rechercherUtilisateur(int id) {
        for (Utilisateur u : utilisateurs) {
            if (u.getId() == id) {
                return u;
            }
        }
        return null;
    }

    public void afficherUtilisateurs() {
        for (Utilisateur u : utilisateurs) {
            u.afficherInformations();
        }
    }
}