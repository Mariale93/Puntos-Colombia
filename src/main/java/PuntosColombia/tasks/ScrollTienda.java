package PuntosColombia.tasks;

import PuntosColombia.iteractions.SwitchToNewTab;
import PuntosColombia.iteractions.TiempoDeEspera;
import PuntosColombia.ui.PuntosColUI;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.abilities.BrowseTheWeb;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.MoveMouse;
import net.serenitybdd.screenplay.actions.Scroll;
import net.serenitybdd.screenplay.targets.Target;
import net.serenitybdd.screenplay.waits.WaitUntil;
import org.openqa.selenium.By;

import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.*;


public class ScrollTienda implements Task {
    public static ScrollTienda online() {
        return Tasks.instrumented(ScrollTienda.class);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        var driver = BrowseTheWeb.as(actor).getDriver();
        actor.attemptsTo(
                Click.on(Target.the("cookies").located(By.className("btn-cookie-policy-text"))),
                TiempoDeEspera.aMoment(),
                MoveMouse.to(PuntosColUI.TIENDA_ONLINE),
                Click.on(PuntosColUI.TIENDA_ONLINE),
                SwitchToNewTab.opened(),
                WaitUntil.the(PuntosColUI.EXPLORAR_CATEGORIA, isVisible()),
                Click.on(PuntosColUI.EXPLORAR_CATEGORIA),
                MoveMouse.to(PuntosColUI.ELECTRODOMESTICOS),
                Click.on(PuntosColUI.ELECTRODOMESTICOS),
                Click.on(PuntosColUI.PRIMERO_LISTA),
                WaitUntil.the(PuntosColUI.SOLO_PUNTOS, isVisible()).forNoMoreThan(20).seconds(),
                Scroll.to(PuntosColUI.SOLO_PUNTOS),
                Click.on(PuntosColUI.SOLO_PUNTOS),
                Click.on(PuntosColUI.COMPRAR_AHORA)
        );

    }
}
