import java.util.ArrayList;

public class gestiondemandes {
    private ArrayList<Demande> demandes;

    public gestiondemandes() {
        demandes = new ArrayList<>();
    }
    
    
    public void ajouterDemande(Demande d) {
        demandes.add(d);
    }

    public Demande rechercherDemande(int id) {
        for (Demande d : demandes) {
            if (d.getId() == id) {
                return d;
            }
        }
        return null;
    }

    public boolean supprimerDemande(int id) {
        Demande d = rechercherDemande(id);

        if (d != null) {
            demandes.remove(d);
            return true;
        }
        return false;
    }
    public boolean modifierStatut(int id, StatutDemande statut) {
        Demande d = rechercherDemande(id);

        if (d != null) {
            d.setStatutDemande(statut);
            return true;
        }
        return false;
    }
}