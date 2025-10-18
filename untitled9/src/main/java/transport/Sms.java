package transport;

public class Sms implements Transport {
    @Override
    public void send(String address, String data) {
        System.out.println("[SMS] " + address + " :: " + data);
    }
}