package com.cortezalan.problem;

import com.cortezalan.problem.utils.User;

import java.io.PrintStream;
import java.util.ArrayList;

public class Driver {
    public static void main(String[] args) {
        User user1 = new User("Alan123", "0001");
        User user2 = new User("Rohan456", "0002");
        User user3 = new User("Cesar789", "0003");

        user1.logInChatServer();
        user2.logInChatServer();
        user3.logInChatServer();

        ArrayList<User> recipients = new ArrayList<>();
        recipients.add(user2);
        recipients.add(user3);
        user1.sendMessage("Hello world!", recipients);
        user1.sendMessage("Goodbye world!", recipients);

        user2.recieveAllMessages();

        System.out.println("\n--------------------------\n");

        user1.undoLastMessage(recipients);

        user2.recieveLatestMessage();

        System.out.println("\n--------------------------\n");


        user1.sendMessage("I am going to spam all of you now", recipients);
        user2.blockUser(user1);

        user2.recieveLatestMessage();

        System.out.println("\n--------------------------\n");

        User user4 = new User("Keane", "0004");
        User user5 = new User("Case", "0005");

        user4.logInChatServer();
        user5.logInChatServer();

        ArrayList<User> newChat = new ArrayList<>();
        newChat.add(user5);

        user4.sendMessage("Watch me type all of the alphabet", newChat);
        user4.sendMessage("A...", newChat);
        user4.sendMessage("B...", newChat);
        user4.sendMessage("C... Okay im going to stop this is too much", newChat);

        user5.iterator(user4);
    }
}
