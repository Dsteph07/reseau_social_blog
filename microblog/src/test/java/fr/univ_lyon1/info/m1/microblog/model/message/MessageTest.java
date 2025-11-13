package fr.univ_lyon1.info.m1.microblog.model.message;

import org.json.JSONObject;
import org.junit.jupiter.api.Test;

import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

class MessageTest {

    @Test
    void testConstructorCreatesValidMessage() {
        UUID userId = UUID.randomUUID();
        MessageContent content = new MessageContent("Hello, world!");
        Message message = new Message(userId, content);

        assertNotNull(message.getId(), "Message ID should not be null");
        assertEquals(content, message.getContent(), "Content should match the input");
        assertEquals(userId, message.getData().getUserId(), "User ID should match the input");
    }

    @Test
    void testConstructorWithExplicitIdAndData() {
        UUID id = UUID.randomUUID();
        UUID userId = UUID.randomUUID();
        MessageContent content = new MessageContent("Test message");
        MessageData data = new MessageData(userId);
        Message message = new Message(id, content, data);

        assertEquals(id, message.getId(), "ID should match the input");
        assertEquals(content, message.getContent(), "Content should match the input");
        assertEquals(data, message.getData(), "Data should match the input");
    }

    @Test
    void testToJsonSerialization() {
        UUID userId = UUID.randomUUID();
        MessageContent content = new MessageContent("Serialization test");
        Message message = new Message(userId, content);

        JSONObject json = message.toJson();

        assertEquals(message.getId(), json.get("id"), "JSON should contain the correct ID");
        assertEquals(content.toJson().toString(), json.getJSONObject("content").toString(),
                "JSON content should match");
        assertEquals(message.getData().toJson().toString(), json.getJSONObject("data").toString(),
                "JSON data should match");
    }


    @Test
    void testIsFromUser() {
        UUID userId = UUID.randomUUID();
        UUID anotherUserId = UUID.randomUUID();
        MessageContent content = new MessageContent("Check user ownership");
        Message message = new Message(userId, content);

        assertTrue(message.isFromUser(userId), "Message should belong to the user who created it");
        assertFalse(message.isFromUser(anotherUserId),
                "Message should not belong to a different user");
    }
}
