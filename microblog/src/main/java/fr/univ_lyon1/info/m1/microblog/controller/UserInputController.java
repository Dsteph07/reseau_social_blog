package fr.univ_lyon1.info.m1.microblog.controller;

import fr.univ_lyon1.info.m1.microblog.model.Y;
import fr.univ_lyon1.info.m1.microblog.model.message.MessageContent;

/**
 * Controller for the user input area.
 */
public class UserInputController {
    private final Y model;

    /**
     * Constructor.
     * @param model The model.
     */
    public UserInputController(final Y model) {
        this.model = model;
    }

    /**
     * Publish a message.
     * @param content The content of the message.
     */
    public void publishMessage(final String content) {
        if (content != null && !content.isEmpty()) {
            model.publishMessage(new MessageContent(content));
        }
    }

    /**
     * Update the strategy.
     * @param strategy The strategy to update.
     */
    public void updateStrategy(final String strategy) {
        model.updateStrategy(strategy);
    }

    /**
     * Update the score threshold.
     * @param threshold The threshold to update.
     */
    public void updateScoreThreshold(final int threshold) {
        model.setScoreThreshold(threshold);
    }
}
