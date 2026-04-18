package PuntosColombia.ui;

import net.serenitybdd.screenplay.targets.Target;

import org.openqa.selenium.By;

public class PuntosColUI {
    public static final Target TIENDA_ONLINE = Target.the("Tienda Online").located(By.xpath("//div[@id=\"Tienda online\"]"));
    public static final Target EXPLORAR_CATEGORIA = Target.the("Explorar").located(By.id("category-menu-pco"));
    public static final Target PRODUCTS_CONTAINER = Target.the("product").located(By.className("products_container"));
    public static final Target X = Target.the("X").located(By.xpath("(//*[@class=\"vtex__icon-close  \"])[1]"));
    public static final Target ELECTRODOMESTICOS = Target.the("electrodomesticos").located(By.xpath("//span[text()=\"Electrodomésticos\"]"));
    public static final Target PRIMERO_LISTA = Target.the("primer").located(By.xpath("(//div[@id=\"gallery-layout-container\"]/div[@data-af-element])[1]"));
    public static final Target SOLO_PUNTOS = Target.the("puntos").located(By.cssSelector("div[class*='priceBoxOptionContainer']"));
    public static final Target COMPRAR_AHORA = Target.the("comprar").located(By.cssSelector(".vtex-button.bg-action-primary.pointer"));
}
