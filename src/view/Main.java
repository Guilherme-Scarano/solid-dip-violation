package view;

import model.*;

public class Main {

    public static void main(String[] args) {

          Notifier notifier = new EmailSender();
        //Notifier notifier = new SMSSender();
        //Notifier notifier = new WhatsAppSender();

        NotificationService notificationService = new NotificationService(notifier);

        notificationService.notifyUser("Seu código de acesso é @eac82");
    }
}
