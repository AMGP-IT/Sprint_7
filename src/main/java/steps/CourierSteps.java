package steps;

import io.restassured.http.ContentType;
import models.CourierModel;
import io.restassured.response.Response;

import static io.restassured.RestAssured.given;
import static java.lang.String.format;

public class CourierSteps {
    public static final String PATH_CREATE_COURIER = "/api/v1/courier";
    public static final String PATH_DELETE_COURIER = "/api/v1/courier/%s";
    public static final String PATH_GET_ID_COURIER = "/api/v1/courier/login";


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

    public static Response deleteCourier(String id){
        return given()
                .contentType(ContentType.JSON)
                .when()
                .delete(format(PATH_DELETE_COURIER, id))
                .then()
                .log().all()
                .extract().response();
    }

    public static Response logInCourier(CourierModel courier){
        return given()
                .contentType(ContentType.JSON)
                .body(courier)
                .when()
                .post(PATH_GET_ID_COURIER)
                .then()
                .log().all()
                .extract().response();
    }

    //public static final String ANSI_BLUE = "\u001B[34m";
    //public static final String ANSI_RESET = "\u001B[0m";

    public static int getIdCourier(CourierModel courierModel){
        return logInCourier(courierModel)
                .then()
                .extract().body().path("id");
    }

    public static void deleteCreatedCourier(CourierModel courier){
        int id = getIdCourier(courier);

        System.out.println("\u001B[34m!!!!!Удаление тестовых данных!!!!!\u001B[0m");
        deleteCourier(String.valueOf(id));
    }

}
