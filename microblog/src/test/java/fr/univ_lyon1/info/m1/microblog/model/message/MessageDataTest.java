package fr.univ_lyon1.info.m1.microblog.model.message;

import org.json.JSONArray;
import org.json.JSONObject;
import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.Collections;
import java.util.Date;
import java.util.HashSet;
import java.util.Set;
import java.util.UUID;
import java.util.stream.Collectors;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class MessageDataTest {

    @Test
    void testConstructorWithUserId() {
        UUID userId = UUID.randomUUID();
        MessageData messageData = new MessageData(userId);

        assertNotNull(messageData.getRawDate(), "Date should not be null.");
        assertEquals(userId, messageData.getUserId(), "User ID should match the input user ID.");
        assertTrue(messageData.getBookmarkedIDs().isEmpty(), "Bookmarked IDs should be empty.");
    }

    @Test
    void testConstructorWithDateUserIdAndBookmarks() {
        UUID userId = UUID.randomUUID();
        Date date = new Date();
        Set<UUID> bookmarks = new HashSet<>(Arrays.asList(UUID.randomUUID(), UUID.randomUUID()));

        MessageData messageData = new MessageData(date, userId, bookmarks);

        assertEquals(date, messageData.getRawDate(), "Date should match the input date.");
        assertEquals(userId, messageData.getUserId(), "User ID should match the input user ID.");
        assertEquals(bookmarks, messageData.getBookmarkedIDs(),
                "Bookmarked IDs should match the input set.");
    }

    @Test
    void testAddAndRemoveBookmarkedID() {
        UUID userId = UUID.randomUUID();
        UUID bookmark1 = UUID.randomUUID();
        UUID bookmark2 = UUID.randomUUID();

        MessageData messageData = new MessageData(userId);
        messageData.addBookmarkedID(bookmark1);
        messageData.addBookmarkedID(bookmark2);

        assertTrue(messageData.isBookmarkedBy(bookmark1), "Bookmark1 should be present.");
        assertTrue(messageData.isBookmarkedBy(bookmark2), "Bookmark2 should be present.");
        assertEquals(2, messageData.getBookmarkedSize(), "Bookmark size should be 2.");

        messageData.removeBookmarkedID(bookmark1);
        assertFalse(messageData.isBookmarkedBy(bookmark1), "Bookmark1 should be removed.");
        assertTrue(messageData.isBookmarkedBy(bookmark2), "Bookmark2 should still be present.");
        assertEquals(1, messageData.getBookmarkedSize(), "Bookmark size should be 1.");
    }

    @Test
    void testToJsonSerialization() {
        UUID userId = UUID.randomUUID();
        Date date = new Date();
        Set<UUID> bookmarks = new HashSet<>(Arrays.asList(UUID.randomUUID(), UUID.randomUUID()));

        MessageData messageData = new MessageData(date, userId, bookmarks);
        JSONObject json = messageData.toJson();

        assertNotNull(json, "Serialized JSON should not be null.");
        assertEquals(messageData.getFormattedDate(), json.getString("date"),
                "Date in JSON should match formatted date.");
        assertEquals(userId.toString(), json.get("userID").toString(),
                "User ID in JSON should match.");

        JSONArray jsonBookmarks = json.getJSONArray("bookmarkedIDs");
        assertEquals(bookmarks.size(), jsonBookmarks.length(),
                "Bookmark size in JSON should match.");
        for (Object id : jsonBookmarks) {
            assertTrue(bookmarks.contains(UUID.fromString(id.toString())),
                    "Each bookmark ID in JSON should match original set.");
        }
    }

    @Test
    void testFromJsonDeserialization() {
        UUID userId = UUID.randomUUID();
        String dateStr = MessageData.getFormatter().format(new Date());
        Set<UUID> bookmarks = new HashSet<>(Arrays.asList(UUID.randomUUID(), UUID.randomUUID()));

        JSONObject json = new JSONObject();
        json.put("userID", userId.toString());
        json.put("date", dateStr);
        json.put("bookmarkedIDs",
                new JSONArray(bookmarks.stream().map(UUID::toString).collect(Collectors.toList())));


        MessageData messageData = MessageData.fromJson(json);

        assertNotNull(messageData, "Deserialized MessageData should not be null.");
        assertEquals(userId, messageData.getUserId(), "User ID should match the input JSON.");
        assertEquals(dateStr, messageData.getFormattedDate(),
                "Date should match the input JSON date.");
        assertEquals(bookmarks, messageData.getBookmarkedIDs(),
                "Bookmarks should match the input JSON.");
    }

    @Test
    void testInvalidDateThrowsException() {
        JSONObject json = new JSONObject();
        json.put("userID", UUID.randomUUID().toString());
        json.put("date", "invalid date format");
        json.put("bookmarkedIDs", new JSONArray());

        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> {
            MessageData.fromJson(json);
        });

        assertTrue(exception.getMessage().contains("[ERROR] Invalid date format in JSON"),
                "Error message should indicate invalid date format.");
    }

    @Test
    void testFormattedDate() {
        UUID userId = UUID.randomUUID();
        Date date = new Date();
        MessageData messageData = new MessageData(date, userId, Collections.emptySet());

        String formattedDate = MessageData.getFormatter().format(date);
        assertEquals(formattedDate, messageData.getFormattedDate(),
                "Formatted date should match the formatter output.");
    }
}
