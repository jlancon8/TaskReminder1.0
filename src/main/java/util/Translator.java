package util;

import java.util.Locale;
import java.util.ResourceBundle;

public class Translator {

    private ResourceBundle bundle;

    public Translator(String languageCode) {
        setLanguage(languageCode);
    }

    public void setLanguage(String languageCode) {
        Locale locale = languageCode.equals("Français") ? Locale.FRENCH : Locale.ENGLISH;
        bundle = ResourceBundle.getBundle("i18n.messages", locale);

    }

    public String t(String key) {
        return bundle.getString(key);
    }
}
