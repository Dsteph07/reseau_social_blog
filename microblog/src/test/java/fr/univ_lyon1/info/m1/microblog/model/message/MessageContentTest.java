package fr.univ_lyon1.info.m1.microblog.model.message;

import org.json.JSONObject;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

class MessageContentTest {

    @Test
    void testConstructorStoresContent() {
        String contentText = "This is a test message.";
        MessageContent messageContent = new MessageContent(contentText);

        assertEquals(contentText, messageContent.getContent(),
                "Content should match the input text.");
    }

    @Test
    void testToJsonSerialization() {
        String contentText = "Serialization test content.";
        MessageContent messageContent = new MessageContent(contentText);

        JSONObject json = messageContent.toJson();

        assertNotNull(json, "Serialized JSON should not be null.");
        assertTrue(json.has("text"), "Serialized JSON should have a 'text' field.");
        assertEquals(contentText, json.getString("text"),
                "Serialized 'text' field should match the content.");
    }

    @Test
    void testFromJsonDeserialization() {
        String contentText = "Deserialization test content.";
        JSONObject json = new JSONObject();
        json.put("text", contentText);

        MessageContent messageContent = MessageContent.fromJson(json);

        assertNotNull(messageContent, "Deserialized MessageContent should not be null.");
        assertEquals(contentText, messageContent.getContent(),
                "Deserialized content should match the input text.");
    }
}
