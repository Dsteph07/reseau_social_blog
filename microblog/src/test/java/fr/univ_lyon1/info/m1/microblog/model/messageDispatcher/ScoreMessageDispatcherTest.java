package fr.univ_lyon1.info.m1.microblog.model.messageDispatcher;

import fr.univ_lyon1.info.m1.microblog.model.User;
import fr.univ_lyon1.info.m1.microblog.model.message.Message;
import fr.univ_lyon1.info.m1.microblog.model.message.MessageContent;
import fr.univ_lyon1.info.m1.microblog.model.message.MessageData;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.util.Date;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.when;

class ScoreMessageDispatcherTest {

    private ScoreMessageDispatcher dispatcher;
    private User user1;
    private User user2;
    private Message message1;

    @BeforeEach
    void setUp() {
        dispatcher = new ScoreMessageDispatcher();
        user1 = new User("user1", "1234");
        user2 = new User("user2", "1234");
        MessageContent content1 = new MessageContent("content1");
        message1 = new Message(user1.getId(), content1);

    }

    @Test
    void testComputeScoringBookmarksOnly() {
        message1.getData().addBookmarkedID(user1.getId());
        message1.getData().addBookmarkedID(user2.getId());

        // Act
        int score = dispatcher.computeScoring(message1, user2);

        //expected score for user2 taking in account recency and bookmarks
        Date now = new Date();
        Date msgDate = message1.getData().getRawDate();
        long diff = now.getTime() - msgDate.getTime();
        int expectedScore =
                dispatcher.getScorePerBookmark() * 2 + MessageDispatcher.scorePerTimeStamp(
                diff); // Score for user2 who didn't create the message

        //Assert
        assertEquals(expectedScore, score, "Score should only account for bookmarks");
        message1.getData().removeBookmarkedID(user1.getId());
        message1.getData().removeBookmarkedID(user2.getId());
    }

    @Test
    void testComputeScoringUserMessageOnly() {
        // Arrange


        // Act
        int score1 = dispatcher.computeScoring(message1, user1);
        int score2 = dispatcher.computeScoring(message1, user2);

        //expected score for user1 and user2 taking into account recency and possession
        Date now = new Date();
        Date msgDate = message1.getData().getRawDate();
        int expectedScore1 =
                dispatcher.getScoreIfUserMessage() + MessageDispatcher.scorePerTimeStamp(
                now.getTime() - msgDate.getTime());
        int expectedScore2 = MessageDispatcher.scorePerTimeStamp(now.getTime() - msgDate.getTime());
        // Assert
        assertEquals(expectedScore1, score1,
                "Score should account for user's own message and recency");
        assertEquals(expectedScore2, score2,
                "Score should account for recency as this isn't this user's message");
    }

    @Test
    void testComputeScoringRecencyOnly() {
        MessageContent emptyContent = new MessageContent("");
        Date now = new Date();

        // Define messages with specific time differences
        Message lessThanOneMinute = createMockMessage(user1, emptyContent,
                new Date(now.getTime() - 30 * 1000)); // 30 seconds ago
        Message lessThanFiveMinutes = createMockMessage(user1, emptyContent,
                new Date(now.getTime() - 4 * 60 * 1000)); // 4 minutes ago
        Message lessThanTwentyMinutes = createMockMessage(user1, emptyContent,
                new Date(now.getTime() - 15 * 60 * 1000)); // 15 minutes ago
        Message lessThanOneHour = createMockMessage(user1, emptyContent,
                new Date(now.getTime() - 50 * 60 * 1000)); // 50 minutes ago
        Message lessThanOneDay = createMockMessage(user1, emptyContent,
                new Date(now.getTime() - 12 * 60 * 60 * 1000)); // 12 hours ago
        Message moreThanOneDay = createMockMessage(user1, emptyContent,
                new Date(now.getTime() - 2 * 24 * 60 * 60 * 1000)); // 2 days ago

        // Act & Assert
        assertEquals(10, dispatcher.computeScoring(lessThanOneMinute, user2),
                "Score should be 10 for a message less than 1 minute ago");
        assertEquals(9, dispatcher.computeScoring(lessThanFiveMinutes, user2),
                "Score should be 9 for a message less than 5 minutes ago");
        assertEquals(7, dispatcher.computeScoring(lessThanTwentyMinutes, user2),
                "Score should be 7 for a message less than 20 minutes ago");
        assertEquals(5, dispatcher.computeScoring(lessThanOneHour, user2),
                "Score should be 5 for a message less than 1 hour ago");
        assertEquals(3, dispatcher.computeScoring(lessThanOneDay, user2),
                "Score should be 3 for a message less than 1 day ago");
        assertEquals(1, dispatcher.computeScoring(moreThanOneDay, user2),
                "Score should be 1 for a message more than 1 day ago");
    }

    private Message createMockMessage(final User user, final MessageContent mc, final Date date) {
        MessageContent content = mc;
        MessageData data = Mockito.mock(MessageData.class);
        when(data.getUserId()).thenReturn(user.getId());
        when(data.getRawDate()).thenReturn(date);

        Message message = Mockito.mock(Message.class);
        when(message.getData()).thenReturn(data);
        when(message.getContent()).thenReturn(content);

        return message;
    }

}
