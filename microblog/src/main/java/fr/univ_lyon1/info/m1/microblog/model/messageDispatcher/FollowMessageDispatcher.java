package fr.univ_lyon1.info.m1.microblog.model.messageDispatcher;

import fr.univ_lyon1.info.m1.microblog.model.User;
import fr.univ_lyon1.info.m1.microblog.model.message.Message;
import fr.univ_lyon1.info.m1.microblog.model.message.MessageData;
import fr.univ_lyon1.info.m1.microblog.model.message.MessageWithScore;

import java.util.Comparator;
import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Dispatches messages to followers according to their followings.
 */
public class FollowMessageDispatcher extends MessageDispatcher {

    /**
     * Constructor.
     */
    public FollowMessageDispatcher() {
        super();
    }

    @Override
    protected List<MessageWithScore> arrangeList(final int size, final int scoreThreshold,
                                                 final User user) {
        return getMessageList()
                .stream()
                .filter(mwd -> user.isFollowing(mwd.getMessage().getData().getUserId()))
                .filter(mws -> mws.getScore() >= scoreThreshold)
                .sorted(Comparator.comparingInt(MessageWithScore::getScore).reversed())
                .collect(Collectors.toList());
    }

    @Override
    public int computeScoring(final Message message, final User user) {
        int score = 0;
        MessageData md = message.getData();

        Date now = new Date();
        Date msgDate = md.getRawDate();
        long diffMs = Math.abs(now.getTime() - msgDate.getTime());
        score += scorePerTimeStamp(diffMs);

        return score;

    }


}
