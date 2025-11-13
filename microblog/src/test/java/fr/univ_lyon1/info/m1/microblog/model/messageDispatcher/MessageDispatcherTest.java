package fr.univ_lyon1.info.m1.microblog.model.messageDispatcher;

import fr.univ_lyon1.info.m1.microblog.model.User;
import fr.univ_lyon1.info.m1.microblog.model.message.Message;
import fr.univ_lyon1.info.m1.microblog.model.message.MessageContent;
import org.junit.jupiter.api.BeforeEach;

import java.util.ArrayList;
import java.util.List;

class MessageDispatcherTest {

    private User testUser;
    private MessageDispatcher dispatcher;
    private List<Message> mockDatabaseMessages;

    @BeforeEach
    void setUp() {
        testUser = new User("testUser", "testPassword");
        dispatcher = new MessageDispatcher() {
            @Override
            protected int computeScoring(final Message message, final User user) {
                return 0;
            }
        };

        // Manually populate a mock database of messages
        mockDatabaseMessages = new ArrayList<>();
        MessageContent content1 = new MessageContent("content1");
        mockDatabaseMessages.add(new Message(testUser.getId(), content1));
        MessageContent content2 = new MessageContent("content2");
        mockDatabaseMessages.add(new Message(testUser.getId(), content2));
        MessageContent content3 = new MessageContent("content3");
        mockDatabaseMessages.add(new Message(testUser.getId(), content3));
        MessageContent content4 = new MessageContent("content4");
        mockDatabaseMessages.add(new Message(testUser.getId(), content4));
        MessageContent content5 = new MessageContent("content5");
        mockDatabaseMessages.add(new Message(testUser.getId(), content5));
        MessageContent content6 = new MessageContent("content6");
        mockDatabaseMessages.add(new Message(testUser.getId(), content6));
    }

}
