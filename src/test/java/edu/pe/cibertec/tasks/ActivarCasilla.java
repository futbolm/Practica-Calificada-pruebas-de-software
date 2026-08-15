package edu.pe.cibertec.tasks;

import edu.pe.cibertec.userinterface.ApiDemosScreen;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;

public class ActivarCasilla implements Task {
    private final String nombre;

    public ActivarCasilla(String nombre) {
        this.nombre = nombre;
    }

    public static ActivarCasilla llamada(String nombre) {
        return new ActivarCasilla(nombre);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                Click.on(ApiDemosScreen.casillaPreferencia(nombre))
        );
    }
}