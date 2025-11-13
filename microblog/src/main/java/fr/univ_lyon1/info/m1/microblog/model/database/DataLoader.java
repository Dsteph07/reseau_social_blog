package fr.univ_lyon1.info.m1.microblog.model.database;

import fr.univ_lyon1.info.m1.microblog.model.User;
import fr.univ_lyon1.info.m1.microblog.model.message.Message;
import org.json.JSONArray;
import org.json.JSONObject;

import java.io.FileWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.LinkedHashMap;
import java.util.UUID;

/**
 * Class to load and save the database from/to a JSON file.
 */
public final class DataLoader {

    private DataLoader() {
    }

    /**
     * Load the database from a file.
     *
     * @param filepath the path of the file to load
     * @apiNote In case of error, the method will print an error message and use an empty database.
     */
    public static void loadFromFile(final Data data, final String filepath) {
        try {
            LinkedHashMap<UUID, User> usersMap = data.getUsersMap();
            LinkedHashMap<UUID, Message> messagesMap = data.getMessagesMap();

            String content = Files.readString(Paths.get(filepath));
            if (content.isEmpty()) {
                System.out.println("[INFO] No default config");
                return;
            }

            JSONObject jsonObject = new JSONObject(content);

            JSONArray usersJsonArray = jsonObject.getJSONArray("users");
            JSONArray messagesJsonArray = jsonObject.getJSONArray("messages");


            usersJsonArray.forEach(item -> {
                JSONObject obj = (JSONObject) item;
                User user = User.fromJson(obj);
                usersMap.put(user.getId(), user);
            });

            messagesJsonArray.forEach(item -> {
                JSONObject obj = (JSONObject) item;
                Message message = Message.fromJson(obj);
                messagesMap.put(message.getId(), message);
            });

            System.out.println("[INFO] Successfully loaded DB from " + filepath);
        } catch (IOException e) {
            System.err.println("[ERROR] Could not read file : " + e.getMessage());
            System.out.println("[INFO] Using no default configuration");
            System.out.println("[WARN] File " + filepath + " will be overwritten");
        } catch (Exception e) {
            System.err.println("[ERROR] Could not parse JSON : " + e.getMessage());
            System.out.println("[INFO] Using no default configuration");
            System.out.println("[WARN] File " + filepath + " will be overwritten");
        }
    }

    /**
     * Save the database to a file.
     *
     * @param filepath the path of the file to save
     * @apiNote In case of error, the method will print an error message and not save the database.
     */
    public static void saveToFile(final Data data, final String filepath) {
        LinkedHashMap<UUID, User> usersMap = data.getUsersMap();
        LinkedHashMap<UUID, Message> messagesMap = data.getMessagesMap();

        JSONObject finalJson = new JSONObject();

        JSONArray usersJsonArray = new JSONArray();
        usersMap.forEach((UUID uuid, User user) -> usersJsonArray.put(user.toJson()));

        JSONArray messagesJsonArray = new JSONArray();
        messagesMap.forEach(
                (UUID uuid, Message message) -> messagesJsonArray.put(message.toJson()));

        finalJson.put("users", usersJsonArray);
        finalJson.put("messages", messagesJsonArray);

        try (FileWriter file = new FileWriter(filepath)) {
            file.write(finalJson.toString(4));
            System.out.println("[INFO] Successfully saved DB to " + filepath);
        } catch (IOException e) {
            System.out.println("[ERROR] Could not save DB : " + e);
        }
    }

}
