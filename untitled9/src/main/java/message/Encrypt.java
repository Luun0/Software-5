package message;

import java.util.Base64;

public class Encrypt extends Wrap {
    private final String key;

    public Encrypt(Message inner, String key) {
        super(inner);
        this.key = key;
    }

    @Override
    public String render() {
        byte[] a = inner.render().getBytes();
        byte[] k = key.getBytes();
        byte[] out = new byte[a.length];
        for (int i = 0; i < a.length; i++) {
            out[i] = (byte) (a[i] ^ k[i % k.length]);
        }
        return "enc:" + Base64.getEncoder().encodeToString(out);
    }
}