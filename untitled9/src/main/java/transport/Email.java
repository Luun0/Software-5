package transport;

public class Email implements Transport {
    @Override
    public void send(String address, String data) {
        System.out.println("[EMAIL] " + address + " :: " + data);
    }
}