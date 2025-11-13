package com.cortezalan.problem.utils;

import java.util.ArrayList;
import java.util.Date;

public class Message {
    private User sender;
    private ArrayList<User> recipients;
    private Date timestamp;
    private String messageContent;

    public Message(User sender, ArrayList<User> recipients, Date timestamp, String messageContent) {
        this.sender = sender;
        this.recipients = recipients;
        this.timestamp = timestamp;
        this.messageContent = messageContent;
    }

    public User getSender() {
        return this.sender;
    }

    @Override
    public String toString() {

        String recipientNames = "";

        for (User recipient : this.recipients) {
            recipientNames += (recipient.toString() + " ");
        }

        return this.sender.toString() + " sent: \n" +
                this.messageContent + " @ " + this.timestamp + "\n" +
                "to: " + recipientNames;
    }
}
