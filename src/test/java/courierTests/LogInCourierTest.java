package courierTests;

import data.BaseTest;
import io.qameta.allure.junit4.DisplayName;
import models.CourierModel;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;

import static data.DataTest.*;
import static java.net.HttpURLConnection.*;
import static org.hamcrest.CoreMatchers.equalTo;
import static org.hamcrest.CoreMatchers.notNullValue;
import static steps.CourierSteps.*;


public class LogInCourierTest extends BaseTest {
    CourierModel courier;

    @Before
    public void setUp(){
        courier = new CourierModel(LOGIN1, PASSWORD, FIRST_NAME);
        createCourier(courier);
    }

    @Test
    @DisplayName("Log In Courier Success")
    public void testLogInCourierSuccess(){
        logInCourier(courier)
                .then()
                .statusCode(HTTP_OK)
                .body("id", notNullValue());
    }

    @Test
    @DisplayName("Log In Courier Without Login Failure")
    public void testLogInCourierWithoutLoginFailure(){
        CourierModel courierModelInvalid = new CourierModel("", courier.getPassword(), courier.getFirstName());

        logInCourier(courierModelInvalid)
                .then()
                .statusCode(HTTP_BAD_REQUEST)
                .body("message", equalTo("Недостаточно данных для входа"));
    }

    @Test
    @DisplayName("Log In Courier Without Password Failure")
    public void testLogInCourierWithoutPasswordFailure(){
        CourierModel courierModelInvalid = new CourierModel(courier.getLogin(), "", courier.getFirstName());

        logInCourier(courierModelInvalid)
                .then()
                .statusCode(HTTP_BAD_REQUEST)
                .body("message", equalTo("Недостаточно данных для входа"));
    }

    @Test
    @DisplayName("Log In Not Existant Courier Failure")
    public void testLogInNotExistantCourierFailure(){
        CourierModel courierModelNotCreated = new CourierModel(LOGIN2, PASSWORD, FIRST_NAME);

        logInCourier(courierModelNotCreated)
                .then()
                .statusCode(HTTP_NOT_FOUND)
                .body("message", equalTo("Учетная запись не найдена"));
    }

    @After
    public void cleanUp(){
        if (courier != null) {
            deleteCreatedCourier(courier);
        }
    }
}
