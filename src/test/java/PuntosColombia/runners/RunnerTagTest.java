package PuntosColombia.runners;

import io.cucumber.junit.CucumberOptions; // CAMBIADO
import net.serenitybdd.cucumber.CucumberWithSerenity;
import org.junit.runner.RunWith;

@RunWith(CucumberWithSerenity.class)
@CucumberOptions(
        plugin = {"pretty"},
        tags = "@BuyAProduct",
        features = "src/test/resources/features/puntosColombia.feature",
        glue = {"PuntosColombia.utils", "PuntosColombia.stepdefinitions"},
        snippets = CucumberOptions.SnippetType.CAMELCASE // CAMBIADO
)
public class RunnerTagTest {
    // Esta clase debe permanecer vacía
}

