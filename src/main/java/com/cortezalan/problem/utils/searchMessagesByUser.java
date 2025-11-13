package com.cortezalan.problem.utils;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;

public class searchMessagesByUser implements IterableUser {
    private ArrayList<Message> chatHistory;
    private int indexInChatHistoryCollection;
    private int chatHistoryCollectionSize;

    public searchMessagesByUser(ArrayList<Message> history) {
        this.chatHistory = history;
        this.indexInChatHistoryCollection = 0;
        this.chatHistoryCollectionSize = this.chatHistory.size();
    }

    public Iterator iterator(User userToSearchWith) {
        return new Iterator() {

            @Override
            public boolean hasNext() {
                Message nextMessage = null;
                while (indexInChatHistoryCollection < chatHistoryCollectionSize) {
                    nextMessage = chatHistory.get(indexInChatHistoryCollection);
                    if (nextMessage.getSender().equals(userToSearchWith)) {
                        return true;
                    } else {
                        indexInChatHistoryCollection++;
                    }
                }
                return false;
            }

            @Override
            public Message next() {
                if (hasNext()) {
                    return chatHistory.get(indexInChatHistoryCollection++);
                } else {
                    return null;
                }
            }
        };
    }
}
