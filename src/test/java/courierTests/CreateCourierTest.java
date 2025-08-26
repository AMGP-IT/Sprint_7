package courierTests;

import data.BaseTest;
import io.qameta.allure.junit4.DisplayName;
import models.CourierModel;
import org.junit.After;
import org.junit.Test;

import static data.DataTest.*;
import static java.net.HttpURLConnection.*;
import static org.hamcrest.CoreMatchers.equalTo;
import static steps.CourierSteps.*;


public class CreateCourierTest extends BaseTest {
    CourierModel courier;

    @Test
    @DisplayName("Create Courier Success")
    public void testCreateCourierSuccess(){
        courier = new CourierModel(LOGIN1, PASSWORD, FIRST_NAME);

        createCourier(courier)
                .then()
                .statusCode(HTTP_CREATED)
                .body("ok", equalTo(true));

    }

    @Test
    @DisplayName("Create Two Identical Courier Failure")
    public void testCreateTwoIdenticalCourierFailure(){
        courier = new CourierModel(LOGIN1, PASSWORD, FIRST_NAME);

        createCourier(courier);

        createCourier(courier)
                .then()
                .statusCode(HTTP_CONFLICT)
                .body("message", equalTo("Этот логин уже используется"));
    }

    @Test
    @DisplayName("Create Courier Without Login Failure")
    public void testCreateCourierWithoutLoginFailure(){
        courier = new CourierModel(null, PASSWORD, FIRST_NAME);

        createCourier(courier)
                .then()
                .statusCode(HTTP_BAD_REQUEST)
                .body("message", equalTo("Недостаточно данных для создания учетной записи"));
        courier = null;
    }

    @Test
    @DisplayName("Create Courier Without Password Failure")
    public void testCreateCourierWithoutPasswordFailure(){
        courier = new CourierModel(LOGIN1, null, FIRST_NAME);

        createCourier(courier)
                .then()
                .statusCode(HTTP_BAD_REQUEST)
                .body("message", equalTo("Недостаточно данных для создания учетной записи"));
        courier = null;
    }

    @Test
    @DisplayName("Create Courier Without First Name Success")
    public void testCreateCourierWithoutFirstNameSuccess(){
        courier = new CourierModel(LOGIN1, PASSWORD, null);

        createCourier(courier)
                .then()
                .statusCode(HTTP_CREATED)
                .body("ok", equalTo(true));
    }

    @After
    public void cleanUp(){
        if (courier != null) {
            deleteCreatedCourier(courier);
        }
    }
}
