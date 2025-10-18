package org.example;
import facade.Chat;
import group.Group;
import routing.Route;
import transport.*;
import java.util.List;
import java.util.Map;

public class Main {
    public static void main(String[] args) {
        String email = "erkebulanSe-2423@example.com";
        String phone = "+77051173723";

        Route route = new Route(Map.of(
                "sms", new Sms(),
                "email", new Email()
        ));

        Group group = new Group(Map.of(
                "devs", List.of("email:" + email, "sms:" + phone)
        ));

        Chat chat = new Chat(route, group);

        chat.sendText("sms:" + phone, "privet");
        chat.sendSecure("email:" + email, "Hello, **team** darn _now_", "k");
        chat.sendGroup("devs", "Standup at 10:00");
    }
}