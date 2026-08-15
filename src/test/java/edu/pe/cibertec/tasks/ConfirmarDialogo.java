package edu.pe.cibertec.tasks;

import edu.pe.cibertec.userinterface.ApiDemosScreen;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;

public class ConfirmarDialogo implements Task {

    public static ConfirmarDialogo elDialogo() {
        return new ConfirmarDialogo();
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                Click.on(ApiDemosScreen.botonAceptarDialogo())
        );
    }
}