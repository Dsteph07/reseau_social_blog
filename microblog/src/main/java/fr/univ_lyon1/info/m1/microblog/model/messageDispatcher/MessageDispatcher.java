package fr.univ_lyon1.info.m1.microblog.model.messageDispatcher;

import fr.univ_lyon1.info.m1.microblog.model.User;
import fr.univ_lyon1.info.m1.microblog.model.database.Database;
import fr.univ_lyon1.info.m1.microblog.model.message.Message;
import fr.univ_lyon1.info.m1.microblog.model.message.MessageWithScore;

import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Abstract class for Message dispatcher.
 * Dispatches messages to followers according to a strategy.
 * The strategy is implemented in the concrete classes.
 */
public abstract class MessageDispatcher {
    private List<MessageWithScore> messageList;

    protected MessageDispatcher() {
    }

    public List<MessageWithScore> getMessageList() {
        return messageList;
    }

    static int scorePerTimeStamp(final long diffMs) {
        if (diffMs < 60000) {               // Less than a minute
            return 10;
        } else if (diffMs < 300000) {        // Less than 5 minutes
            return 9;
        } else if (diffMs < 1200000) {       // Less than 20 minutes
            return 7;
        } else if (diffMs < 3600000) {       // Less than an hour
            return 5;
        } else if (diffMs < 86400000) {      // Less than a day
            return 3;
        } else {                             // More than a day
            return 1;
        }
    }

    /**
     * Get messages for a user.
     *
     * @param user           The user
     * @param size           The number of messages to get
     * @param scoreThreshold The minimum score for a message to be included
     * @return The list of messages
     */
    public List<MessageWithScore> get(final User user, final int size, final int scoreThreshold) {
        messageList = Database.getData()
                              .copyAllMessages()
                              .stream()
                              .map(MessageWithScore::new)
                              .collect(Collectors.toList());

        computeScoring(user);

        return arrangeList(size, scoreThreshold, user);
    }

    protected List<MessageWithScore> arrangeList(final int size, final int scoreThreshold,
                                                 final User user) {
        return messageList.stream()
                          .filter(mws -> mws.getScore() >= scoreThreshold)
                          .sorted(Comparator.comparingInt(MessageWithScore::getScore).reversed())
                          .limit(size)
                          .collect(Collectors.toList());
    }

    protected void computeScoring(final User user) {
        messageList.forEach(mws -> {
            Message message = mws.getMessage();
            int score = computeScoring(message, user);
            mws.setScore(score);
        });
    }

    protected abstract int computeScoring(Message message, User user);
}
