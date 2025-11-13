package fr.univ_lyon1.info.m1.microblog.model.database;

/**
 * Database class.
 * class that stores all the data of the application.
 * It contains two LinkedHashMaps, one for the users and one for the messages.
 */
public final class Database {
    private static Database instance;
    private final Data data;

    private Database() {
        this.data = new Data();
    }

    private Database(final String filepath) {
        this.data = new Data();
        DataLoader.loadFromFile(data, filepath);
    }

    /**
     * Initialize the static instance variable using with a blank database.
     */
    public static void createBlank() {
        instance = new Database();
    }

    /**
     * Initialize the static instance variable using the constructor with a filepath
     *
     * <p>
     * It only supports JSON files.
     *
     * @param filepath the filepath to load the data from
     */
    public static void createFromFile(final String filepath) {
        instance = new Database(filepath);
    }

    /**
     * Reset the instance by setting it to null
     *
     * <p>
     * You have to call create() before using the DB after resetting.
     */
    public static void reset() {
        instance = null;
    }

    /**
     * Get the instance of the Database.
     *
     * @return the instance of the Database
     */
    public static Database getInstance() {
        return instance;
    }

    public static Data getData() {
        return getInstance().data;
    }

    /**
     * Save the data to a file.
     *
     * <p>
     * It only supports JSON files.
     *
     * @param filepath the filepath to save the data to
     */
    public static void saveToFile(final String filepath) {
        DataLoader.saveToFile(instance.data, filepath);
    }
}
