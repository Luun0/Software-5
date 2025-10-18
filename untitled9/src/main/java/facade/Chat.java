package facade;

import group.Group;
import message.*;
import routing.Route;
import transport.Transport;

public class Chat {
    private final Route route;
    private final Group group;

    public Chat(Route route, Group group) {
        this.route = route;
        this.group = group;
    }

    public void sendText(String addr, String text) {
        send(addr, new Text(text));
    }

    public void sendSecure(String addr, String text, String key) {
        send(addr, new Encrypt(new Filter(new Clean(new Text(text))), key));
    }

    public void sendGroup(String id, String text) {
        for (String a : group.members(id)) {
            send(a, new Filter(new Clean(new Text(text))));
        }
    }

    private void send(String addr, Message msg) {
        Transport t = route.pick(addr);
        String v = route.value(addr);
        t.send(v, msg.render());
    }
}