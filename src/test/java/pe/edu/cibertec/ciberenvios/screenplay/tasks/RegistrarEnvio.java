package pe.edu.cibertec.ciberenvios.screenplay.tasks;

import net.serenitybdd.annotations.Step;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Performable;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Enter;
import net.serenitybdd.screenplay.questions.Text;
import net.serenitybdd.screenplay.targets.Target;
import net.serenitybdd.screenplay.waits.WaitUntil;
import pe.edu.cibertec.ciberenvios.screenplay.ui.ConstanciaPage;
import pe.edu.cibertec.ciberenvios.screenplay.ui.InicioPage;
import pe.edu.cibertec.ciberenvios.screenplay.ui.RegistrarEnvioPage;

import java.util.Map;

import static net.serenitybdd.screenplay.Tasks.instrumented;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

public class RegistrarEnvio implements Task {

    private final Map<String, String> datos;

    public RegistrarEnvio(Map<String, String> datos) {
        this.datos = datos;
    }

    public static Performable conDatos(Map<String, String> datos) {
        return instrumented(RegistrarEnvio.class, datos);
    }

    @Override
    @Step("{0} registra un envío")
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                WaitUntil.the(InicioPage.BOTON_ENVIAR, isVisible()).forNoMoreThan(15).seconds(),
                Click.on(InicioPage.BOTON_ENVIAR),

                WaitUntil.the(RegistrarEnvioPage.SPINNER_DESTINO, isVisible()).forNoMoreThan(10).seconds(),
                Click.on(RegistrarEnvioPage.SPINNER_DESTINO),
                WaitUntil.the(RegistrarEnvioPage.OPCION_DESTINO.of(datos.get("destino")), isVisible()).forNoMoreThan(10).seconds(),
                Click.on(RegistrarEnvioPage.OPCION_DESTINO.of(datos.get("destino"))),
                Enter.theValue(datos.get("peso")).into(RegistrarEnvioPage.CAMPO_PESO)
        );

        Target opcionServicio = "Exprés".equalsIgnoreCase(datos.get("servicio"))
                ? RegistrarEnvioPage.OPCION_EXPRES
                : RegistrarEnvioPage.OPCION_ESTANDAR;

        actor.attemptsTo(
                Click.on(opcionServicio),
                Click.on(RegistrarEnvioPage.BOTON_CONTINUAR),

                WaitUntil.the(RegistrarEnvioPage.CAMPO_DESTINATARIO, isVisible()).forNoMoreThan(10).seconds(),
                Enter.theValue(datos.get("destinatario")).into(RegistrarEnvioPage.CAMPO_DESTINATARIO),
                Enter.theValue(datos.get("dni")).into(RegistrarEnvioPage.CAMPO_DNI),
                Enter.theValue(datos.get("celular")).into(RegistrarEnvioPage.CAMPO_CELULAR)
        );

        if ("Entrega a domicilio".equalsIgnoreCase(datos.get("entrega"))) {
            actor.attemptsTo(
                    Click.on(RegistrarEnvioPage.OPCION_DOMICILIO),
                    WaitUntil.the(RegistrarEnvioPage.CAMPO_DIRECCION, isVisible()).forNoMoreThan(10).seconds(),
                    Enter.theValue(datos.get("direccion")).into(RegistrarEnvioPage.CAMPO_DIRECCION)
            );
        } else {
            actor.attemptsTo(Click.on(RegistrarEnvioPage.OPCION_AGENCIA));
        }

        actor.attemptsTo(
                Click.on(RegistrarEnvioPage.BOTON_CONTINUAR),
                WaitUntil.the(RegistrarEnvioPage.CAMPO_CUPON, isVisible()).forNoMoreThan(10).seconds()
        );

        String cupon = datos.get("cupon");
        if (cupon != null && !cupon.isBlank()) {
            actor.attemptsTo(
                    Enter.theValue(cupon).into(RegistrarEnvioPage.CAMPO_CUPON),
                    Click.on(RegistrarEnvioPage.BOTON_APLICAR_CUPON)
            );
        }

        Target opcionPago = switch (datos.get("pago")) {
            case "Tarjeta" -> RegistrarEnvioPage.OPCION_TARJETA;
            case "Efectivo en agencia" -> RegistrarEnvioPage.OPCION_EFECTIVO;
            default -> RegistrarEnvioPage.OPCION_YAPE;
        };

        actor.attemptsTo(
                Click.on(opcionPago),
                Click.on(RegistrarEnvioPage.BOTON_CONTINUAR),
                WaitUntil.the(RegistrarEnvioPage.BOTON_ACEPTAR_DIALOGO, isVisible()).forNoMoreThan(10).seconds(),
                Click.on(RegistrarEnvioPage.BOTON_ACEPTAR_DIALOGO),
                WaitUntil.the(ConstanciaPage.CODIGO_ENVIO, isVisible()).forNoMoreThan(15).seconds()
        );

        String codigo = Text.of(ConstanciaPage.CODIGO_ENVIO).answeredBy(actor).trim();
        actor.remember("codigoEnvio", codigo);
    }
}