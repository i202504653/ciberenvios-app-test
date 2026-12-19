package pe.edu.cibertec.ciberenvios.screenplay.tasks;

import net.serenitybdd.annotations.Step;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Performable;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Enter;
import net.serenitybdd.screenplay.questions.Visibility;
import net.serenitybdd.screenplay.waits.WaitUntil;
import pe.edu.cibertec.ciberenvios.screenplay.ui.ConstanciaPage;
import pe.edu.cibertec.ciberenvios.screenplay.ui.DetalleEnvioPage;
import pe.edu.cibertec.ciberenvios.screenplay.ui.InicioPage;

import static net.serenitybdd.screenplay.Tasks.instrumented;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

public class RastrearEnvio implements Task {

    private final String codigo;

    public RastrearEnvio(String codigo) {
        this.codigo = codigo;
    }

    public static Performable conCodigo(String codigo) {
        return instrumented(RastrearEnvio.class, codigo);
    }

    @Override
    @Step("{0} rastrea el envío con código #codigo")
    public <T extends Actor> void performAs(T actor) {
        if (Visibility.of(ConstanciaPage.BOTON_IR_INICIO).answeredBy(actor)) {
            actor.attemptsTo(Click.on(ConstanciaPage.BOTON_IR_INICIO));
        }
        actor.attemptsTo(
                WaitUntil.the(InicioPage.CAMPO_CODIGO, isVisible()).forNoMoreThan(15).seconds(),
                Enter.theValue(codigo).into(InicioPage.CAMPO_CODIGO),
                Click.on(InicioPage.BOTON_RASTREAR),
                WaitUntil.the(DetalleEnvioPage.ESTADO_ENVIO, isVisible()).forNoMoreThan(15).seconds()
        );
    }
}