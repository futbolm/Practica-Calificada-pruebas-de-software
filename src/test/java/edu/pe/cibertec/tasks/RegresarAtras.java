package edu.pe.cibertec.tasks;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.abilities.BrowseTheWeb;

public class RegresarAtras implements Task {

    public static RegresarAtras aLaPantallaAnterior() {
        return new RegresarAtras();
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        // navigate().back() lo traduce Appium/UiAutomator2 como una pulsacion
        // del boton "atras" del dispositivo Android.
        BrowseTheWeb.as(actor).getDriver().navigate().back();
    }
}