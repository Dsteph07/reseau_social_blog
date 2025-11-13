package fr.univ_lyon1.info.m1.microblog.model.messageDispatcher;

import fr.univ_lyon1.info.m1.microblog.model.User;
import fr.univ_lyon1.info.m1.microblog.model.message.Message;
import fr.univ_lyon1.info.m1.microblog.model.message.MessageData;

import java.util.Date;

/**
 * Dispatches messages to followers according to their score.
 * The score is computed based on the number of bookmarks and the time of the message.
 */
public class ScoreMessageDispatcher extends MessageDispatcher {

    private static final int SCORE_PER_BOOKMARK = 10;
    private static final int SCORE_IF_USER_MESSAGE = 5;

    /**
     * Constructor.
     */
    public ScoreMessageDispatcher() {
        super();
    }

    @Override
    public int computeScoring(final Message message, final User user) {
        int score = 0;

        MessageData md = message.getData();

        // Bookmark additional score
        score += md.getBookmarkedIDs().size() * SCORE_PER_BOOKMARK;

        // If its user's message
        if (message.getData().getUserId().equals(user.getId())) {
            score += SCORE_IF_USER_MESSAGE;
        }

        // Recent message scoring
        Date now = new Date();
        Date msgDate = md.getRawDate();
        long diffMs = Math.abs(now.getTime() - msgDate.getTime());
        score += scorePerTimeStamp(diffMs);

        return score;
    }

    public int getScorePerBookmark() {
        return SCORE_PER_BOOKMARK;
    }

    public int getScoreIfUserMessage() {
        return SCORE_IF_USER_MESSAGE;
    }
}
