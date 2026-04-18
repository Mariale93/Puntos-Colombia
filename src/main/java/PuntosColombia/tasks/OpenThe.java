package PuntosColombia.tasks;

import PuntosColombia.ui.BaseHomePage;
import net.serenitybdd.core.pages.PageObject;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.actions.Open;

public class OpenThe implements Task {

    private BaseHomePage baseHomePage;

    public static OpenThe page() {
        return Tasks.instrumented(OpenThe.class);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        PageObject BaseHomePage;
        actor.attemptsTo(Open.browserOn(baseHomePage));
    }
}
