package fr.univ_lyon1.info.m1.microblog.model.messageDispatcher;

import fr.univ_lyon1.info.m1.microblog.model.User;
import fr.univ_lyon1.info.m1.microblog.model.message.Message;
import fr.univ_lyon1.info.m1.microblog.model.message.MessageWithScore;

import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Pertinent message dispatcher.
 * Put bookmarked messages first.
 * Then sort by date.
 */
public class PertinentMessageDispatcher extends MessageDispatcher {

    @Override
    public List<MessageWithScore> arrangeList(final int size,
                                              final int scoreThreshold,
                                              final User user) {
        return getMessageList()
                .stream()
                .filter(mws -> mws.getScore() >= scoreThreshold)
                .sorted(Comparator.comparingInt(MessageWithScore::getScore).reversed()
                .thenComparing(mws -> mws.getMessage().getData().getRawDate(),
                        Comparator.reverseOrder())) // Most recent first
                .limit(size)
                .collect(Collectors.toList());
    }

    @Override
    protected int computeScoring(final Message message, final User user) {
        if (message.getData().getBookmarkedIDs().contains(user.getId())) {
            return 1;
        }

        return 0;
    }
}
