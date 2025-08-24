package courierTests;

import data.BaseTest;
import io.qameta.allure.junit4.DisplayName;
import models.CourierModel;
import org.junit.After;
import org.junit.Test;

import static data.DataTest.*;
import static java.net.HttpURLConnection.*;
import static org.hamcrest.CoreMatchers.equalTo;
import static org.hamcrest.CoreMatchers.notNullValue;
import static steps.CourierSteps.*;


public class LogInCourierTest extends BaseTest {
    CourierModel courier;

    @Test
    @DisplayName("Log In Courier Success")
    public void testLogInCourierSuccess(){
        courier = new CourierModel(LOGIN, PASSWORD, FIRST_NAME);

        createCourier(courier);

        logInCourier(courier)
                .then()
                .statusCode(HTTP_OK)
                .body("id", notNullValue());
    }

    @Test
    @DisplayName("Log In Courier Without Login Failure")
    public void testLogInCourierWithoutLoginFailure(){
        courier = new CourierModel("", PASSWORD, FIRST_NAME);

        logInCourier(courier)
                .then()
                .statusCode(HTTP_BAD_REQUEST)
                .body("message", equalTo("Недостаточно данных для входа"));
        courier = null;
    }

    @Test
    @DisplayName("Log In Courier Without Password Failure")
    public void testLogInCourierWithoutPasswordFailure(){
        courier = new CourierModel(LOGIN, "", FIRST_NAME);

        logInCourier(courier)
                .then()
                .statusCode(HTTP_BAD_REQUEST)
                .body("message", equalTo("Недостаточно данных для входа"));
        courier = null;
    }

    @Test
    @DisplayName("Log In Not Existant Courier Failure")
    public void testLogInNotExistantCourierFailure(){
        courier = new CourierModel(LOGIN, PASSWORD, FIRST_NAME);

        logInCourier(courier)
                .then()
                .statusCode(HTTP_NOT_FOUND)
                .body("message", equalTo("Учетная запись не найдена"));
        courier = null;
    }

    @After
    public void cleanUp(){
        if (courier != null) {
            deleteCreatedCourier(courier);
        }
    }
}
