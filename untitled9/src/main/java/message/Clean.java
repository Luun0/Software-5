package message;

public class Clean extends Wrap {
    public Clean(Message inner) {
        super(inner);
    }

    @Override
    public String render() {
        return inner.render()
                .replace("**", "")
                .replace("_", "")
                .replace("`", "");
    }
}