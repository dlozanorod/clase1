package steps;

import io.cucumber.java.PendingException;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.junit.jupiter.api.Assertions;

public class CadenasSteps {
    private final World world;
    private String cadena;


    public CadenasSteps(World world) {
        this.world = world;
    }

    @Given("Se declara el string {string}")
    public void seDeclaraElString(String cadena) {
        this.cadena = cadena;
        world.cadena = cadena;
    }

    @When("Muestro la longitud en consola")
    public void muestroLaLongitudEnConsola() {
        System.out.println(cadena.length());
    }

    @Then("Muestro en consola si comienza con B & termina en Y")
    public void muestroEnConsolaSiComienzaConBTerminaEnY() {
        if (cadena.toLowerCase().startsWith("b") && cadena.toLowerCase().endsWith("y")){
            System.out.println("Se cumple la condicion");
        } else {
            System.out.println("No se cumple la condicion");
        }
    }

    @Then("Muestro en consola si contiene la palabra {string}")
    public void muestroEnConsolaSiContieneLaPalabra(String subCadena) {
        if (cadena.contains(subCadena)){
            System.out.println("Si contiene la subcadena");
        } else {
            System.out.println("No contiene la subcadena");
        }

    }


    @When("Verifico que la longitud sea {int}")
    public void verificoQueLaLongitudSea(int longitudEsperada) {
        Assertions.assertEquals(longitudEsperada, cadena.length(), "Error longitud");
    }

    @Then("Verifico si el string comienza con {string} & termina con {string}")
    public void verificoSiElStringComienzaConTerminaCon(String inicio, String fin) {
        Assertions.assertTrue(cadena.toLowerCase().startsWith(inicio) && cadena.toLowerCase().endsWith(fin), "Error incio o final de cadena");
    }

    @Then("Verifico que contiene la palabra {string}")
    public void verificoQueContieneLaPalabra(String subcadena) {
        Assertions.assertTrue(cadena.contains(subcadena));
    }
}
