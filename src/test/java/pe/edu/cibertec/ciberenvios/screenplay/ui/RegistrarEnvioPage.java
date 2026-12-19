package pe.edu.cibertec.ciberenvios.screenplay.ui;

import io.appium.java_client.AppiumBy;
import net.serenitybdd.screenplay.targets.Target;

public class RegistrarEnvioPage {

    public static final Target SPINNER_DESTINO = Target.the("selector de destino")
            .located(AppiumBy.id("spn_destino"));

    public static final Target OPCION_DESTINO = Target.the("opción de ciudad {0}")
            .locatedBy("//android.widget.TextView[contains(@resource-id,'lbl_spinner_opcion') and @text='{0}']");

    public static final Target CAMPO_PESO = Target.the("campo peso")
            .located(AppiumBy.id("inp_peso"));

    public static final Target OPCION_ESTANDAR = Target.the("servicio estándar")
            .located(AppiumBy.id("opc_estandar"));

    public static final Target OPCION_EXPRES = Target.the("servicio exprés")
            .located(AppiumBy.id("opc_expres"));

    public static final Target BOTON_CONTINUAR = Target.the("botón continuar")
            .located(AppiumBy.id("btn_continuar"));

    public static final Target CAMPO_DESTINATARIO = Target.the("campo destinatario")
            .located(AppiumBy.id("inp_destinatario"));

    public static final Target CAMPO_DNI = Target.the("campo DNI")
            .located(AppiumBy.id("inp_dni"));

    public static final Target CAMPO_CELULAR = Target.the("campo celular")
            .located(AppiumBy.id("inp_celular"));

    public static final Target OPCION_AGENCIA = Target.the("entrega en agencia")
            .located(AppiumBy.id("opc_agencia"));

    public static final Target OPCION_DOMICILIO = Target.the("entrega a domicilio")
            .located(AppiumBy.id("opc_domicilio"));

    public static final Target CAMPO_DIRECCION = Target.the("campo dirección")
            .located(AppiumBy.id("inp_direccion"));

    public static final Target CAMPO_CUPON = Target.the("campo cupón")
            .located(AppiumBy.id("inp_cupon"));

    public static final Target BOTON_APLICAR_CUPON = Target.the("botón aplicar cupón")
            .located(AppiumBy.id("btn_aplicar"));

    public static final Target OPCION_YAPE = Target.the("pago con Yape")
            .located(AppiumBy.id("opc_yape"));

    public static final Target OPCION_TARJETA = Target.the("pago con Tarjeta")
            .located(AppiumBy.id("opc_tarjeta"));

    public static final Target OPCION_EFECTIVO = Target.the("pago con Efectivo en agencia")
            .located(AppiumBy.id("opc_efectivo"));

    public static final Target BOTON_ACEPTAR_DIALOGO = Target.the("botón Aceptar del diálogo")
            .located(AppiumBy.id("android:id/button1"));
}