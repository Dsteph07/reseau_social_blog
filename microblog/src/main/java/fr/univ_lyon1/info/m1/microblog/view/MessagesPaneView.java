package fr.univ_lyon1.info.m1.microblog.view;

import fr.univ_lyon1.info.m1.microblog.controller.MessageViewController;
import fr.univ_lyon1.info.m1.microblog.controller.MessagesPaneController;
import fr.univ_lyon1.info.m1.microblog.model.message.MessageWithScore;
import javafx.scene.control.ScrollPane;
import javafx.scene.layout.VBox;

import java.beans.PropertyChangeEvent;

/**
 * MessagesPaneView class.
 *
 * <p>
 * Represents the view of the messages. (ScrollPane)
 */
public class MessagesPaneView extends VBox {
    private final MessagesPaneController controller;
    private final VBox messages;

    /**
     * Constructor.
     *
     * @param controller The controller for this view.
     * @param width      The width of the view.
     * @param height     The height of the view.
     */
    public MessagesPaneView(final MessagesPaneController controller,
                            final int width,
                            final int height) {
        this.controller = controller;

        this.messages = new VBox(10);
        this.messages.setMaxWidth(width - 2);
        this.messages.setMinWidth(width - 2);

        ScrollPane scrollPane = new ScrollPane();
        scrollPane.setMaxHeight(height - 200);
        scrollPane.setMinHeight(height - 200);
        scrollPane.setContent(messages);

        this.getChildren().add(scrollPane);

        this.controller.addViewUpdateListener(this::refresh);
        this.controller.addSingleViewUpdateListener(this::refresh);

        // Initial refresh
        refresh(null);
    }

    /**
     * Refresh the view.
     *
     * @param evt The event that triggered the refresh.
     */
    public void refresh(final PropertyChangeEvent evt) {
        messages.getChildren().clear();
        for (MessageWithScore mws : controller.getMessages()) {
            messages.getChildren().add(
                    new MessageView(
                            new MessageViewController(controller.getModel(), mws)
                    )
            );
        }
    }
}
