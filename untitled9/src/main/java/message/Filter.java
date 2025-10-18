package message;

import java.util.Set;

public class Filter extends Wrap {
    private static final Set<String> bad = Set.of("darn", "heck");

    public Filter(Message inner) {
        super(inner);
    }

    @Override
    public String render() {
        String s = inner.render();
        for (String b : bad) {
            s = s.replaceAll("(?i)\\b" + b + "\\b", "***");
        }
        return s;
    }
}