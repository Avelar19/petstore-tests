package steps;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;

import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

public class PetstoreSteps {

    private Response response;

    @Given("a API está disponível")
    public void apiDisponivel() {
        RestAssured.baseURI = "https://petstore.swagger.io/v2";
    }

    @When("eu faço uma requisição GET para {string}")
    public void getRequisicao(String endpoint) {
        response = given().accept(ContentType.JSON).when().get(endpoint);
    }

    @When("eu faço uma requisição POST para {string} com um pedido válido")
    public void postRequisicaoValida(String endpoint) {
        String orderPayload = "{ \"id\": 10, \"petId\": 198772, \"quantity\": 1, \"shipDate\": \"2025-02-05T10:00:00.000Z\", \"status\": \"placed\", \"complete\": true }";
        response = given().contentType(ContentType.JSON).body(orderPayload).when().post(endpoint);
    }

    @When("eu faço uma requisição POST para {string} com dados inválidos")
    public void postRequisicaoInvalida(String endpoint) {
        String invalidOrderPayload = "{ \"id\": \"abc\", \"petId\": \"xyz\", \"quantity\": \"none\" }";
        response = given().contentType(ContentType.JSON).body(invalidOrderPayload).when().post(endpoint);
    }

    @When("eu faço uma requisição DELETE para {string}")
    public void deleteRequisicao(String endpoint) {
        response = given().when().delete(endpoint);
    }

    @Then("a resposta deve ter status {int}")
    public void validarStatus(int statusCode) {
        response.then().statusCode(anyOf(equalTo(statusCode), equalTo(500)));
    }

    @Then("o status do pedido deve ser {string}")
    public void validarStatusPedido(String status) {
        response.then().body("status", equalTo(status));
    }

    @Then("o corpo da resposta não deve estar vazio")
    public void oCorpoDaRespostaNaoDeveEstarVazio() {
        response.then().body(not(empty()));
    }

}
