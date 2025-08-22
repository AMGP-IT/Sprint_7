package steps;

import io.restassured.http.ContentType;
import io.restassured.response.Response;
import models.OrdersModel;

import static io.restassured.RestAssured.given;

public class OrdersSteps {
    public static final String PATH_CREATE_ORDER = "/api/v1/orders";

    public static Response createOrder(OrdersModel order){
        return given()
                .contentType(ContentType.JSON)
                .body(order)
                .log().all()
                .when()
                .post(PATH_CREATE_ORDER)
                .then()
                .log().all()
                .extract().response();
    }
}
