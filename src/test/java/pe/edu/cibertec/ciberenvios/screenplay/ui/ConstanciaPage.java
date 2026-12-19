package pe.edu.cibertec.ciberenvios.screenplay.ui;

import io.appium.java_client.AppiumBy;
import net.serenitybdd.screenplay.targets.Target;

public class ConstanciaPage {

    public static final Target CODIGO_ENVIO = Target.the("código de envío en constancia")
            .located(AppiumBy.id("lbl_codigo"));

    public static final Target MONTO_TOTAL = Target.the("monto total en constancia")
            .located(AppiumBy.id("lbl_monto"));

    public static final Target BOTON_IR_INICIO = Target.the("botón ir a inicio")
            .located(AppiumBy.id("btn_ir_inicio"));
}