package com.cortezalan.problem.utils;

import java.util.Date;
import java.util.Stack;

public class MessageMemento {
    private Stack<Message> messages = new Stack<>();
    private Date lastUpdated;

    public MessageMemento() {
        this.lastUpdated = new Date();
    }

    public Date getLastUpdated() {
        return this.lastUpdated;
    }

    public Stack<Message> getMessages() {
        return this.messages;
    }

    public void addNewMessage(Message message) {
        this.messages.push(message);
        this.lastUpdated = new Date();
    }

    public void removeMostRecentMessage() {
        this.messages.pop();
        this.lastUpdated = new Date();
    }
}
