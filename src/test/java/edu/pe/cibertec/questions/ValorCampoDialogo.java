package edu.pe.cibertec.questions;

import edu.pe.cibertec.userinterface.ApiDemosScreen;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;
import net.serenitybdd.screenplay.questions.Text;

public class ValorCampoDialogo implements Question<String> {

    public static ValorCampoDialogo actual() {
        return new ValorCampoDialogo();
    }

    @Override
    public String answeredBy(Actor actor) {
        return Text.of(ApiDemosScreen.campoDialogo())
                .answeredBy(actor);
    }
}