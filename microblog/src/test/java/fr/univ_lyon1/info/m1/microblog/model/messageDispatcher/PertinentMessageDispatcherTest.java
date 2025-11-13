package fr.univ_lyon1.info.m1.microblog.model.messageDispatcher;

import fr.univ_lyon1.info.m1.microblog.model.User;
import fr.univ_lyon1.info.m1.microblog.model.database.Database;
import fr.univ_lyon1.info.m1.microblog.model.message.Message;
import fr.univ_lyon1.info.m1.microblog.model.message.MessageContent;
import fr.univ_lyon1.info.m1.microblog.model.message.MessageWithScore;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

class PertinentMessageDispatcherTest {

    private MessageDispatcher dispatcher;
    private User user1;
    private Message message1;
    private Message message2;
    private Message message3;

    void bookmarkMessage(final User user, final Message message) {
        message.getData().addBookmarkedID(user.getId());
    }

    void unbookmarkMessage(final User user, final Message message) {
        message.getData().removeBookmarkedID(user.getId());
    }

    @BeforeEach
    void setUp() throws InterruptedException {
        Database.createBlank();

        dispatcher = new PertinentMessageDispatcher();
        user1 = new User("user1", "1234");
        User user2 = new User("user2", "1234");

        message1 = new Message(user1.getId(), new MessageContent("content1"));
        Thread.sleep(50); // Add time between messages to test ordering by date
        message2 = new Message(user1.getId(), new MessageContent("content2"));
        Thread.sleep(50);
        message3 = new Message(user2.getId(), new MessageContent("content3"));

        Database.getData().addUser(user1);
        Database.getData().addUser(user2);

        Database.getData().addMessage(message1);
        Database.getData().addMessage(message2);
        Database.getData().addMessage(message3);
    }

    @Test
    void testComputeScoringBookmarksOnly() {
        bookmarkMessage(user1, message1);
        int scoreWhenBookmarked = dispatcher.computeScoring(message1, user1);

        unbookmarkMessage(user1, message1);
        int scoreWhenNotBookmarked = dispatcher.computeScoring(message1, user1);

        assertEquals(scoreWhenBookmarked, 1);
        assertEquals(scoreWhenNotBookmarked, 0);
    }

    @Test
    void testListOrderByScore() {
        bookmarkMessage(user1, message1);
        bookmarkMessage(user1, message3);

        List<MessageWithScore> messages = dispatcher.get(user1, 3, 0);

        // We expect message1 && message3 to be first because they are bookmarked
        // message1 has a higher score because it was created before message3
        assertEquals(messages.get(0).getMessage(), message3);
        assertEquals(messages.get(1).getMessage(), message1);
        assertEquals(messages.get(2).getMessage(), message2);
    }

    @Test
    void testListOrderByMostRecentDate() {
        bookmarkMessage(user1, message1);
        bookmarkMessage(user1, message2);
        bookmarkMessage(user1, message3);

        List<MessageWithScore> messages = dispatcher.get(user1, 3, 0);

        // We expect this order because message3 is the most recent
        assertEquals(messages.get(0).getMessage(), message3);
        assertEquals(messages.get(1).getMessage(), message2);
        assertEquals(messages.get(2).getMessage(), message1);
    }
}
