package edu.pe.cibertec.questions;

import edu.pe.cibertec.userinterface.ApiDemosScreen;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;
import net.serenitybdd.screenplay.questions.Enabled;

public class OpcionHabilitada implements Question<Boolean> {

    private final String nombre;

    public OpcionHabilitada(String nombre) {
        this.nombre = nombre;
    }

    public static OpcionHabilitada llamada(String nombre) {
        return new OpcionHabilitada(nombre);
    }

    @Override
    public Boolean answeredBy(Actor actor) {
        return Enabled.of(ApiDemosScreen.opcionMenu(nombre))
                .answeredBy(actor);
    }
}