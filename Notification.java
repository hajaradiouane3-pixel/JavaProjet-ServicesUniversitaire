
import java.time.LocalDateTime;

public class Notification {

    private int id;
    private String message;
    private LocalDateTime dateEnvoi;
    private boolean estLue;

    private Etudiant etudiant;

    public Notification(int id, String message, Etudiant etudiant) {
        this.id = id;
        this.message = message;
        this.etudiant = etudiant;
        this.dateEnvoi = LocalDateTime.now();
        this.estLue = false;
    }

    public int getId() {
        return id;
    }

    public String getMessage() {
        return message;
    }

    public LocalDateTime getDateEnvoi() {
        return dateEnvoi;
    }

    public boolean isEstLue() {
        return estLue;
    }

    public Etudiant getEtudiant() {
        return etudiant;
    }

    public void marquerCommeLue() {
        estLue = true;
    }

    public void afficherNotification() {
        System.out.println("===== Notification =====");
        System.out.println("ID : " + id);
        System.out.println("Message : " + message);
        System.out.println("Date d'envoi : " + dateEnvoi);
        System.out.println("Etudiant : " + etudiant.getNom());

        if (estLue) {
            System.out.println("Etat : Lue");
        } else {
            System.out.println("Etat : Non lue");
        }
    }
}

