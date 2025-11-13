package fr.univ_lyon1.info.m1.microblog.model.message;

import org.json.JSONArray;
import org.json.JSONObject;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Collections;
import java.util.Date;
import java.util.HashSet;
import java.util.Set;
import java.util.UUID;

/**
 * MessageData class.
 * <p>
 * It contains the data of a message.
 * The date of the message.
 * The user id of the user who sent the message.
 * The list of users who bookmarked the message.
 * <p>
 */
public class MessageData {
    private final java.util.Date date;
    private final UUID userId;
    private final Set<UUID> bookmarkedIDs;
    private static final SimpleDateFormat FORMATTER = new SimpleDateFormat("dd/M/yyyy HH'h'mm:ss");

    /**
     * Constructor.
     *
     * @param userId The user id of the user who sent the message.
     */
    public MessageData(final UUID userId) {
        this.date = new Date();
        this.userId = userId;
        this.bookmarkedIDs = new HashSet<>();
    }

    /**
     * Constructor.
     *
     * @param date          The date of the message.
     * @param userId        The user id of the user who sent the message.
     * @param bookmarkedIDs The list of users who bookmarked the message.
     */
    public MessageData(final Date date, final UUID userId, final Set<UUID> bookmarkedIDs) {
        this.date = date;
        this.userId = userId;
        this.bookmarkedIDs = bookmarkedIDs;
    }

    /**
     * Create a MessageData from a JSON object.
     *
     * @param json The JSON object to create the MessageData from.
     * @return The created MessageData.
     */
    public static MessageData fromJson(final JSONObject json) {

        UUID userId = UUID.fromString(json.getString("userID"));

        String dateString = json.getString("date");
        Date date;
        try {
            date = MessageData.getFormatter().parse(dateString);
        } catch (ParseException e) {
            throw new IllegalArgumentException("[ERROR] Invalid date format in JSON: " + dateString,
                    e);
        }

        HashSet<UUID> bookmarkedIDs = new HashSet<>();
        JSONArray bookmarkedIDsJson = json.getJSONArray("bookmarkedIDs");
        for (int i = 0; i < bookmarkedIDsJson.length(); i++) {
            bookmarkedIDs.add(UUID.fromString(bookmarkedIDsJson.getString(i)));
        }

        return new MessageData(date, userId, bookmarkedIDs);

    }

    /**
     * Convert the MessageData to a JSON object.
     *
     * @return The JSON object representing the MessageData.
     */
    public JSONObject toJson() {
        JSONObject obj = new JSONObject();
        obj.put("date", getFormattedDate());
        obj.put("userID", userId);
        obj.put("bookmarkedIDs", bookmarkedIDs);
        return obj;
    }

    public UUID getUserId() {
        return userId;
    }

    public Date getRawDate() {
        return date;
    }

    public String getFormattedDate() {
        return FORMATTER.format(date);
    }

    public static SimpleDateFormat getFormatter() {
        return FORMATTER;
    }

    public Set<UUID> getBookmarkedIDs() {
        return Collections.unmodifiableSet(bookmarkedIDs);
    }

    /**
     * Add a user id to the list of users who bookmarked the message.
     *
     * @param userId The user id to add.
     */
    public void addBookmarkedID(final UUID userId) {
        bookmarkedIDs.add(userId);
    }

    /**
     * Remove a user id from the list of users who bookmarked the message.
     *
     * @param userId The user id to remove.
     */
    public void removeBookmarkedID(final UUID userId) {
        bookmarkedIDs.remove(userId);
    }

    /**
     * Check if a user has bookmarked the message.
     *
     * @param userId The user id to check.
     * @return true if the user has bookmarked the message, false otherwise.
     */
    public boolean isBookmarkedBy(final UUID userId) {
        return bookmarkedIDs.contains(userId);
    }

    public int getBookmarkedSize() {
        return bookmarkedIDs.size();
    }
}
