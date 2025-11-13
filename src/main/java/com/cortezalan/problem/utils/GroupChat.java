package com.cortezalan.problem.utils;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Objects;

public class GroupChat {
    private ChatHistory chatHistory;
    private ArrayList<GroupChatConnection> activeConnections = new ArrayList<>();

    public GroupChat (ArrayList<User> users) {
        this.chatHistory = new ChatHistory();

        for (User user : users) {
            GroupChatConnection newChatUser = new GroupChatConnection(user);
            newChatUser.addPropertyChangeListener(chatHistory);
            activeConnections.add(newChatUser);
        }
    }

    public void removeUserFromChat(User user) {
        for (GroupChatConnection activeConnection : activeConnections) {
            if (Objects.equals(activeConnection.getUser().toString(), user.toString())) {
                activeConnection.removePropertyChangeListener(chatHistory);
            }
        }
    }

    public void undoMessage(User sender) {

        chatHistory.removeLastMessage(sender);

        for (GroupChatConnection connection : this.activeConnections) {
            if(Objects.equals(connection.getUser().toString(), sender.toString())) {
                connection.undoMessage();
            }
        }
    }

    public ArrayList<GroupChatConnection> getConnections() {
        return this.activeConnections;
    }

    public ChatHistory getChatHistory() {
        return this.chatHistory;
    }
}
