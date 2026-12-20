package ma.ensaa;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Notification notification = new EmailNotification();
        Chiffreur monChiffreur = new Base64Chiffreur();
        notification = new ChiffrementDecorator(monChiffreur, notification);
        notification = new RetryDecorator(notification);
        notification.envoyer(
                "Mon message envoyer",
                "youmnalahbichi@gmail.com.com"
        );
    }
}