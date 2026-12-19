package pe.edu.cibertec.ciberenvios.screenplay.ui;

import io.appium.java_client.AppiumBy;
import net.serenitybdd.screenplay.targets.Target;

public class DetalleEnvioPage {

    public static final Target ESTADO_ENVIO = Target.the("estado del envío")
            .located(AppiumBy.id("lbl_estado"));

    public static final Target CODIGO_ENVIO = Target.the("código del envío en detalle")
            .located(AppiumBy.id("lbl_codigo"));

    public static final Target BLOQUE_MAPA = Target.the("bloque del mapa")
            .located(AppiumBy.id("bloque_mapa"));

    public static final Target BOTON_ANULAR = Target.the("botón anular envío")
            .located(AppiumBy.id("btn_anular"));

    public static final Target ERROR_ANULAR = Target.the("mensaje de error al anular")
            .located(AppiumBy.id("err_anular"));
}