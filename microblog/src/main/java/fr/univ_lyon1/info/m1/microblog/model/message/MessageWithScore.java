package fr.univ_lyon1.info.m1.microblog.model.message;

/**
 * Decorator Message class.
 * <p>
 * It contains a message and a score.
 */
public class MessageWithScore {
    private final Message message;
    private int score;

    /**
     * Constructor.
     *
     * @param message The message.
     */
    public MessageWithScore(final Message message) {
        this.message = message;
    }

    public Message getMessage() {
        return message;
    }

    public int getScore() {
        return score;
    }

    public void setScore(final int score) {
        this.score = score;
    }

}
