package fr.univ_lyon1.info.m1.microblog.model.message;

import org.junit.jupiter.api.Test;

import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

class MessageWithScoreTest {

    @Test
    public void testMessageWithScoreInitialization() {

        UUID userId = UUID.randomUUID();
        MessageContent content = new MessageContent("Test message");
        Message message = new Message(userId, content);


        MessageWithScore messageWithScore = new MessageWithScore(message);


        assertNotNull(messageWithScore.getMessage(), "Message should not be null");
        assertEquals(message, messageWithScore.getMessage(), "Message should match the original");
    }

    @Test
    public void testSetAndGetScore() {

        UUID userId = UUID.randomUUID();
        MessageContent content = new MessageContent("Test message");
        Message message = new Message(userId, content);
        MessageWithScore messageWithScore = new MessageWithScore(message);


        messageWithScore.setScore(42);


        assertEquals(42, messageWithScore.getScore(),
                "Score should be correctly set and retrieved");
    }
}
