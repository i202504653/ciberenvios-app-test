package pe.edu.cibertec.ciberenvios.screenplay.stepdefinitions;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.ensure.Ensure;
import net.serenitybdd.screenplay.questions.Text;
import net.serenitybdd.screenplay.waits.WaitUntil;
import pe.edu.cibertec.ciberenvios.screenplay.questions.MensajeErrorLogin;
import pe.edu.cibertec.ciberenvios.screenplay.tasks.IniciarSesion;
import pe.edu.cibertec.ciberenvios.screenplay.ui.InicioPage;
import pe.edu.cibertec.ciberenvios.screenplay.ui.LoginPage;

import static net.serenitybdd.screenplay.actors.OnStage.theActorInTheSpotlight;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

public class LoginStepDefinitions {

    @Given("que {actor} ingresó a CiberEnvíos")
    public void queIngresoACiberEnvios(Actor actor) {
        actor.attemptsTo(
                IniciarSesion.conCredenciales("ana", "Cibertec123"),
                WaitUntil.the(InicioPage.SALUDO, isVisible()).forNoMoreThan(15).seconds()
        );
    }

    @When("inicia sesión con usuario {string} y contraseña {string}")
    public void iniciaSesionConUsuarioYContrasena(String usuario, String clave) {
        theActorInTheSpotlight().attemptsTo(
                IniciarSesion.conCredenciales(usuario, clave)
        );
    }

    @Then("debería ver el saludo {string} en la pantalla de Inicio")
    public void deberiaVerElSaludo(String saludoEsperado) {
        theActorInTheSpotlight().attemptsTo(
                WaitUntil.the(InicioPage.SALUDO, isVisible()).forNoMoreThan(15).seconds(),
                Ensure.that(Text.of(InicioPage.SALUDO)).isEqualTo(saludoEsperado)
        );
    }

    @Then("debería ver el mensaje de error {string} en el login")
    public void deberiaVerElMensajeDeError(String mensajeEsperado) {
        theActorInTheSpotlight().attemptsTo(
                Ensure.that(MensajeErrorLogin.visible()).isEqualTo(mensajeEsperado)
        );
    }

    @And("debería seguir en la pantalla de inicio de sesión")
    public void deberiaSeguirEnLaPantallaDeInicioDeSesion() {
        theActorInTheSpotlight().attemptsTo(
                Ensure.that(LoginPage.BOTON_INGRESAR).isDisplayed()
        );
    }
}