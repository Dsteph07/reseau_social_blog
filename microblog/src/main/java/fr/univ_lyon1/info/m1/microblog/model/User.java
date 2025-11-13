package fr.univ_lyon1.info.m1.microblog.model;

import fr.univ_lyon1.info.m1.microblog.model.database.Database;
import fr.univ_lyon1.info.m1.microblog.model.message.Message;
import fr.univ_lyon1.info.m1.microblog.model.message.MessageContent;
import org.json.JSONArray;
import org.json.JSONObject;

import java.util.HashSet;
import java.util.UUID;

/**
 * User of the application.
 */
public class User {
    private final String login;
    private final String password;
    private final UUID id;
    private final HashSet<UUID> messageIds;
    private final HashSet<UUID> follows;

    /**
     * Constructor.
     *
     * @param login    The login of the user.
     * @param password The password of the user.
     */
    public User(final String login, final String password) {
        this.login = login;
        this.password = password;
        this.id = UUID.randomUUID();

        this.messageIds = new HashSet<>();
        this.follows = new HashSet<>();
    }

    /**
     * Constructor.
     *
     * @param login      The login of the user.
     * @param password   The password of the user.
     * @param id         The id of the user.
     * @param messageIds The ids of the messages of the user.
     * @param follows    The ids of the users followed by the user.
     */
    public User(final String login, final String password, final UUID id,
                final HashSet<UUID> messageIds, final HashSet<UUID> follows) {
        this.login = login;
        this.password = password;
        this.id = id;
        this.messageIds = messageIds;
        this.follows = follows;
    }

    /**
     * Create a User from a JSON object.
     *
     * @param obj The JSON object to create the User from.
     * @return The created User.
     */
    public static User fromJson(final JSONObject obj) {
        String login = obj.getString("username");
        String password = obj.getString("password");
        UUID id = UUID.fromString(obj.getString("uuid"));
        HashSet<UUID> userMessagesIds = new HashSet<>();
        HashSet<UUID> followedUsersIds = new HashSet<>();

        JSONArray messageIdsArray = obj.getJSONArray("messageIds");
        for (int i = 0; i < messageIdsArray.length(); i++) {
            userMessagesIds.add(UUID.fromString(messageIdsArray.getString(i)));
        }

        JSONArray followsIdsArray = obj.getJSONArray("followsIds");
        for (int i = 0; i < followsIdsArray.length(); i++) {
            followedUsersIds.add(UUID.fromString(followsIdsArray.getString(i)));
        }

        return new User(login, password, id, userMessagesIds, followedUsersIds);
    }

    /**
     * Convert the User to a JSON object.
     *
     * @return The JSON object representing the User.
     */
    public JSONObject toJson() {
        JSONObject obj = new JSONObject();
        obj.put("uuid", id);
        obj.put("username", login);
        obj.put("password", password);
        obj.put("messageIds", messageIds);
        obj.put("followsIds", follows);

        return obj;
    }

    public String getLogin() {
        return login;
    }

    public UUID getId() {
        return id;
    }

    public String getPassword() {
        return password;
    }

    public HashSet<UUID> getMessageIds() {
        return messageIds;
    }

    /**
     * Make this follow a user by adding it to the list of followed users.
     *
     * @param userId The id of the user to follow.
     */
    public void follow(final UUID userId) {
        follows.add(userId);
    }

    /**
     * Make this unfollow a user by removing it from the list of followed users.
     *
     * @param userId The id of the user to unfollow.
     */
    public void unfollow(final UUID userId) {
        follows.remove(userId);
    }

    /**
     * Check if this is following a user.
     *
     * @param userId The id of the user to check.
     * @return True if this is following the user, false otherwise.
     */
    public boolean isFollowing(final UUID userId) {
        return follows.contains(userId);
    }

    /**
     * Publish a message.
     *
     * <p>
     * The message is added to the list of messages of the user and to the database.
     *
     * @param messageContent The content of the message.
     */
    public void publishMessage(final MessageContent messageContent) {
        Message msg = new Message(id, messageContent);
        Database.getData().addMessage(msg);
    }

    /**
     * Delete a message.
     *
     * <p>
     * The message is removed from the list of messages of the user and from the database.
     *
     * @param message The message to delete.
     */
    public void deleteMessage(final Message message) {
        Database.getData().deleteMessage(message.getId());
    }
}



