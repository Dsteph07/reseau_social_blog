package fr.univ_lyon1.info.m1.microblog.view;

import fr.univ_lyon1.info.m1.microblog.controller.MessagesPaneController;
import fr.univ_lyon1.info.m1.microblog.controller.UserInputController;
import fr.univ_lyon1.info.m1.microblog.model.Y;
import javafx.scene.Scene;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

/**
 * Main class of the View (GUI) of the application.
 */
public class JfxView {

    /**
     * Main view of the application.
     */
    public JfxView(final Y model, final Stage stage, final int width, final int height) {
        VBox root = new VBox();

        root.getChildren().add(
                new MessagesPaneView(new MessagesPaneController(model), width, height));
        root.getChildren().add(new UserInputArea(new UserInputController(model)));

        final Scene scene = new Scene(root, width, height);
        stage.setTitle("Y Microblogging - " + model.getUser().getLogin());
        stage.setScene(scene);
        stage.show();
    }
}
