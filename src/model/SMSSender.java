package model;

public class SMSSender implements Notifier {

    @Override
    public void send(String message) {
        System.out.println(String.format("Nova mensagem SMS:\n%s\n", message));
    }
}
