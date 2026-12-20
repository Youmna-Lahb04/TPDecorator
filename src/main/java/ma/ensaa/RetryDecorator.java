package ma.ensaa;

public class RetryDecorator extends MonDecorator{
    private int tentatives;
    public RetryDecorator(Notification notification) {
        super(notification);
        this.tentatives = 5;
    }
    @Override
    public boolean envoyer(String message, String destinataire) {
        System.out.println("Max des tentatives"+tentatives);
        for(int i=1;i<=tentatives;i++){
            System.out.println("tentative numeoro: " + i);
            boolean resultat= notification.envoyer(message,destinataire);
            if(resultat==true){
                System.out.println("Message success");
                return true;
            }
        }
        System.out.println("Message echec final");
        return false;
    }
    @Override
    public String getCanal() {
        return notification.getCanal();
    }
}
