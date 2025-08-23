package steps;

import io.qameta.allure.Step;
import io.restassured.http.ContentType;
import models.CourierModel;
import io.restassured.response.Response;

import static io.restassured.RestAssured.given;
import static java.lang.String.format;
import static steps.BaseSteps.deleteTestDataMessage;

public class CourierSteps {
    public static final String PATH_CREATE_COURIER = "/api/v1/courier";
    public static final String PATH_DELETE_COURIER = "/api/v1/courier/%s";
    public static final String PATH_LOG_IN_COURIER = "/api/v1/courier/login";

    @Step("Send POST request to /api/v1/courier")
    public static Response createCourier(CourierModel courier){
        return given()
                .contentType(ContentType.JSON)
                .body(courier)
                .log().all()
                .when()
                .post(PATH_CREATE_COURIER)
                .then()
                .log().all()
                .extract().response();
    }

    @Step("Send DELETE request to /api/v1/courier/")
    public static Response deleteCourier(String id){
        return given()
                .contentType(ContentType.JSON)
                .log().all()
                .when()
                .delete(format(PATH_DELETE_COURIER, id))
                .then()
                .log().all()
                .extract().response();
    }

    @Step("Send POST request to /api/v1/courier/login")
    public static Response logInCourier(CourierModel courier){
        return given()
                .contentType(ContentType.JSON)
                .body(courier)
                .log().all()
                .when()
                .post(PATH_LOG_IN_COURIER)
                .then()
                .log().all()
                .extract().response();
    }

    //public static final String ANSI_BLUE = "\u001B[34m";
    //public static final String ANSI_RESET = "\u001B[0m";

    @Step("Get info courier by login and password")
    public static int getIdCourier(CourierModel courierModel){
        return logInCourier(courierModel)
                .then()
                .extract().body().path("id");
    }

    @Step("Get id courier and delete by id")
    public static void deleteCreatedCourier(CourierModel courier){
        int id = getIdCourier(courier);

        deleteTestDataMessage();
        deleteCourier(String.valueOf(id));
    }

}
