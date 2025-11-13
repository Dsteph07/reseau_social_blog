package fr.univ_lyon1.info.m1.microblog.model.database;

import fr.univ_lyon1.info.m1.microblog.model.User;
import fr.univ_lyon1.info.m1.microblog.model.message.Message;
import fr.univ_lyon1.info.m1.microblog.model.message.MessageContent;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Set;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

class DataTest {
    private Data data;

    private User user1;
    private User user2;
    private User user3;

    private Message message1;
    private Message message2;
    private Message message3;

    @BeforeEach
    void setUp() {
        data = new Data();

        user1 = new User("user1", "password1");
        user2 = new User("user2", "password2");
        user3 = new User("user3", "password3");

        message1 = new Message(user1.getId(), new MessageContent("Message from user1"));
        message2 = new Message(user2.getId(), new MessageContent("Message from user2"));
        message3 = new Message(user3.getId(), new MessageContent("Message from user3"));

        data.addUser(user1);
        data.addUser(user2);
        data.addUser(user3);

        data.addMessage(message1);
        data.addMessage(message2);
        data.addMessage(message3);
    }

    @Test
    void testAddUser() {
        User user = new User("user4", "password4");
        data.addUser(user);

        // Check that the user has been added to the users map
        LinkedHashMap<UUID, User> usersMap = data.getUsersMap();
        assertEquals(4, usersMap.size(), "User should be added to the users map.");
        assertEquals(user, usersMap.get(user.getId()),
                "User should be retrievable from the users map.");
    }

    @Test
    void testAddMessage() {
        Message message = new Message(user1.getId(), new MessageContent("Message from user4"));
        data.addMessage(message);

        // Check that the message has been added to the messages map
        LinkedHashMap<UUID, Message> messagesMap = data.getMessagesMap();
        assertEquals(4, messagesMap.size(), "Message should be added to the messages map.");
        assertEquals(message, messagesMap.get(message.getId()),
                "Message should be retrievable from the messages map.");

        // Check that the user has the new message ID
        HashSet<UUID> userMessageIds = user1.getMessageIds();
        assertEquals(2, userMessageIds.size(), "User should have the new message ID.");
        assertTrue(userMessageIds.contains(message.getId()),
                "User should have the new message ID.");

    }

    @Test
    void testDeleteMessage() {
        data.deleteMessage(message1.getId());

        // Check that the message has been removed from the messages map
        LinkedHashMap<UUID, Message> messagesMap = data.getMessagesMap();
        assertEquals(2, messagesMap.size(), "Message should be removed from the messages map.");
        assertNull(messagesMap.get(message1.getId()),
                "Message should not be retrievable from the messages map.");

        // Check that the user no longer has the message ID
        HashSet<UUID> userMessageIds = user1.getMessageIds();
        assertEquals(0, userMessageIds.size(), "User should no longer have the message ID.");
    }

    @Test
    void testGetUserFound() {
        User user = data.getUser(user1.getLogin(), user1.getPassword());
        assertEquals(user1, user, "User should be retrievable from the users map.");
    }

    @Test
    void testGetUserNotFound() {
        // If the user is not found, a new user should be created
        User user = data.getUser("user4", "password4");
        assertEquals("user4", user.getLogin(), "New user should have the given login.");
        assertEquals("password4", user.getPassword(), "New user should have the given password.");

        // Check that the new user has been added to the users map
        LinkedHashMap<UUID, User> usersMap = data.getUsersMap();
        assertEquals(4, usersMap.size(), "New user should be added to the users map.");
        assertEquals(user, usersMap.get(user.getId()),
                "New user should be retrievable from the users map.");
    }

    @Test
    void testGetUserLogin() {
        String userLogin = data.getUserLogin(user1.getId());
        assertEquals(user1.getLogin(), userLogin, "User should be retrievable from the users map.");

        String notFound = data.getUserLogin(UUID.randomUUID());
        assertNull(notFound, "User should not be found.");
    }

    @Test
    void testGetMessagesContentByUserId() {
        Set<String> messages = data.getMessagesContentByUserId(user1.getId());
        assertEquals(1, messages.size(), "User should have 1 message.");
        assertEquals("Message from user1", messages.iterator().next(),
                "Message content should match the input text.");
    }

    @Test
    void testCopyAllMessages() {
        List<Message> messages = data.copyAllMessages();
        assertEquals(3, messages.size(), "All messages should be copied.");
    }

    @Test
    void testGetUserFollowsCount() {
        user1.follow(user3.getId());
        user2.follow(user3.getId());

        int follows = data.getUserFollowCount(user3.getId());
        assertEquals(2, follows, "User should have 2 follows.");

        user1.unfollow(user3.getId());
        follows = data.getUserFollowCount(user3.getId());
        assertEquals(1, follows, "User should have 1 follow.");
    }


}
