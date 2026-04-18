package PuntosColombia.questions;

import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

public class PuntosColombiaQuestion {
    public static final Target STATUS = Target.the("status").located(By.xpath("//*[contains(text(), \"agregado al carrito\")]"));
}
