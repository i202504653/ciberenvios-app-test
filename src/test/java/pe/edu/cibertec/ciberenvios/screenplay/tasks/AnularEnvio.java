package pe.edu.cibertec.ciberenvios.screenplay.tasks;

import net.serenitybdd.annotations.Step;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Performable;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.waits.WaitUntil;
import pe.edu.cibertec.ciberenvios.screenplay.ui.DetalleEnvioPage;
import pe.edu.cibertec.ciberenvios.screenplay.ui.RegistrarEnvioPage;

import static net.serenitybdd.screenplay.Tasks.instrumented;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

public class AnularEnvio implements Task {

    private final boolean confirmar;

    public AnularEnvio(boolean confirmar) {
        this.confirmar = confirmar;
    }

    public static Performable confirmando() {
        return instrumented(AnularEnvio.class, true);
    }

    public static Performable intentando() {
        return instrumented(AnularEnvio.class, false);
    }

    @Override
    @Step("{0} intenta anular el envío")
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                WaitUntil.the(DetalleEnvioPage.BOTON_ANULAR, isVisible()).forNoMoreThan(10).seconds(),
                Click.on(DetalleEnvioPage.BOTON_ANULAR)
        );
        if (confirmar) {
            actor.attemptsTo(
                    WaitUntil.the(RegistrarEnvioPage.BOTON_ACEPTAR_DIALOGO, isVisible()).forNoMoreThan(10).seconds(),
                    Click.on(RegistrarEnvioPage.BOTON_ACEPTAR_DIALOGO)
            );
        }
    }
}