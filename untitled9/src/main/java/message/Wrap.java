package message;

public abstract class Wrap implements Message {
    protected final Message inner;

    protected Wrap(Message inner) {
        this.inner = inner;
    }
}