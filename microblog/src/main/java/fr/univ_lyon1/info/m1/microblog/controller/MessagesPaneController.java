package fr.univ_lyon1.info.m1.microblog.controller;

import fr.univ_lyon1.info.m1.microblog.model.Y;
import fr.univ_lyon1.info.m1.microblog.model.message.MessageWithScore;

import java.beans.PropertyChangeListener;
import java.util.List;

/**
 * Controller for the messages pane.
 */
public class MessagesPaneController {
    private final Y model;

    /**
     * Constructor.
     * @param model The model.
     */
    public MessagesPaneController(final Y model) {
        this.model = model;
    }

    public List<MessageWithScore> getMessages() {
        return model.getMessages();
    }

    public Y getModel() {
        return model;
    }

    /**
     * Add a listener for the all views update.
     * @param listener The listener to add.
     */
    public void addViewUpdateListener(final PropertyChangeListener listener) {
        model.addPropertyChangeListener("allViewsUpdate", listener);
    }

    /**
     * Add a listener for the single view update.
     * @param listener The listener to add.
     */
    public void addSingleViewUpdateListener(final PropertyChangeListener listener) {
        model.addPropertyChangeListener("singleViewUpdate" + model, listener);
    }
}
