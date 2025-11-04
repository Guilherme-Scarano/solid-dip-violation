package model;

public class WhatsAppSender implements Notifier {

    @Override
    public void send(String message) {
        System.out.println(String.format("Nova mensagem no WhatsApp:\n%s\n", message));
    }
}
