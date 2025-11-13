package fr.univ_lyon1.info.m1.microblog.model.database;

import fr.univ_lyon1.info.m1.microblog.model.User;
import fr.univ_lyon1.info.m1.microblog.model.message.Message;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Set;
import java.util.UUID;

/**
 * Data class.
 *
 * <p>
 * Contains the data of the application.
 * Data is stored in two LinkedHashMaps:
 * - messagesMap: a map of all the messages
 * - usersMap: a map of all the users
 */
public class Data {
    private final LinkedHashMap<UUID, Message> messagesMap;
    private final LinkedHashMap<UUID, User> usersMap;

    Data() {
        messagesMap = new LinkedHashMap<>();
        usersMap = new LinkedHashMap<>();
    }

    public LinkedHashMap<UUID, Message> getMessagesMap() {
        return messagesMap;
    }

    public LinkedHashMap<UUID, User> getUsersMap() {
        return usersMap;
    }

    /**
     * Add a user to the database.
     *
     * @param user the user to add
     */
    public void addUser(final User user) {
        usersMap.put(user.getId(), user);
    }

    /**
     * Add a message to the database.
     *
     * @param message the message to add
     */
    public void addMessage(final Message message) {
        messagesMap.put(message.getId(), message);
        User user = usersMap.get(message.getData().getUserId());
        user.getMessageIds().add(message.getId());
    }

    /**
     * Delete a message from the database.
     *
     * @param uuid the UUID of the message to delete
     * @apiNote If the message is not found, nothing happens
     */
    public void deleteMessage(final UUID uuid) {
        Message msg = messagesMap.get(uuid);
        UUID userId = msg.getData().getUserId();
        User user = usersMap.get(userId);
        user.getMessageIds().remove(uuid);
        messagesMap.remove(uuid);
    }

    /**
     * Get the user from its login and password.
     * If the user is not found, a new user is created with the given login and password.
     *
     * @param login    the login
     * @param password the password
     * @return the user
     */
    public User getUser(final String login, final String password) {
        for (final User user : usersMap.values()) {
            if (user.getLogin().equals(login) && user.getPassword().equals(password)) {
                return user;
            }
        }

        User newUser = new User(login, password);
        addUser(newUser);
        return newUser;
    }

    /**
     * Get the login of a user from its UUID.
     *
     * @param uuid the UUID of the user
     * @return the login of the user or "?" if the user is not found
     */
    public String getUserLogin(final UUID uuid) {
        if (usersMap.containsKey(uuid)) {
            return usersMap.get(uuid).getLogin();
        }

        return null;
    }

    /**
     * Get the content of all the message from a user UUID.
     *
     * @param userId the UUID of the user
     * @return A set of all the messages content from the user
     */
    public Set<String> getMessagesContentByUserId(final UUID userId) {
        final User user = usersMap.get(userId);
        Set<String> userMessages = new HashSet<>();
        if (user != null) {
            for (UUID messageId : user.getMessageIds()) {
                userMessages.add(messagesMap.get(messageId).getContent().getContent());
            }
        }

        return userMessages;
    }

    /**
     * Copy all the messages from the database.
     *
     * @return a freshly created list of all the messages from the database
     */
    public List<Message> copyAllMessages() {
        return new ArrayList<>(messagesMap.values());
    }

    /**
     * Get the number of users that follow a user.
     *
     * @param userId the UUID of the user to check
     * @return the number of users that follow the user
     */
    public int getUserFollowCount(final UUID userId) {
        return (int) usersMap.values().stream().filter(user -> user.isFollowing(userId)).count();
    }
}
