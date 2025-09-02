package model;

public class Settings {
    private String language;
    private String theme;
    private boolean notificationsEnabled;

    public Settings() {
        // default values
        this.language = "English";
        this.theme = "Dark";
        this.notificationsEnabled = true;
    }

    // === Getters/Setters ===
    public String getLanguage() { return language; }
    public void setLanguage(String language) { this.language = language; }

    public String getTheme() { return theme; }
    public void setTheme(String theme) { this.theme = theme; }

    public boolean isNotificationsEnabled() { return notificationsEnabled; }
    public void setNotificationsEnabled(boolean notificationsEnabled) { this.notificationsEnabled = notificationsEnabled; }
}
