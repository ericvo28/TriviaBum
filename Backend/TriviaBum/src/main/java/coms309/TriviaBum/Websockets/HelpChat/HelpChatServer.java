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
import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;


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
    private static Map<Session, String > adminSessionUsernameMap = new Hashtable< >();
    private static Map < String, Session > usernameSessionMap = new Hashtable < > ();
    private static Map < String, Session > adminUsernameSessionMap = new Hashtable < > ();

    private static Queue<String> helpQueue = new ConcurrentLinkedQueue<>(); // Queue to maintain users waiting for help


    // server side logger
    private static Logger logger = LoggerFactory.getLogger(HelpChatServer.class);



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
//        logger.info("Entered into message: Got Message: " + message);

        String username = sessionUsernameMap.get(session);

        if (adminSessionUsernameMap.containsKey(session)) {
            // Admin is sending the message
            // Handle admin messages, e.g., broadcast to users or perform admin-specific actions
            broadcast(message); // Example: broadcasting to all users
        } else if (username != null) {
            // Regular user is sending the message
            sendMessageToPArticularUser(username, "You are in queue at position: " + helpQueue.size() + " Please wait until the next admin is available"); // Notify the user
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

    private static void broadcast(String message) {
        adminSessionUsernameMap.forEach((session, username) -> {
            try {
                session.getBasicRemote().sendText(message);
            } catch (IOException e) {
                logger.info("[Broadcast Exception] " + e.getMessage());
            }
        });
    }

    // Method to get the user at the top of the queue
    public static String getTopOfQueue() {
        return helpQueue.poll();
    }

//    @MessageMapping("/admin/connect/{adminId}")
//    public void connectAdminToNextUser(Session adminSession, @PathParam("adminId") String adminUsername) {
//        String nextUser = getTopOfQueue(); // Implement this method to get the next user from the queue
//        if (nextUser != null) {
//            Session userSession = usernameSessionMap.get(nextUser);
//            if (userSession != null) {
//                // Establish WebSocket connection between admin and user
//                sessionUsernameMap.put(adminSession, adminUsername);
//                sessionUsernameMap.put(userSession, nextUser);
//
//                // Notify admin and user about the connection
//                sendMessageToPArticularUser(adminUsername, "Connected to user: " + nextUser);
//                sendMessageToPArticularUser(nextUser, "Admin connected");
//            } else {
//                // Handle case where user session is not found (e.g., user left queue)
//                sendMessageToPArticularUser(adminUsername, "No user available");
//            }
//        } else {
//            // Handle case where queue is empty
//            sendMessageToPArticularUser(adminUsername, "Queue is empty");
//        }
//    }

    // WebSocket endpoint for admins to connect
    @ServerEndpoint("/help/admin/{adminId}")
    @Component
    public static class AdminEndpoint {

        String nextUser = null;
        @OnOpen
        public void onOpen(Session adminSession, @PathParam("adminId") String adminId) throws IOException {
            logger.info("Admin '{}' connected", adminId);
            nextUser = getTopOfQueue();
            if (nextUser != null) {
                Session userSession = usernameSessionMap.get(nextUser);
                if (userSession != null) {
                    // Establish WebSocket connection between admin and user
                    adminSessionUsernameMap.put(adminSession, adminId);
                    adminSessionUsernameMap.put(userSession, nextUser);
                    usernameSessionMap.remove(userSession);
                    sessionUsernameMap.remove(nextUser);
                    // Notify admin and user about the connection
                    sendMessage(adminSession, "Connected to user: " + nextUser);
                    sendMessage(userSession, "Admin connected");
                } else {
                    sendMessage(adminSession, "No user available");
                }
            } else {
                sendMessage(adminSession, "Queue is empty");
            }
        }

        @OnClose
        public void onClose(Session adminSession) throws IOException {
            String adminId = adminSessionUsernameMap.get(adminSession);
            logger.info("Admin '{}' disconnected", adminId);

            adminSessionUsernameMap.remove(adminSession);
            adminSessionUsernameMap.remove(sessionUsernameMap.get(nextUser));
            broadcast("Admin '" + adminId + "' disconnected");
        }

       @OnMessage
        public void sendMessage(Session session, String message) {
            broadcast(message);
        }
    }
}


