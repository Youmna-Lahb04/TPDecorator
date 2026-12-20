package ma.ensaa;

public class ChiffrementDecorator extends MonDecorator {

    Chiffreur chiffreur;
    public ChiffrementDecorator(Chiffreur chiffreur,Notification notification) {
        super(notification);
        this.chiffreur = chiffreur;
    }
    @Override
    public boolean envoyer(String message, String destinataire) {
        String mssgChiffre=chiffreur.chiffrer(message);

        return notification.envoyer(mssgChiffre,destinataire);
    }
    @Override
    public String getCanal() {
        return notification.getCanal();
    }
}
