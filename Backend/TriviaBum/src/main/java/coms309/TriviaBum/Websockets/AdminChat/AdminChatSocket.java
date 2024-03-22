package coms309.TriviaBum.Websockets.AdminChat;

import jakarta.websocket.server.ServerEndpoint;

import org.springframework.stereotype.Controller;

@Controller
@ServerEndpoint(value = "/adminchat/{username}")
public class AdminChatSocket {

    private static AdminMessageRepository msgRepo;

}
