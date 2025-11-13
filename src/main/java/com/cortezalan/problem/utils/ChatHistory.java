package com.cortezalan.problem.utils;

import java.beans.PropertyChangeEvent;
import java.beans.PropertyChangeListener;
import java.util.ArrayList;

public class ChatHistory implements PropertyChangeListener {
    private ArrayList<Message> history = new ArrayList<>();

    public ArrayList<Message> getAllMessages() {
        return this.history;
     }

    public Message getLatestMessage() {
        return this.history.getLast();
    }


    @Override
    public void propertyChange(PropertyChangeEvent event) {
        history.add((Message) event.getNewValue());
    }
}
