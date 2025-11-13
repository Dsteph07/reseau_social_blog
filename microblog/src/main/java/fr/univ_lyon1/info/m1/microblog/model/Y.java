package fr.univ_lyon1.info.m1.microblog.model;

import fr.univ_lyon1.info.m1.microblog.model.database.Database;
import fr.univ_lyon1.info.m1.microblog.model.message.Message;
import fr.univ_lyon1.info.m1.microblog.model.message.MessageContent;
import fr.univ_lyon1.info.m1.microblog.model.message.MessageWithScore;
import fr.univ_lyon1.info.m1.microblog.model.messageDispatcher.FollowMessageDispatcher;
import fr.univ_lyon1.info.m1.microblog.model.messageDispatcher.MessageDispatcher;
import fr.univ_lyon1.info.m1.microblog.model.messageDispatcher.PertinentMessageDispatcher;
import fr.univ_lyon1.info.m1.microblog.model.messageDispatcher.ScoreMessageDispatcher;
import fr.univ_lyon1.info.m1.microblog.model.messageDispatcher.WordMessageDispatcher;

import java.beans.PropertyChangeListener;
import java.beans.PropertyChangeSupport;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.UUID;

/**
 * Y class.
 * <p>
 * Its link to a user
 * Essentially, contains a list of messages that are displayed to the user.
 */
public class Y {

    private static final PropertyChangeSupport OBSERVERS = new PropertyChangeSupport(Y.class);

    private final User user;
    private List<MessageWithScore> displayedMessages;
    private MessageDispatcher messageDispatcher;
    private int scoreThreshold;

    private static final Map<String, MessageDispatcher> STRATEGIES = Map.of(
            "Follow", new FollowMessageDispatcher(),
            "ScoreBased", new ScoreMessageDispatcher(),
            "WordBased", new WordMessageDispatcher(),
            "Pertinent", new PertinentMessageDispatcher()
    );


    /**
     * Constructor.
     *
     * @param login    The login of the user.
     * @param password The password of the user.
     */
    public Y(final String login, final String password) {
        this.user = Database.getData().getUser(login, password);
        this.messageDispatcher = new ScoreMessageDispatcher();
        this.scoreThreshold = 0;
        this.displayedMessages = new ArrayList<>();
        displayedMessages = messageDispatcher.get(user, 30, scoreThreshold);
        refreshAllEvent();
    }

    public User getUser() {
        return user;
    }

    public UUID getUserId() {
        return user.getId();
    }

    /**
     * Get the messages to display.
     *
     * <p>
     * Updates the list of messages to display according to the strategy.
     *
     * @return The messages to display.
     */
    public List<MessageWithScore> getMessages() {
        displayedMessages = messageDispatcher.get(user, 30, scoreThreshold);
        return displayedMessages;
    }

    public void setStrategy(final MessageDispatcher strategy) {
        this.messageDispatcher = strategy;
    }

    /**
     * Add a property change listener.
     *
     * @param name     The name of the property to listen to.
     * @param listener The listener.
     */
    public void addPropertyChangeListener(final String name,
                                          final PropertyChangeListener listener) {
        OBSERVERS.addPropertyChangeListener(name, listener);
    }

    /**
     * Remove a property change listener.
     *
     * @param name     The name of the property to listen to.
     * @param listener The listener.
     */
    public void removePropertyChangeListener(final String name,
                                             final PropertyChangeListener listener) {
        OBSERVERS.removePropertyChangeListener(name, listener);
    }

    /**
     * Refresh all views.
     * <p>
     * Notify all observers that the view should be updated by using the "allViewsUpdate" property.
     */
    public void refreshAllEvent() {
        OBSERVERS.firePropertyChange("allViewsUpdate", null, null);
    }

    /**
     * Refresh a single view.
     * <p>
     * Notify all observers that only one view should be updated by using the "singleViewUpdate"
     * + this property.
     */
    public void refreshSingleEvent() {
        OBSERVERS.firePropertyChange("singleViewUpdate" + this, null, null);
    }

    /**
     * Set the score threshold.
     *
     * <p>
     * The score threshold is the minimum score for a message to be displayed.
     * Update only the view of the user.
     *
     * @param scoreThreshold The score threshold.
     */
    public void setScoreThreshold(final int scoreThreshold) {
        this.scoreThreshold = scoreThreshold;
        refreshSingleEvent();
    }

    /**
     * Publish a message.
     *
     * <p>
     * The user of the model publishes a message with the given content and updates all views.
     *
     * @param messageContent The content of the message.
     */
    public void publishMessage(final MessageContent messageContent) {
        user.publishMessage(messageContent);
        refreshAllEvent();
    }

    /**
     * Delete a message.
     *
     * <p>
     * The user of the model deletes a message and updates all views.
     *
     * @param message The message to delete.
     */
    public void deleteMessage(final Message message) {
        user.deleteMessage(message);
        refreshAllEvent();
    }

    /**
     * Bookmark / UnBookmark a message according to the state of the bookmark.
     *
     * @param message The message to bookmark.
     */
    public void bookmarkEvent(final Message message) {
        if (message.getData().isBookmarkedBy(user.getId())) {
            message.getData().removeBookmarkedID(user.getId());
        } else {
            message.getData().addBookmarkedID(user.getId());
        }
        refreshAllEvent();
    }

    /**
     * Follow / Unfollow a user according to the state of the follow.
     *
     * @param userId The id of the user to follow.
     */
    public void followEvent(final UUID userId) {
        if (user.isFollowing(userId)) {
            user.unfollow(userId);
        } else {
            user.follow(userId);
        }
        refreshAllEvent();
    }

    /**
     * Update the strategy of the model using the strategy name and the STRATEGIES map.
     *
     * <p>
     * Only update the view of the user.
     *
     * @param strategy The strategy to update.
     */
    public void updateStrategy(final String strategy) {
        if (STRATEGIES.containsKey(strategy)) {
            setStrategy(STRATEGIES.get(strategy));
        }
        refreshSingleEvent();
    }
}
