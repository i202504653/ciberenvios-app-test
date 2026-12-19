package pe.edu.cibertec.ciberenvios.screenplay.stepdefinitions;

import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.serenitybdd.screenplay.ensure.Ensure;
import net.serenitybdd.screenplay.questions.Text;
import pe.edu.cibertec.ciberenvios.screenplay.tasks.RastrearEnvio;
import pe.edu.cibertec.ciberenvios.screenplay.tasks.RegistrarEnvio;
import pe.edu.cibertec.ciberenvios.screenplay.ui.ConstanciaPage;
import pe.edu.cibertec.ciberenvios.screenplay.ui.DetalleEnvioPage;

import java.util.Map;

import static net.serenitybdd.screenplay.actors.OnStage.theActorInTheSpotlight;

public class EnviosStepDefinitions {

    @When("registra un envío con los siguientes datos")
    public void registraUnEnvioConLosSiguientesDatos(DataTable tabla) {
        Map<String, String> datos = tabla.asMap(String.class, String.class);
        theActorInTheSpotlight().attemptsTo(RegistrarEnvio.conDatos(datos));
    }

    @Then("debería recibir una constancia por {string}")
    public void deberiaRecibirUnaConstanciaPor(String totalEsperado) {
        theActorInTheSpotlight().attemptsTo(
                Ensure.that(Text.of(ConstanciaPage.MONTO_TOTAL)).isEqualTo(totalEsperado)
        );
    }

    @When("rastrea el envío con el código recibido")
    public void rastreaElEnvioConElCodigoRecibido() {
        String codigo = theActorInTheSpotlight().recall("codigoEnvio");
        theActorInTheSpotlight().attemptsTo(RastrearEnvio.conCodigo(codigo));
    }

    @Then("el envío debería estar {string}")
    public void elEnvioDeberiaEstar(String estadoEsperado) {
        theActorInTheSpotlight().attemptsTo(
                Ensure.that(Text.of(DetalleEnvioPage.ESTADO_ENVIO)).isEqualTo(estadoEsperado)
        );
    }

    @And("el detalle debería mostrar el código de la constancia")
    public void elDetalleDeberiaMostrarElCodigoDeLaConstancia() {
        String codigo = theActorInTheSpotlight().recall("codigoEnvio");
        theActorInTheSpotlight().attemptsTo(
                Ensure.that(Text.of(DetalleEnvioPage.CODIGO_ENVIO)).isEqualTo(codigo)
        );
    }

    @And("debería ver el mapa de la ruta")
    public void deberiaVerElMapaDeLaRuta() {
        theActorInTheSpotlight().attemptsTo(
                Ensure.that(DetalleEnvioPage.BLOQUE_MAPA).isDisplayed()
        );
    }
}