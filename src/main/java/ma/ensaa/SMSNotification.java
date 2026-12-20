package ma.ensaa;

public class SMSNotification implements Notification {
    @Override
    public boolean envoyer(String message, String destinataire) {
        double valeur = Math.random();
        if(valeur < 0.05) {
            System.out.println("[SMS] Erreur: Opérateur télécom inaccessible ");
            return false;
        }
        else {
            System.out.println("Message : " + message + " destinataire : " + destinataire);
            return true;
        }
    }

    @Override
    public String getCanal() {
        return "SMS";
    }
}
