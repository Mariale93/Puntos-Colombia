package PuntosColombia.stepdefinitions;


import io.cucumber.java.Before;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.serenitybdd.screenplay.actors.OnStage;
import net.serenitybdd.screenplay.actors.OnlineCast;
import PuntosColombia.questions.ItemEs;
import PuntosColombia.tasks.OpenThe;
import PuntosColombia.tasks.ScrollTienda;
import static net.serenitybdd.screenplay.GivenWhenThen.seeThat;


public class PuntosColombiaSteps {
    @Before
    public void setUp(){
        OnStage.setTheStage(new OnlineCast());
    }

    @Given("^I want to visit PuntosColombia website$")
    public void iWantToVisitPuntosColombiaAppWebsite(){
        OnStage.theActorCalled("mariale").wasAbleTo(OpenThe.page());
    }

    @When("^Selecciono la tienda online por categoria electrodomesticos entonces escojo el primero$")
    public void seleccionoLaTiendaOnlinePorCategoriaElectrodomesticosEntoncesEscojoElPrimero() {
        OnStage.theActorInTheSpotlight().attemptsTo(ScrollTienda.online());
    }

    @Then("^Verifico el mensaje (.*)$")
    public void verificoElMensajeÍtemAgregadoAlCarrito(String mensaje) {
        OnStage.theActorInTheSpotlight().should(seeThat(ItemEs.agregado(mensaje)));
    }

}
