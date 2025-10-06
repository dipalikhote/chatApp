package com.tka.webConfig;



import org.springframework.web.socket.CloseStatus;
import org.springframework.web.socket.TextMessage;
import org.springframework.web.socket.WebSocketSession;
import org.springframework.web.socket.handler.TextWebSocketHandler;
import com.google.gson.Gson;
import java.util.*;

public class ChatHandler extends TextWebSocketHandler {
	private List<WebSocketSession> sessions = new ArrayList<>();
    private Gson gson = new Gson();

    @Override
    public void afterConnectionEstablished(WebSocketSession session) throws Exception {
        sessions.add(session);
        System.out.println("New user connected: " + session.getId());
    }

    @Override
    protected void handleTextMessage(WebSocketSession session, TextMessage message) throws Exception {
        String payload = message.getPayload();
        System.out.println("Message received: " + payload);

        // Parse the JSON message
        Message msg = gson.fromJson(payload, Message.class);
        String from = msg.getFrom();
        String to = msg.getTo();
        String text = msg.getMessage();

        // Broadcast to all sessions (simplified; modify for private chat)
        for (WebSocketSession webSocketSession : sessions) {
            if (webSocketSession.isOpen()) {
                webSocketSession.sendMessage(new TextMessage(gson.toJson(new Message(from, to, text))));
            }
        }
    }

    @Override
    public void afterConnectionClosed(WebSocketSession session, CloseStatus status) throws Exception {
        sessions.remove(session);
        System.out.println("User disconnected: " + session.getId());
    }
    
    class Message {
        private String from;
        private String to;
        private String message;

        public Message() {}

        public Message(String from, String to, String message) {
            this.from = from;
            this.to = to;
            this.message = message;
        }

        public String getFrom() { return from; }
        public String getTo() { return to; }
        public String getMessage() { return message; }
    }

}
