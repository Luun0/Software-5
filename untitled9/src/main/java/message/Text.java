package message;

public class Text implements Message {
    private final String text;

    public Text(String text) {
        this.text = text;
    }

    @Override
    public String render() {
        return text;
    }
}