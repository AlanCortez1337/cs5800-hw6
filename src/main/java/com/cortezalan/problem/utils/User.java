package com.cortezalan.problem.utils;

import java.nio.file.AccessDeniedException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.NoSuchElementException;

public class User implements IterableUser{

    private String userName;
    private String id;
    ChatServer chatServerInstance;

    public User (String userName, String id) {
        this.userName = userName;
        this.id = id;
    }

    public void logInChatServer() {
        this.chatServerInstance = ChatServer.getInstance();

        chatServerInstance.registerUser(this);
    }

    public void sendMessage(String message, ArrayList<User> recipients) {
        try {
            if (chatServerInstance == null) {
                throw new AccessDeniedException("User must first connect before sending message");
            }

            chatServerInstance.sendMessage(this, message, recipients);
        }  catch (AccessDeniedException e) {
            System.err.println("ERROR SENDING MESSAGE: " + e.getMessage());
        }


    }

    public void recieveLatestMessage() {
        try {
            if (chatServerInstance == null) {
                throw new AccessDeniedException("User must first connect before receiving latest message");
            }

            chatServerInstance.receiveLatestMessage(this);
        }  catch (AccessDeniedException e) {
            System.err.println("ERROR RECEIVING LATEST MESSAGE: " + e.getMessage());
        }
    }

    public void recieveAllMessages() {
        try {
            if (chatServerInstance == null) {
                throw new AccessDeniedException("User must first connect before receiving all messages");
            }

            chatServerInstance.receiveAllMessages(this);
        }  catch (AccessDeniedException e) {
            System.err.println("ERROR RECEIVING ALL MESSAGES: " + e.getMessage());
        }
    }

    public void blockUser(User user) {
        try {
            if (chatServerInstance == null) {
                throw new AccessDeniedException("User must first connect before blocking another user");
            }

            chatServerInstance.blockUser(this, user);
        }  catch (AccessDeniedException | NoSuchElementException e) {
            System.err.println("ERROR BLOCKING USER: " + e.getMessage());
        }
    }

    public void undoLastMessage(ArrayList<User> recipients) {
        try {
            if (chatServerInstance == null) {
                throw new AccessDeniedException("User must first connect before blocking another user");
            }

            chatServerInstance.undoLastMessage(this, recipients);
        }  catch (AccessDeniedException | NoSuchElementException e) {
            System.err.println("ERROR BLOCKING USER: " + e.getMessage());
        }
    }

    @Override
    public String toString() {
        return userName + "#" + id;
    }

    @Override
    public Iterator iterator(User userToSearchWith) {
        try {
            if (chatServerInstance == null) {
                throw new AccessDeniedException("User must first connect before blocking another user");
            }

            ArrayList<User> groupChatUsers = new ArrayList<>();
            groupChatUsers.add(userToSearchWith);
            groupChatUsers.add(this);

            GroupChat groupChat = chatServerInstance.getGroupChat(groupChatUsers);

            if (groupChat == null) {
                throw new NoSuchElementException("You do not have a group chat with this user.");
            }

            return groupChat.getChatHistory().iterator(userToSearchWith);

        }  catch (AccessDeniedException | NoSuchElementException e) {
            System.err.println("ERROR GETTING USER MESSAGE ITERATOR: " + e.getMessage());
        }

        return null;
    }
}
