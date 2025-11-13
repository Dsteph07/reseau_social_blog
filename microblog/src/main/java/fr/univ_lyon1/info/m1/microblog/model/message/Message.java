package fr.univ_lyon1.info.m1.microblog.model.message;

import org.json.JSONObject;

import java.util.UUID;

/**
 * Message class.
 * <p>
 * It contains a message content and a message data.
 * The message data contains the user id of the user who sent the message.
 */
public class Message {
    private final MessageContent content;
    private final MessageData data;
    private final UUID id;

    /**
     * Constructor.
     *
     * @param userId The user id of the user who sent the message.
     * @param mc     The message content.
     */
    public Message(final UUID userId, final MessageContent mc) {
        this.content = mc;
        this.data = new MessageData(userId);
        this.id = UUID.randomUUID();
    }

    /**
     * Constructor.
     *
     * @param id The id of the message.
     * @param mc The message content.
     * @param md The message data.
     */
    public Message(final UUID id, final MessageContent mc, final MessageData md) {
        this.id = id;
        this.content = mc;
        this.data = md;
    }

    /**
     * Create a message from a JSON object.
     *
     * @param obj The JSON object to create the message from.
     * @return The created message.
     */
    public static Message fromJson(final JSONObject obj) {
        UUID id = UUID.fromString(obj.getString("id"));
        MessageContent content = MessageContent.fromJson((JSONObject) obj.get("content"));
        MessageData data = MessageData.fromJson((JSONObject) obj.get("data"));
        return new Message(id, content, data);
    }

    /**
     * Convert the message to a JSON object.
     *
     * @return The JSON object representing the message.
     */
    public JSONObject toJson() {
        JSONObject obj = new JSONObject();
        obj.put("id", id);
        obj.put("content", content.toJson());
        obj.put("data", data.toJson());
        return obj;
    }


    public MessageContent getContent() {
        return content;
    }

    public MessageData getData() {
        return data;
    }

    public UUID getId() {
        return id;
    }

    /**
     * Check if the message is from a user.
     *
     * @param userId The user id to check.
     * @return True if the message is from the user, false otherwise.
     */
    public boolean isFromUser(final UUID userId) {
        return this.data.getUserId().equals(userId);
    }
}
