package ma.ensaa;

public abstract class MonDecorator implements Notification {
     protected Notification notification;
     public MonDecorator(Notification notification){
         this.notification = notification;
     }
}
