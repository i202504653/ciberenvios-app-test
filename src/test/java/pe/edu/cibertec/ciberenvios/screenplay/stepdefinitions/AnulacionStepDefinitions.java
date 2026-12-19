package pe.edu.cibertec.ciberenvios.screenplay.stepdefinitions;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.serenitybdd.screenplay.ensure.Ensure;
import net.serenitybdd.screenplay.questions.Text;
import net.serenitybdd.screenplay.waits.WaitUntil;
import pe.edu.cibertec.ciberenvios.screenplay.tasks.AnularEnvio;
import pe.edu.cibertec.ciberenvios.screenplay.tasks.RastrearEnvio;
import pe.edu.cibertec.ciberenvios.screenplay.ui.DetalleEnvioPage;

import static net.serenitybdd.screenplay.actors.OnStage.theActorInTheSpotlight;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

public class AnulacionStepDefinitions {

    @When("rastrea el envío con código {string}")
    public void rastreaElEnvioConCodigo(String codigo) {
        theActorInTheSpotlight().attemptsTo(RastrearEnvio.conCodigo(codigo));
    }

    @And("guarda el estado actual del envío")
    public void guardaElEstadoActualDelEnvio() {
        String estadoActual = Text.of(DetalleEnvioPage.ESTADO_ENVIO).answeredBy(theActorInTheSpotlight()).trim();
        theActorInTheSpotlight().remember("estadoPrevio", estadoActual);
    }

    @And("anula el envío aceptando el diálogo")
    public void anulaElEnvioAceptandoElDialogo() {
        theActorInTheSpotlight().attemptsTo(AnularEnvio.confirmando());
    }

    @And("intenta anular el envío")
    public void intentaAnularElEnvio() {
        theActorInTheSpotlight().attemptsTo(AnularEnvio.intentando());
    }

    @Then("debería ver el mensaje de anulación {string}")
    public void deberiaVerElMensajeDeAnulacion(String mensajeEsperado) {
        theActorInTheSpotlight().attemptsTo(
                WaitUntil.the(DetalleEnvioPage.ERROR_ANULAR, isVisible()).forNoMoreThan(10).seconds(),
                Ensure.that(Text.of(DetalleEnvioPage.ERROR_ANULAR)).isEqualTo(mensajeEsperado)
        );
    }

    @And("el estado del envío no debería haber cambiado")
    public void elEstadoDelEnvioNoDeberiaHaberCambiado() {
        String estadoPrevio = theActorInTheSpotlight().recall("estadoPrevio");
        theActorInTheSpotlight().attemptsTo(
                Ensure.that(Text.of(DetalleEnvioPage.ESTADO_ENVIO)).isEqualTo(estadoPrevio)
        );
    }
}