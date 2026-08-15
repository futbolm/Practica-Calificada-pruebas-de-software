package edu.pe.cibertec.tasks;

import edu.pe.cibertec.userinterface.ApiDemosScreen;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Clear;
import net.serenitybdd.screenplay.actions.Enter;

public class EscribirEnDialogo implements Task {
    private final String texto;

    public EscribirEnDialogo(String texto) {
        this.texto = texto;
    }

    public static EscribirEnDialogo conElTexto(String texto) {
        return new EscribirEnDialogo(texto);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                Clear.field(ApiDemosScreen.campoDialogo()),
                Enter.theValue(texto).into(ApiDemosScreen.campoDialogo())
        );
    }
}