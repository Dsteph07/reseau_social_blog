package fr.univ_lyon1.info.m1.microblog.view;

import fr.univ_lyon1.info.m1.microblog.controller.UserInputController;
import javafx.scene.control.Button;
import javafx.scene.control.ChoiceBox;
import javafx.scene.control.Spinner;
import javafx.scene.control.SpinnerValueFactory;
import javafx.scene.control.TextArea;
import javafx.scene.layout.HBox;

/**
 * UserInputArea class.
 * <p>
 * Represents the view of the user input area.
 * Situated at the bottom of the window.
 * It contains a text area to write a message, a publish button,
 * a choice box to select the strategy, a spinner to set the score threshold
 */
public class UserInputArea extends HBox {
    private final UserInputController controller;

    /**
     * Constructor.
     *
     * @param controller The controller.
     */
    public UserInputArea(final UserInputController controller) {
        this.controller = controller;

        TextArea textArea = messageArea();
        this.getChildren()
            .addAll(textArea, publishButton(textArea), choiceBox(), scoreThresholdSpinner());
    }

    private TextArea messageArea() {
        TextArea textArea = new TextArea();
        textArea.setMaxSize(200, 150);
        return textArea;
    }

    private Button publishButton(final TextArea textArea) {
        Button publishButton = new Button("Publish");
        publishButton.setOnAction(e -> {
            controller.publishMessage(textArea.getText());
            textArea.clear();
        });
        return publishButton;
    }

    private ChoiceBox<String> choiceBox() {
        ChoiceBox<String> choiceBox = new ChoiceBox<>();
        choiceBox.setValue("ScoreBased");
        choiceBox.getItems().addAll("ScoreBased", "WordBased", "Follow", "Pertinent");
        choiceBox.setOnAction(e -> controller.updateStrategy(choiceBox.getValue()));

        return choiceBox;
    }

    private Spinner<Integer> scoreThresholdSpinner() {
        Spinner<Integer> scoreThresholdSpinner = new Spinner<>();
        scoreThresholdSpinner.setValueFactory(
                new SpinnerValueFactory.IntegerSpinnerValueFactory(0, Integer.MAX_VALUE, 0, 1));
        scoreThresholdSpinner.valueProperty().addListener(
                (observable, oldValue, newValue) -> controller.updateScoreThreshold(newValue));
        return scoreThresholdSpinner;
    }


}
