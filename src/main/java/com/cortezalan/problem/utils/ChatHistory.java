package com.cortezalan.problem.utils;

import java.beans.PropertyChangeEvent;
import java.beans.PropertyChangeListener;
import java.util.ArrayList;
import java.util.Iterator;

public class ChatHistory implements PropertyChangeListener, IterableUser {
    private ArrayList<Message> history = new ArrayList<>();

    public ArrayList<Message> getAllMessages() {
        return this.history;
     }

    public Message getLatestMessage() {
        return this.history.getLast();
    }

    public void removeLastMessage(User sender) {
        for (int i = this.history.size() - 1; i >= 0; i--) {
            Message message = history.get(i);
            if (message.getSender().equals(sender)) {
                history.remove(i);
                break;
            }
        }
    }

    @Override
    public void propertyChange(PropertyChangeEvent event) {
        history.addLast((Message) event.getNewValue());
    }

    @Override
    public Iterator iterator(User userToSearchWith) {
        IterableUser chatHistoryIterator = new searchMessagesByUser(history);

        Iterator currentMessageIterator = chatHistoryIterator.iterator(userToSearchWith);

        System.out.println("All of " + userToSearchWith.toString() + " messages:");
        while (currentMessageIterator.hasNext()) {
            Message message = (Message) currentMessageIterator.next();
            System.out.println(message);
        }

        return currentMessageIterator;
    }
}
