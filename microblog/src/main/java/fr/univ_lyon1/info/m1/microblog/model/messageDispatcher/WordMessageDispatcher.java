package fr.univ_lyon1.info.m1.microblog.model.messageDispatcher;

import fr.univ_lyon1.info.m1.microblog.model.User;
import fr.univ_lyon1.info.m1.microblog.model.database.Database;
import fr.univ_lyon1.info.m1.microblog.model.message.Message;

import java.util.HashSet;
import java.util.Set;

/**
 * Dispatches messages to followers according to the words used in the messages.
 * The score is computed based on the number of commonly used words in the user's messages.
 */
public class WordMessageDispatcher extends MessageDispatcher {

    private static final int SCORE_PER_COMMONLY_USED_WORD = 5;
    private static final int SCORE_IF_USER_MESSAGE = 1;
    private Set<String> userMessagesWords;

    /**
     * Constructor.
     */
    public WordMessageDispatcher() {
        super();
    }

    @Override
    public void computeScoring(final User user) {
        Set<String> userMessagesContent = Database.getData()
                                                  .getMessagesContentByUserId(user.getId());
        userMessagesWords = new HashSet<>();

        for (String userMessage : userMessagesContent) {
            String[] messageWords = userMessage.split("\\s+");
            for (String word : messageWords) {
                if (word.length() > 3) {
                    userMessagesWords.add(word.toLowerCase());
                }
            }
        }

        getMessageList().forEach(mws -> {
            Message message = mws.getMessage();
            int score = computeScoring(message, user);
            mws.setScore(score);
        });
    }

    @Override
    public int computeScoring(final Message message, final User user) {
        if (message.getData().getUserId() == user.getId()) {
            return SCORE_IF_USER_MESSAGE;
        }

        String messageContent = message.getContent().getContent();
        String[] messageWords = messageContent.split("\\s+");

        int score = 0;
        for (String word : messageWords) {
            if (userMessagesWords.contains(word.toLowerCase())) {
                score += SCORE_PER_COMMONLY_USED_WORD;
            }
        }

        return score;
    }

    int getScorePerCommonlyUsedWord() {
        return SCORE_PER_COMMONLY_USED_WORD;
    }

    int getScoreIfUserMessage() {
        return SCORE_IF_USER_MESSAGE;
    }
}
