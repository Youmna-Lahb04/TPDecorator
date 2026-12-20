package ma.ensaa;

public interface Notification {
    boolean envoyer(String message, String destinataire);
    String getCanal();
}
