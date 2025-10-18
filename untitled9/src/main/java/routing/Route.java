package routing;

import transport.Transport;
import java.util.Map;

public class Route {
    private final Map<String, Transport> map;

    public Route(Map<String, Transport> map) {
        this.map = map;
    }

    public Transport pick(String addr) {
        int i = addr.indexOf(':');
        if (i < 0) throw new IllegalArgumentException("scheme:value");
        String s = addr.substring(0, i);
        Transport t = map.get(s);
        if (t == null) throw new IllegalArgumentException("no transport: " + s);
        return t;
    }

    public String value(String addr) {
        return addr.substring(addr.indexOf(':') + 1);
    }
}