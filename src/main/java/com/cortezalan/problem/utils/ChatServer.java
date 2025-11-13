package com.cortezalan.problem.utils;

import java.lang.reflect.Array;
import java.nio.file.AccessDeniedException;
import java.util.*;

public class ChatServer {
    private static ChatServer instance;

    private HashMap<User, ArrayList<User>> userGotBlockedByReference = new HashMap<>();
    private ArrayList<User> registeredUsers = new ArrayList<>();

    private ArrayList<User> activeUsers = new ArrayList<>();
    private HashMap<ArrayList<User>, GroupChat> activeChats = new HashMap<>();

    private ChatServer() {}

    public static ChatServer getInstance() {
        if (instance == null) {
            instance = new ChatServer();
        }
        return instance;
    }

    public void registerUser(User user) {
        activeUsers.add(user);
    }

    public void unRegisterUser(User user) throws AccessDeniedException {

        if (!activeUsers.contains(user)) {
            throw new AccessDeniedException("Current user is not even connected to begin with.");
        }

        Set<ArrayList<User>> groupChats = activeChats.keySet();

        for (ArrayList<User> groupChatUsers: groupChats) {
            if (groupChatUsers.contains(user)) {
                activeChats.get(groupChatUsers).removeUserFromChat(user);
            }
        }

        ArrayList<User> newRegisteredUsers = new ArrayList<>();

        for (User registeredUser : registeredUsers) {
            if (!Objects.equals(registeredUser.toString(), user.toString())) {
                newRegisteredUsers.add(registeredUser);
            }
        }

        this.registeredUsers = newRegisteredUsers;
    }

    public void blockUser(User blocker, User user) throws AccessDeniedException {
        if (!activeUsers.contains(blocker)) {
            throw new AccessDeniedException("Current user needs to connect to chat server.");
        }

        if (this.userGotBlockedByReference.get(user) == null) {
            ArrayList<User> newUserBlockList = new ArrayList<User>();
            this.userGotBlockedByReference.put(user, newUserBlockList);
        }

        this.userGotBlockedByReference.get(user).add(blocker);
    }

    public void sendMessage(User sender, String message, ArrayList<User> recipients) throws AccessDeniedException {

        if (!activeUsers.contains(sender)) {
            throw new AccessDeniedException("Sender needs to connect to chat server.");
        }

        ArrayList<User> groupChatUsers = new ArrayList<>(recipients);
        groupChatUsers.addFirst(sender);

        Message newMessage = new Message(sender, recipients, new Date(), message);

        ArrayList<GroupChatConnection> connections;

        if (activeChats.containsKey(groupChatUsers)) {

            connections = activeChats.get(groupChatUsers).getConnections();

        } else {

            GroupChat newGroupChat = new GroupChat(groupChatUsers);

            activeChats.put(groupChatUsers, newGroupChat);

            connections = newGroupChat.getConnections();
        }

        for (GroupChatConnection connection : connections) {
            if(Objects.equals(connection.getUser().toString(), sender.toString())) {
                connection.sendMessage(newMessage);
            }
        }

        System.out.println(sender.toString() + " sent message to:");
        for (User recipient: recipients) {
            System.out.println(recipient.toString() + " ");
        }
    }

    public void receiveLatestMessage(User recipient) throws AccessDeniedException {
        if (!activeUsers.contains(recipient)) {
            throw new AccessDeniedException("Recipient needs to connect to chat server.");
        }

        Set<ArrayList<User>> chats = activeChats.keySet();

        for (ArrayList<User> groupChatUsers : chats) {
            if (groupChatUsers.contains(recipient)) {
                User originalSender = activeChats.get(groupChatUsers).getChatHistory().getLatestMessage().getSender();

                if (this.userGotBlockedByReference.containsKey(originalSender) && this.userGotBlockedByReference.get(originalSender).contains(recipient)) {
                    System.out.println("BLOCKED MESSAGE FROM: " + originalSender.toString());
                } else {
                    System.out.println(activeChats.get(groupChatUsers).getChatHistory().getLatestMessage());
                }
            }
        }
    }

    public void receiveAllMessages(User recipient) throws AccessDeniedException {
        if (!activeUsers.contains(recipient)) {
            throw new AccessDeniedException("Recipient needs to connect to chat server.");
        }

        Set<ArrayList<User>> chats = activeChats.keySet();

        for (ArrayList<User> groupChatUsers : chats) {
            if (groupChatUsers.contains(recipient)) {

                ArrayList<Message> chatMessages = activeChats.get(groupChatUsers).getChatHistory().getAllMessages();

                for (Message message : chatMessages) {
                    User originalSender = message.getSender();

                    if (this.userGotBlockedByReference.containsKey(originalSender) && this.userGotBlockedByReference.get(originalSender).contains(recipient)) {
                        System.out.println("BLOCKED MESSAGE FROM: " + originalSender.toString());
                    } else {
                        System.out.println(message.toString());
                    }
                }
            }
        }
    }

    public void undoLastMessage(User sender, ArrayList<User> recipients) throws AccessDeniedException {
        if (!activeUsers.contains(sender)) {
            throw new AccessDeniedException("Sender needs to connect to chat server.");
        }

        ArrayList<User> groupChatUsers = new ArrayList<>(recipients);
        groupChatUsers.addFirst(sender);

        ArrayList<GroupChatConnection> connections;

        if (activeChats.containsKey(groupChatUsers)) {

            activeChats.get(groupChatUsers).undoMessage(sender);

        } else {

            GroupChat newGroupChat = new GroupChat(groupChatUsers);

            activeChats.put(groupChatUsers, newGroupChat);

            newGroupChat.undoMessage(sender);
        }
    }

    public GroupChat getGroupChat(ArrayList<User> groupChatUsers) {
        return activeChats.getOrDefault(groupChatUsers, null);
    }
}
