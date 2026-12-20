package ma.ensaa;

public class EmailNotification implements Notification {
    @Override
    public boolean envoyer(String message, String destinataire) {
        double valeur = Math.random();
        if(valeur < 0.05) {
            System.out.println("[EMAIL] Erreur: Serveur SMTP indisponible ");
            return false;
        }
        else {
            System.out.println("Message : " + message + " destinataire : " + destinataire);
            return true;
        }


    }

    @Override
    public String getCanal() {
        return "EMAIL";
    }

}
