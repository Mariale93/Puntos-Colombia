package DrogasLaRebaja.tasks;

import DrogasLaRebaja.ui.DrogasLaRebajaBuyPage;
import DrogasLaRebaja.models.DrogasLaRebajaModel;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Enter;
import net.serenitybdd.screenplay.actions.MoveMouse;
import net.serenitybdd.screenplay.waits.Wait;
import net.serenitybdd.screenplay.waits.WaitUntil;
import net.thucydides.core.annotations.locators.WaitForWebElements;
import org.awaitility.Awaitility;
import org.openqa.selenium.Keys;

import java.util.List;
import java.util.concurrent.TimeUnit;

import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isEnabled;

public class EnterThe implements Task {

    public List<DrogasLaRebajaModel> drogasLaRebajaModelList;

    public EnterThe(List<DrogasLaRebajaModel> drogasLaRebajaModelList) {
        this.drogasLaRebajaModelList = drogasLaRebajaModelList;
    }

    public static EnterThe data(List<DrogasLaRebajaModel> drogasLaRebajaModelList) {
        return Tasks.instrumented(EnterThe.class, drogasLaRebajaModelList);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                WaitUntil.the(DrogasLaRebajaBuyPage.BOTONBUSCAR, isEnabled()),
                Click.on(DrogasLaRebajaBuyPage.BOTONBUSCAR),
                Enter.theValue(drogasLaRebajaModelList.get(0).getProduct()).into(DrogasLaRebajaBuyPage.BOTONBUSCAR).thenHit(Keys.ENTER),
                //Click.on(DrogasLaRebajaBuyPage.BOTONMAS) one way
                MoveMouse.to(DrogasLaRebajaBuyPage.DIVPRODUCTO),
                Click.on(DrogasLaRebajaBuyPage.BOTONADICIONARCARRITO),
                wait.until
                //Awaitility.await().forever().pollInterval(8000, TimeUnit.MILLISECONDS).timeout(10000, TimeUnit.MILLISECONDS)
                Click.on(DrogasLaRebajaBuyPage.BOTONADD)
                //Click.on(DrogasLaRebajaBuyPage.BOTONPORCIUDAD)
        );
    }

}
