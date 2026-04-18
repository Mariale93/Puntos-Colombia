package PuntosColombia.iteractions;


import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Interaction;
import net.serenitybdd.screenplay.abilities.BrowseTheWeb;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class SwitchToNewTab implements Interaction {

    public static SwitchToNewTab opened() {
        return new SwitchToNewTab();
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        var driver = BrowseTheWeb.as(actor).getDriver();


        String originalTab = driver.getWindowHandle();

        new WebDriverWait(driver, Duration.ofSeconds(10)).until(d -> d.getWindowHandles().size() > 1);

        driver.getWindowHandles()
                .stream()
                .filter(handle -> !handle.equals(originalTab))
                .findFirst()
                .ifPresent(handle -> driver.switchTo().window(handle)); // ✅
    }
}