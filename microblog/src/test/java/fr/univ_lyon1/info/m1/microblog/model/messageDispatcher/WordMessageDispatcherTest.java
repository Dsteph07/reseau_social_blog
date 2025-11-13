package fr.univ_lyon1.info.m1.microblog.model.messageDispatcher;

import fr.univ_lyon1.info.m1.microblog.model.User;
import fr.univ_lyon1.info.m1.microblog.model.database.Database;
import fr.univ_lyon1.info.m1.microblog.model.message.Message;
import fr.univ_lyon1.info.m1.microblog.model.message.MessageContent;
import fr.univ_lyon1.info.m1.microblog.model.message.MessageWithScore;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

class WordMessageDispatcherTest {
    private WordMessageDispatcher dispatcher;
    private User user1;
    private User user2;
    private Message msg1;
    private Message msg2;

    @BeforeEach
    void setUp() {
        user1 = new User("Lucas", "1234");
        user2 = new User("Thomas", "1234");
        msg1 = new Message(user1.getId(), new MessageContent("tree house school kid ball"));
        msg2 = new Message(user2.getId(), new MessageContent("tree house school"));


        Database.createBlank();
        Database.getData().addUser(user1);
        Database.getData().addUser(user2);
        Database.getData().addMessage(msg1);
        Database.getData().addMessage(msg2);
        dispatcher = new WordMessageDispatcher();

    }

    @AfterEach
    void tearDown() {
        Database.reset();
    }

    @Test
    void testComputeScoringUserOnly() {
        dispatcher.get(user1, 2, 30);
        dispatcher.computeScoring(user1);

        int expectedScoreMsg1 = dispatcher.getScoreIfUserMessage();
        int expectedScoreMsg2 = dispatcher.getScorePerCommonlyUsedWord() * 3;
        List<MessageWithScore> messageWithScoreList = dispatcher.getMessageList();

        assertEquals(expectedScoreMsg1, messageWithScoreList.get(0).getScore(),
                "Score should be equal to ScoreIfUserMessage");
        assertEquals(expectedScoreMsg2, messageWithScoreList.get(1).getScore(),
                "Score should be equal with ScorePerCommonlyWords * 3");
    }

    @Test
    void testComputeScoring() {
        int expectedScoreMsg1 = dispatcher.getScoreIfUserMessage();
        int expectedScoreMsg2 = dispatcher.getScorePerCommonlyUsedWord() * 3;

        dispatcher.get(user1, 2, 30);
        dispatcher.computeScoring(user1);
        assertEquals(expectedScoreMsg1, dispatcher.computeScoring(msg1, user1),
                "Score should be equal to ScoreIfUserMessage");
        assertEquals(expectedScoreMsg2, dispatcher.computeScoring(msg2, user1),
                "Score should be equal with ScorePerCommonlyWords * 3");
    }

}
