package com.cortezalan.problem.utils;

import java.beans.PropertyChangeListener;
import java.beans.PropertyChangeSupport;

public class GroupChatConnection {
    private PropertyChangeSupport support = new PropertyChangeSupport(this);
    private User user;
    private Message message;

    public GroupChatConnection(User user) {
        this.user = user;
    }

    public User getUser() {
        return user;
    }

    public void addPropertyChangeListener(PropertyChangeListener listener) {
        support.addPropertyChangeListener(listener);
    }

    public void removePropertyChangeListener(PropertyChangeListener listener) {
        support.removePropertyChangeListener(listener);
    }

    public void sendMessage(Message message) {
        support.firePropertyChange("message", this.message, message);
        this.message = message;
    }
}
