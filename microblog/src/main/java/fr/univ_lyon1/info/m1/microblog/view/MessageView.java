package fr.univ_lyon1.info.m1.microblog.view;

import fr.univ_lyon1.info.m1.microblog.controller.MessageViewController;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.VBox;
import java.util.UUID;

/**
 * MessageView class.
 * <p>
 * It is the view of a message.
 */
public class MessageView extends VBox {
    private final MessageViewController controller;

    private Button bookmarkButton;
    private Label userAndDate;
    private Button followButton;
    private Label bookmarkSize;
    private Label score;
    private Button deleteButton;

    static final String MSG_STYLE =
                      "-fx-background-color: white; "
                    + "-fx-border-color: black; "
                    + "-fx-border-width: 1;"
                    + "-fx-border-radius: 10px;"
                    + "-fx-background-radius: 10px;"
                    + "-fx-padding: 8px;"
                    + "-fx-margin: 5px;";


    /**
     * Constructor.
     *
     */
    public MessageView(final MessageViewController controller) {
        this.controller = controller;
        this.setStyle(MSG_STYLE);

        HBox top = createTopSection();
        HBox mid = createMiddleSection();
        HBox bot = createBottomSection();

        this.getChildren().addAll(top, mid, bot);
        this.refresh();
    }


    private HBox createTopSection() {
        HBox top = new HBox();
        top.setAlignment(Pos.TOP_LEFT);
        top.setSpacing(10);

        userAndDate = new Label();
        followButton = createFollowButton();
        HBox buttonBox = createButtonBox();

        if (followButton != null) {
            top.getChildren().add(followButton);
        }

        top.getChildren().addAll(userAndDate, buttonBox);


        return top;
    }

    private HBox createMiddleSection() {
        HBox mid = new HBox();
        mid.setAlignment(Pos.CENTER_LEFT);
        mid.setPadding(new Insets(10, 0, 10, 0));

        Label messageText = new Label(controller.getMessage().getContent().getContent());
        messageText.setWrapText(true);

        mid.getChildren().add(messageText);
        return mid;
    }

    private HBox createBottomSection() {
        HBox bot = new HBox();
        bot.setAlignment(Pos.BOTTOM_LEFT);
        bot.setSpacing(5);
        bot.setPadding(new Insets(10, 0, 0, 0));

        bookmarkSize = new Label();
        score = new Label();

        bot.getChildren().addAll(bookmarkSize, score);
        return bot;
    }

    private Button createFollowButton() {
        if (!controller.isFromCurrentUser()) {
            Button followButton = new Button();
            UUID userId = controller.getMessage().getData().getUserId();
            followButton.setOnAction(e -> controller.followUser(userId));
            return followButton;
        }

        return null;
    }

    private HBox createButtonBox() {
        HBox buttonBox = new HBox();
        buttonBox.setAlignment(Pos.TOP_RIGHT);
        HBox.setHgrow(buttonBox, Priority.ALWAYS);

        bookmarkButton = new Button();
        bookmarkButton.setOnAction(e -> controller.bookmarkMessage());

        buttonBox.getChildren().add(bookmarkButton);

        if (controller.isFromCurrentUser()) {
            deleteButton = new Button();
            deleteButton.setOnAction(e -> controller.deleteMessage());
            buttonBox.getChildren().add(deleteButton);
        }

        return buttonBox;
    }


    /**
     * Refresh the view.
     *
     * <p>
     * Update the view of the message.
     * Not used cause score is not updated.
     *
     */
    public void refresh() {
        bookmarkButton.setText(controller.isBookmarkedByCurrentUser() ? "⭐" : "Click to bookmark");
        bookmarkSize.setText("B:" + controller.getBookmarkSize());
        score.setText("S:" + controller.getScore());

        if (followButton != null) {
            followButton.setText(controller.isFollowed(
                    controller.getMessage().getData().getUserId()) ? "Unfollow" : "Follow");
        }

        if (deleteButton != null) {
            deleteButton.setText("x");
        }

        userAndDate.setText(controller.getUserAndDateText());
    }
}
