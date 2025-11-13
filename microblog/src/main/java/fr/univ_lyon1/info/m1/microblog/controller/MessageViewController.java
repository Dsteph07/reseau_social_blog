package fr.univ_lyon1.info.m1.microblog.controller;

import fr.univ_lyon1.info.m1.microblog.model.Y;
import fr.univ_lyon1.info.m1.microblog.model.database.Database;
import fr.univ_lyon1.info.m1.microblog.model.message.Message;
import fr.univ_lyon1.info.m1.microblog.model.message.MessageWithScore;

import java.util.UUID;

/**
 * Controller for the message view.
 */
public class MessageViewController {
    private final Y model;
    private final MessageWithScore messageWithScore;

    /**
     * Constructor.
     * @param model The model.
     * @param messageWithScore The message to display.
     */
    public MessageViewController(final Y model, final MessageWithScore messageWithScore) {
        this.model = model;
        this.messageWithScore = messageWithScore;
    }

    /**
     * Follow or unfollow a user according to the current state.
     * @param userId The id of the user to follow or unfollow.
     */
    public void followUser(final UUID userId) {
        model.followEvent(userId);
    }

    /**
     * Bookmark or unbookmark a message according to the current state.
     */
    public void bookmarkMessage() {
        model.bookmarkEvent(messageWithScore.getMessage());
    }

    /**
     * Delete the message (from the user's messages and from the database).
     */
    public void deleteMessage() {
        model.deleteMessage(messageWithScore.getMessage());
    }

    /**
     * Get a formatted string with :
     * - username
     * - number of followers
     * - date of the message.
     * @return The formatted string.
     */
    public String getUserAndDateText() {
        UUID userId = messageWithScore.getMessage().getData().getUserId();
        String username = Database.getData().getUserLogin(userId);
        String date = messageWithScore.getMessage().getData().getFormattedDate();
        int followCount = Database.getData().getUserFollowCount(userId);
        return (username + " [" + followCount + "] - " + date);
    }

    /**
     * Check if the user is followed by the current user.
     * @param userId The id of the user to check.
     * @return True if the user is followed, false otherwise.
     */
    public boolean isFollowed(final UUID userId) {
        return model.getUser().isFollowing(userId);
    }

    public boolean isFromCurrentUser() {
        return messageWithScore.getMessage().isFromUser(model.getUserId());
    }

    public boolean isBookmarkedByCurrentUser() {
        return messageWithScore.getMessage().getData().isBookmarkedBy(model.getUserId());
    }

    public int getBookmarkSize() {
        return messageWithScore.getMessage().getData().getBookmarkedSize();
    }

    public int getScore() {
        return messageWithScore.getScore();
    }

    public Message getMessage() {
        return messageWithScore.getMessage();
    }
}
