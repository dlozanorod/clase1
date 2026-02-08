package steps;

import io.cucumber.java.*;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import utilities.Logs;

import java.sql.SQLOutput;

public class World {
    String cadena;
    int num1;
    int num2;


    @Then("Se muestra todos los valores en consola")
    public void seMuestraTodosLosValoresEnConsola() {
        System.out.println(cadena);
        System.out.println(num1);
        System.out.println(num2);
    }

    @BeforeAll
    public static void BeforeAll() {
        Logs.info("Before all");

    }

    @AfterAll
    public static void AfterAll() {
        Logs.info("After all");
    }

    @Before
    public void Before(Scenario scenario) {
        Logs.info(scenario.getName());
    }

    @After
    public void After(Scenario scenario) {
        Logs.info(scenario.getStatus().toString());

    }

    /*@AfterStep
    public void AfterStep() {
        Logs.info("Before Step");
    }

    @BeforeStep
    public void BeforeStep() {
        Logs.info("After Step");
    }*/
}
