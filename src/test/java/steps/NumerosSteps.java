package steps;

import com.google.common.util.concurrent.CycleDetectingLockFactory;
import io.cucumber.java.PendingException;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.junit.jupiter.api.Assertions;

public class NumerosSteps {
    private final World world;
    private int a;
    private int b;
    private int suma;
    private int producto;
    private int mayor;


    public NumerosSteps (World world) {
        this.world = world;
    }


    @Given("Declaro un par de numeros con valores {int} y {int}")
    public void declaroUnParDeNumerosConValoresY(int valor1, int valor2) {
        a = valor1;
        b = valor2;

        world.num1 = valor1;
        world.num2 = valor2;


    }


    @When("obtengo la suma entre ellos")
    public void obtengoLaSumaEntreEllos() {
        suma = a + b;
    }


    @Then("Verifico que la suma sea {int}")
    public void mostramosLaSumaEnConsola(int sumaEsperada) {
        Assertions.assertEquals(sumaEsperada, suma, "Suma incorrecta");
    }

    @When("obtengo el producto entre ellos")
    public void obtengoElProductoEntreEllos() {
        producto = a * b;
    }

    @Then("Verificar que el producto sea {int}")
    public void mostramosElProductoEnConsola(int productoEsperado) {
        Assertions.assertEquals(productoEsperado, producto);
    }

    @When("obtengo el mayor de ellos")
    public void obtengoElMayorDeEllos() {
        mayor = Integer.max(a,b);
    }

    @Then("Verifico que el mayor sea {int}")
    public void muestroElMayorEnConsola(int mayorEsperado) {
        Assertions.assertEquals(mayorEsperado, mayor);
    }
}
