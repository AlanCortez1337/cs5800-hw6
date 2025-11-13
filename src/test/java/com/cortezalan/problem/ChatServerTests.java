package com.cortezalan.problem;

import com.cortezalan.problem.utils.ChatServer;
import com.cortezalan.problem.utils.User;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.util.ArrayList;
import java.util.Date;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class ChatServerTests {
    private final ByteArrayOutputStream outContent = new ByteArrayOutputStream();
    private final ByteArrayOutputStream errContent = new ByteArrayOutputStream();
    private final PrintStream originalOut = System.out;
    private final PrintStream originalErr = System.err;
    private User user1;
    private User user2;
    private User user3;

    @BeforeEach
    protected void setUp() throws Exception {
        System.setOut(new PrintStream(outContent));
        System.setErr(new PrintStream(errContent));
        this.user1 = new User("Alan123", "0001");
        this.user2 = new User("Rohan456", "0002");
        this.user3 = new User("Cesar789", "0003");

        user1.logInChatServer();
        user2.logInChatServer();
        user3.logInChatServer();


    }

    @AfterEach
    protected void cleanUp() {
        System.setOut(originalOut);
        System.setErr(originalErr);
    }

    @Test
    public void sendMessageToOnePerson() {
        ArrayList<User> recipients = new ArrayList<>();
        recipients.add(user2);
        user1.sendMessage("Hello world!", recipients);

        assertEquals("Alan123#0001 sent message to:\nRohan456#0002", outContent.toString().trim().replace("\r\n", "\n"));
    }

    @Test
    public void sendMessageToMultiplePeople() {
        ArrayList<User> recipients = new ArrayList<>();
        recipients.add(user2);
        recipients.add(user3);
        user1.sendMessage("Hello world!", recipients);

        assertEquals("Alan123#0001 sent message to:\nRohan456#0002 \nCesar789#0003", outContent.toString().trim().replace("\r\n", "\n"));
    }

    @Test
    public void sendMultipleMessagesToOnePerson() {
        ArrayList<User> recipients = new ArrayList<>();
        recipients.add(user2);
        user1.sendMessage("Hello world!", recipients);
        user1.sendMessage("Goodbye world!", recipients);

        String expectedResult = "Alan123#0001 sent message to:\nRohan456#0002 \n" +
                "Alan123#0001 sent message to:\nRohan456#0002";

        assertEquals(expectedResult, outContent.toString().trim().replace("\r\n", "\n"));
    }

    @Test
    public void receiveLatestMessageFromOnePerson() {
        ArrayList<User> recipients = new ArrayList<>();
        recipients.add(user2);
        user1.sendMessage("Hello world!", recipients);

        user2.recieveLatestMessage();

        String expectedResult = "Alan123#0001 sent message to:\nRohan456#0002 \n" +
                "Alan123#0001 sent: \n" +
                "Hello world! @ " + new Date() + "\n" +
                "to: Rohan456#0002";

        assertEquals(expectedResult, outContent.toString().trim().replace("\r\n", "\n"));
    }

    @Test
    public void receiveLatestMessageFromMultiplePeople() {
        ArrayList<User> recipients = new ArrayList<>();
        recipients.add(user2);
        recipients.add(user3);
        user1.sendMessage("Hello world!", recipients);

        user2.recieveLatestMessage();

        String expectedResult = "Alan123#0001 sent message to:\nRohan456#0002 \nCesar789#0003 \n" +
                "Alan123#0001 sent: \n" +
                "Hello world! @ " + new Date() + "\n" +
                "to: Rohan456#0002 Cesar789#0003";

        assertEquals(expectedResult, outContent.toString().trim().replace("\r\n", "\n"));
    }

    @Test
    public void receiveAllMessagesFromOnePerson() {
        ArrayList<User> recipients = new ArrayList<>();
        recipients.add(user3);
        user2.sendMessage("Hello world!", recipients);
        user2.sendMessage("Goodbye world!", recipients);
        user3.recieveAllMessages();

        String expectedResult = "Rohan456#0002 sent message to:\nCesar789#0003 \n" +
                "Rohan456#0002 sent message to:\nCesar789#0003 \n" +
                "Rohan456#0002 sent: \n" +
                "Hello world! @ " + new Date() + "\n" +
                "to: Cesar789#0003 \n" +
                "Rohan456#0002 sent: \n" +
                "Goodbye world! @ " + new Date() + "\n" +
                "to: Cesar789#0003";

        assertEquals(expectedResult, outContent.toString().trim().replace("\r\n", "\n"));
    }

    @Test
    public void receiveAllMessagesFromMultiplePeople() {
        ArrayList<User> recipients = new ArrayList<>();
        recipients.add(user3);
        recipients.add(user1);
        user2.sendMessage("Hello world!", recipients);
        user2.sendMessage("Goodbye world!", recipients);
        user3.recieveAllMessages();

        String expectedResult = "Rohan456#0002 sent message to:\nCesar789#0003 \nAlan123#0001 \n" +
                "Rohan456#0002 sent message to:\nCesar789#0003 \nAlan123#0001 \n" +
                "Rohan456#0002 sent: \n" +
                "Hello world! @ " + new Date() + "\n" +
                "to: Cesar789#0003 Alan123#0001 \n" +
                "Rohan456#0002 sent: \n" +
                "Goodbye world! @ " + new Date() + "\n" +
                "to: Cesar789#0003 Alan123#0001";

        assertEquals(expectedResult, outContent.toString().trim().replace("\r\n", "\n"));
    }

    @Test
    public void receiveMessageFromBlockedSender() {
        ArrayList<User> recipients = new ArrayList<>();

        recipients.add(user2);
        user1.sendMessage("Hello world!", recipients);

        user2.blockUser(user1);

        user2.recieveLatestMessage();

        String expectedResult = "Alan123#0001 sent message to:\nRohan456#0002 \n" +
                "BLOCKED MESSAGE FROM: Alan123#0001";

        assertEquals(expectedResult, outContent.toString().trim().replace("\r\n", "\n"));
    }

    @Test
    public void receiveMultipleMessagesFromBlockedSender() {
        ArrayList<User> recipients = new ArrayList<>();

        recipients.add(user2);
        user1.sendMessage("Hello world!", recipients);
        user1.sendMessage("Did you block me????", recipients);

        user2.blockUser(user1);

        user2.recieveLatestMessage();

        String expectedResult = "Alan123#0001 sent message to:\nRohan456#0002 \n" +
                "Alan123#0001 sent message to:\nRohan456#0002 \n" +
                "BLOCKED MESSAGE FROM: Alan123#0001";

        assertEquals(expectedResult, outContent.toString().trim().replace("\r\n", "\n"));
    }

    @Test
    public void receiveMultipleMessagesOneFromUnblockedAnotherFromBlockedSender() {
        ArrayList<User> recipients = new ArrayList<>();

        recipients.add(user2);
        user1.sendMessage("Did you block me????", recipients);
        user3.sendMessage("Hello World!", recipients);

        user2.blockUser(user1);

        user2.recieveLatestMessage();

        String expectedResult = "Alan123#0001 sent message to:\nRohan456#0002 \n" +
                "Cesar789#0003 sent message to:\nRohan456#0002 \n" +
                "BLOCKED MESSAGE FROM: Alan123#0001\n" +
                "Cesar789#0003 sent: \n" +
                "Hello World! @ " + new Date() + "\n" +
                "to: Rohan456#0002";

        assertEquals(expectedResult, outContent.toString().trim().replace("\r\n", "\n"));
    }

    @Test
    public void undoMessage() {
        ArrayList<User> recipients = new ArrayList<>();

        recipients.add(user2);
        user1.sendMessage("Hello World!", recipients);
        user1.sendMessage("Goodbye World", recipients);

        user1.undoLastMessage(recipients);

        user2.recieveLatestMessage();

        String expectedResult = "Alan123#0001 sent message to:\nRohan456#0002 \n" +
                "Alan123#0001 sent message to:\nRohan456#0002 \n" +
                "Alan123#0001 sent: \n" +
                "Hello World! @ " + new Date() + "\n" +
                "to: Rohan456#0002";

        assertEquals(expectedResult, outContent.toString().trim().replace("\r\n", "\n"));
    }

    @Test
    public void iterateThroughAllMessages() {
        ArrayList<User> recipients = new ArrayList<>();

        recipients.add(user2);
        user1.sendMessage("Hello World!", recipients);
        user1.sendMessage("I like mango's", recipients);
        user1.sendMessage("Goodbye World", recipients);

        user2.iterator(user1);

        String expectedResult = "Alan123#0001 sent message to:\nRohan456#0002 \n" +
                "Alan123#0001 sent message to:\nRohan456#0002 \n" +
                "Alan123#0001 sent message to:\nRohan456#0002 \n" +
                "All of Alan123#0001 messages:\n" +
                "Alan123#0001 sent: \n" +
                "Hello World! @ " + new Date() + "\n" +
                "to: Rohan456#0002 \n" +
                "Alan123#0001 sent: \n" +
                "I like mango's @ " + new Date() + "\n" +
                "to: Rohan456#0002 \n" +
                "Alan123#0001 sent: \n" +
                "Goodbye World @ " + new Date() + "\n" +
                "to: Rohan456#0002";

        assertEquals(expectedResult, outContent.toString().trim().replace("\r\n", "\n"));

    }
}
