package modelo;

import java.util.Locale;
import java.util.ResourceBundle;

public class LanguageManager {

    private static ResourceBundle messages;

    // Establece el idioma a utilizar
    public static void setLanguage(Locale locale) {
        try {
            // Carga el archivo .properties correspondiente al idioma
            messages = ResourceBundle.getBundle("messages", locale);
        } catch (Exception e) {
            System.out.println("Error al cargar el idioma: " + locale.getLanguage() + ", usando idioma por defecto.");
            // Si ocurre un error, se establece el idioma por defecto (Español)
            messages = ResourceBundle.getBundle("messages", new Locale("es", "ES"));
        }
    }

    // Devuelve el texto correspondiente a una clave
    public static String getMessage(String key) {
        try {
            return messages.getString(key);
        } catch (Exception e) {
            // Si la clave no se encuentra, se devuelve una cadena por defecto
            System.out.println("Clave no encontrada: " + key + ". Devolviendo clave.");
            return key;  // Se puede devolver la clave como texto si no se encuentra el valor
        }
    }
}
