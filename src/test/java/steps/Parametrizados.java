package steps;

import io.cucumber.java.PendingException;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class Parametrizados {
    private int a;
    private int b;
    private int suma;
    private String cadena;
    private String primeraLetra;

    @Given("Se declara lo valores {int} & {int}")
    public void seDeclaraLoValoresXY(int a, int b) {
        this.a = a;
        this.b = b;
        System.out.println("Valor1: " + a + ", valor2: " + b);

    }

    @When("Se calcula la suma de los valores")
    public void seCalculaLaSumaDeLosValores() {

        suma = a + b;
        //System.out.println("Suma: " + suma);


    }

    @Then("Se compara el resultado con la {int}")
    public void seComparaElResultadoConLaSuma(int sumaTabla) {
        if (sumaTabla == suma){
            System.out.println("El resultado coincide: " + suma);
        } else {
            System.out.println("Resultado esperado: " + suma);
        }

    }

    @Given("Se declara una {string}")
    public void seDeclaraUna(String cadena) {
        this.cadena = cadena;
    }

    @When("Se identifica la primera letra")
    public void seIdentificaLaPrimeraLetra() {

    }

    @Then("Se verifica que la primera letra sea la {string}")
    public void seVerificaQueLaPrimeraLetraSeaLa(String inicial) {
        if (cadena.startsWith(inicial)){
            System.out.println("Primera letra correcta");
        } else {
            System.out.println("Letra erronea");
        }
    }
}
