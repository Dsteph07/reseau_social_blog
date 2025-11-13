package fr.univ_lyon1.info.m1.microblog.model.message;

import org.json.JSONObject;

/**
 * MessageContent class.
 * <p>
 * It contains the content of a message.
 * For now, it is just a string.
 */
public class MessageContent {
    private final String content;

    /**
     * Constructor.
     *
     * @param content The content of the message.
     */
    public MessageContent(final String content) {
        this.content = content;
    }

    /**
     * Create a MessageContent from a JSON object.
     *
     * @param obj The JSON object to create the MessageContent from.
     * @return The created MessageContent.
     */
    public static MessageContent fromJson(final JSONObject obj) {
        return new MessageContent(obj.getString("text"));
    }

    /**
     * Convert the MessageContent to a JSON object.
     *
     * @return The JSON object representing the MessageContent.
     */
    public JSONObject toJson() {
        JSONObject json = new JSONObject();
        json.put("text", content);
        return json;
    }

    public String getContent() {
        return content;
    }
}
