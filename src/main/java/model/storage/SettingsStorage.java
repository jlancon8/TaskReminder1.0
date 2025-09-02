package model.storage;

import com.fasterxml.jackson.databind.ObjectMapper;
import model.Settings;

import java.io.File;

public class SettingsStorage {

    private static final String FILE_PATH = "settings.json";
    private final ObjectMapper mapper = new ObjectMapper();

    public void save(Settings settings) {
        try {
            mapper.writerWithDefaultPrettyPrinter().writeValue(new File(FILE_PATH), settings);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public Settings load() {
        try {
            File file = new File(FILE_PATH);
            if (!file.exists() || file.length() == 0) {
                return new Settings(); // default values
            }
            return mapper.readValue(file, Settings.class);
        } catch (Exception e) {
            e.printStackTrace();
            return new Settings();
        }
    }
}
