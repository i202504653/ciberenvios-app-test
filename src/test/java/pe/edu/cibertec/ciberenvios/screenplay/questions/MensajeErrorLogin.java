package pe.edu.cibertec.ciberenvios.screenplay.questions;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;
import net.serenitybdd.screenplay.questions.Text;
import net.serenitybdd.screenplay.questions.Visibility;
import pe.edu.cibertec.ciberenvios.screenplay.ui.LoginPage;

public class MensajeErrorLogin implements Question<String> {

    public static MensajeErrorLogin visible() {
        return new MensajeErrorLogin();
    }

    @Override
    public String answeredBy(Actor actor) {
        if (Visibility.of(LoginPage.ERROR_USUARIO).answeredBy(actor)) {
            return Text.of(LoginPage.ERROR_USUARIO).answeredBy(actor).trim();
        }
        if (Visibility.of(LoginPage.ERROR_CLAVE).answeredBy(actor)) {
            return Text.of(LoginPage.ERROR_CLAVE).answeredBy(actor).trim();
        }
        return Text.of(LoginPage.ERROR_LOGIN).answeredBy(actor).trim();
    }
}