package steps;

import io.qameta.allure.Step;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import models.OrdersModel;

import static io.restassured.RestAssured.given;
import static java.lang.String.format;
import static steps.BaseSteps.deleteTestDataMessage;

public class OrdersSteps {
    public static final String PATH_CREATE_ORDER = "/api/v1/orders";
    public static final String PATH_CANCEL_ORDER = "/api/v1/orders/cancel";
    public static final String PATH_ACCEPT_ORDER = "/api/v1/orders/accept/%s?courierId=%s";
    public static final String PATH_TRACK_ORDER = "/api/v1/orders/track?t=%s";

    @Step("Send POST request to /api/v1/orders")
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

    @Step("Send GET request to /api/v1/orders/track")
    public static Response getOrderByTrack(String track){
        return given()
                .contentType(ContentType.JSON)
                .log().all()
                .when()
                .get(format(PATH_TRACK_ORDER, track))
                .then()
                .log().all()
                .extract().response();

    }

    @Step("Send PUT request to /api/v1/orders/accept/:id")
    public static Response acceptOrder(String id, String courierId){
        return given()
                .contentType(ContentType.JSON)
                .log().all()
                .when()
                .put(format(PATH_ACCEPT_ORDER, id, courierId))
                .then()
                .log().all()
                .extract().response();
    }

    @Step("Send GET request to /api/v1/orders")
    public static Response getListOrders(){
        return given()
                .contentType(ContentType.JSON)
                .log().all()
                .when()
                .get(PATH_CREATE_ORDER)
                .then()
                .log().all()
                .extract().response();
    }

    @Step("Send put request to /api/v1/orders/cancel")
    public static void cancelOrder(OrdersModel order){
        deleteTestDataMessage();

        given()
                .contentType(ContentType.JSON)
                .body(order)
                .log().all()
                .when()
                .put(PATH_CANCEL_ORDER)
                .then()
                .log().all()
                .extract().response();
    }

    @Step("Send POST request to /api/v1/orders and set track order")
    public static void createOrderAndSetTrackOrder(OrdersModel order){
        int track = createOrder(order)
                .then()
                .extract().path("track");
        order.setTrack(String.valueOf(track));
    }
}
