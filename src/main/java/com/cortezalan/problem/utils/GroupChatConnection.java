package com.cortezalan.problem.utils;

import java.beans.PropertyChangeListener;
import java.beans.PropertyChangeSupport;

public class GroupChatConnection {
    private PropertyChangeSupport support = new PropertyChangeSupport(this);
    private User user;
    private MessageMemento messagesSent;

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
        if (this.messagesSent == null) {
            this.messagesSent = new MessageMemento();
        }

        Message previousMessage = this.messagesSent.getMessages().isEmpty() ? null : this.messagesSent.getMessages().peek();

        support.firePropertyChange("message", previousMessage, message);
        this.messagesSent.addNewMessage(message);
    }

    public void undoMessage() {
        this.messagesSent.removeMostRecentMessage();
    }
}
