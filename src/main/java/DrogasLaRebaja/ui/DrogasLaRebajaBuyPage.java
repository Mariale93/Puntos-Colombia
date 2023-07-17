package DrogasLaRebaja.ui;

import net.serenitybdd.screenplay.targets.Target;
import net.thucydides.core.annotations.findby.By;

public class DrogasLaRebajaBuyPage {

    //vtex-styleguide-9-x-input ma0 border-box vtex-styleguide-9-x-hideDecorators vtex-styleguide-9-x-noAppearance br2  br-0 br--left  w-100 bn outline-0 bg-base c-on-base b--muted-4 hover-b--muted-3 t-body pl5
    //vtex-styleguide-9-x-input ma0 border-box vtex-styleguide-9-x-hideDecorators vtex-styleguide-9-x-noAppearance br2  br-0 br--left  w-100 bn outline-0 bg-base c-on-base b--muted-4 hover-b--muted-3 t-body pl5
    public static final Target BOTONBUSCAR = Target.the("Boton buscar").located(org.openqa.selenium.By.xpath("//input[@placeholder=\"¿Qué estás buscando?\"]")); //busqueda or  downshift-2-input

    public static final Target BOTONMAS = Target.the("Boton adicionar").located(By.xpath("(//button[@name=\"vtex-native-button\"])[1]"));
    public static final Target DIVPRODUCTO = Target.the("elementos").located(By.xpath("(//div[@class=\"vtex-search-result-3-x-galleryItem vtex-search-result-3-x-galleryItem--normal vtex-search-result-3-x-galleryItem--grid pa4\"])[1]"));
    public static final Target BOTONADD = Target.the("añadir").located(By.xpath("(//button[@name=\"vtex-native-button\"])[1]"));

    public static Target BOTONADICIONARCARRITO = Target.the("boton adicionar al carro")
            .located(By.xpath("(//div[@class=\"vtex-modal-layout-0-x-triggerContainer vtex-modal-layout-0-x-triggerContainer--summaryQuickShop bg-transparent pa0 bw0 dib\"])[1]"));

    public static Target BOTONPORCIUDAD = Target.the("Boton por ciudad")
            .located(By.xpath("//button[@class='boton-tipo-ubicacion']/span[@class='rojo']"));

    public static Target TEXTOCOMPARACION = Target.the("texto comparacion")
            .located(By.className("title"));

}
