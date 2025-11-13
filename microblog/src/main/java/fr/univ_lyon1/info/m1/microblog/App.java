package fr.univ_lyon1.info.m1.microblog;

import fr.univ_lyon1.info.m1.microblog.model.Y;
import fr.univ_lyon1.info.m1.microblog.model.database.Database;
import fr.univ_lyon1.info.m1.microblog.view.JfxView;
import javafx.application.Application;
import javafx.stage.Stage;

/**
 * Main class for the application (structure imposed by JavaFX).
 */
public class App extends Application {

    @Override
    public void start(final Stage stage) {
        new JfxView(new Y("Toto", "1234"), stage, 600, 600);
        new JfxView(new Y("Titi", "1234"), new Stage(), 600, 600);
    }

    /**
     * Entry point.
     */
    public static void main(final String[] args) {
        Database.createFromFile("./res/Database.json");
        Application.launch(args);
        Database.saveToFile("./res/Database.json");
    }
}
