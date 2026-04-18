package PuntosColombia.questions;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;

public class ItemEs implements Question<Boolean>{

    private String mensaje;

    public ItemEs (String mensaje) {
        this.mensaje = mensaje;
    }

    public static ItemEs agregado(String mensaje) {
        return new ItemEs(mensaje);
    }

    @Override
    public Boolean answeredBy(Actor actor) {

        String MENSAJE_WEB = PuntosColombiaQuestion.STATUS.resolveFor(actor).getTextContent().trim();
        System.out.println(mensaje+"******"+MENSAJE_WEB);
        return MENSAJE_WEB.equals(mensaje);
    }
}
