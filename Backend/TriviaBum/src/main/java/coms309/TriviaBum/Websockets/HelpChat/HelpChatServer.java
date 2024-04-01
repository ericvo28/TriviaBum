package coms309.TriviaBum.Websockets.HelpChat;


import jakarta.websocket.*;
import jakarta.websocket.server.PathParam;
import jakarta.websocket.server.ServerEndpoint;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.IOException;
import java.util.Hashtable;
import java.util.Map;
import java.util.LinkedList;


import jakarta.websocket.OnOpen;
import org.springframework.boot.autoconfigure.graphql.GraphQlProperties;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.handler.annotation.SendTo;
import org.springframework.stereotype.Component;
import org.springframework.web.socket.WebSocketSession;

@ServerEndpoint("/help/queue/{username}")
@Component
public class HelpChatServer {

    private static Map<Session, String > sessionUsernameMap = new Hashtable< >();
    private static Map < String, Session > usernameSessionMap = new Hashtable < > ();

    private static LinkedList<String> helpQueue = new LinkedList<>(); // Queue to maintain users waiting for help


    // server side logger
    private final Logger logger = LoggerFactory.getLogger(HelpChatServer.class);



    @OnOpen
    public void OnOpen(Session session, @PathParam ("username") String username) throws IOException{

        logger.info("Entered into Open");

        sessionUsernameMap.put(session, username);
        usernameSessionMap.put(username, session);

        helpQueue.offer(username); // Add user to the help queue

        String message="User:" + username + " has entered the chat.";
        broadcast(message);
    }

    @OnMessage
    public void OnMessage(Session session, String message) throws IOException {
        logger.info("Entered into message: Got Message: " + message);
        String username = sessionUsernameMap.get(session);

        if (message.startsWith("@")) {

            String destUsername = message.split(" ")[0].substring(1);
            sendMessageToPArticularUser(destUsername, "[DM] " + username + ": " + message);
            sendMessageToPArticularUser(username, "[DM] " + username + ": " + message);
        }
        else
        {
            broadcast(username + ": " + message);
        }
    }

    @OnClose
    public void OnClose(Session session) throws IOException {

        logger.info("Entered into Close");

        String username = sessionUsernameMap.get(session);
        sessionUsernameMap.remove(session);
        usernameSessionMap.remove(username);


        String message = username + " disconnected";

        broadcast(message);

    }

    private void sendMessageToPArticularUser(String username , String message) {
        try {
            usernameSessionMap.get(username).getBasicRemote().sendText(message);
        } catch (IOException e) {
            logger.info("Exception: " + e.getMessage().toString());
            e.printStackTrace();
        }
    }

    private void broadcast(String message) {
        sessionUsernameMap.forEach((session, username) -> {
            try {
                session.getBasicRemote().sendText(message);
            } catch (IOException e) {
                logger.info("[Broadcast Exception] " + e.getMessage());
            }
        });
    }

    // Method to get the user at the top of the queue
    public static String getTopOfQueue() {
        return helpQueue.pop();
    }

    @MessageMapping("/admin/connect/{adminId}")
    public void connectAdminToNextUser(Session adminSession, @PathParam("adminId") String adminUsername) {
        String nextUser = getTopOfQueue(); // Implement this method to get the next user from the queue
        if (nextUser != null) {
            Session userSession = usernameSessionMap.get(nextUser);
            if (userSession != null) {
                // Establish WebSocket connection between admin and user
                sessionUsernameMap.put(adminSession, adminUsername);
                sessionUsernameMap.put(userSession, nextUser);

                // Notify admin and user about the connection
                sendMessageToPArticularUser(adminUsername, "Connected to user: " + nextUser);
                sendMessageToPArticularUser(nextUser, "Admin connected");
            } else {
                // Handle case where user session is not found (e.g., user left queue)
                sendMessageToPArticularUser(adminUsername, "No user available");
            }
        } else {
            // Handle case where queue is empty
            sendMessageToPArticularUser(adminUsername, "Queue is empty");
        }
    }

}

