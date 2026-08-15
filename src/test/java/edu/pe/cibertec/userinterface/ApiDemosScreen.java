package edu.pe.cibertec.userinterface;

import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

public class ApiDemosScreen {
    private ApiDemosScreen() {
    }

    public static Target opcionMenu(String nombre) {
        // En ApiDemos los items del menu son TextView que exponen el rotulo en @text;
        // se acepta tambien @content-desc por si la vista lo define.
        return Target.the("opcion de menu '" + nombre + "'")
                .located(By.xpath("//android.widget.TextView[@text='" + nombre + "' or @content-desc='" + nombre + "']"));

    }

    public static Target casillaPreferencia(String nombre) {
        // La casilla CheckBox de una CheckBoxPreference vive dentro del mismo
        // contenedor que el TextView con su titulo, a la derecha del texto.
        return Target.the("casilla de la preferencia '" + nombre + "'")
                .located(By.xpath("//android.widget.TextView[@text='" + nombre + "']" +
                        "/ancestor::android.widget.LinearLayout[1]//android.widget.CheckBox"));
    }

    public static Target campoDialogo() {
        // El dialogo de una EditTextPreference por ejemplo "WiFi settings"
        // expone un unico campo de texto de tipo EditText.
        return Target.the("campo de texto del dialogo")
                .located(By.className("android.widget.EditText"));
    }

    public static Target botonAceptarDialogo() {
        // Boton "OK" del AlertDialog nativo de Android.
        return Target.the("boton aceptar del dialogo")
                .located(By.id("android:id/button1"));
    }
}
