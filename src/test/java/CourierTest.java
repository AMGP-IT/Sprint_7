import io.qameta.allure.junit4.DisplayName;
import models.CourierModel;
import org.junit.After;
import org.junit.Test;

import static data.DataTest.*;
import static java.net.HttpURLConnection.*;
import static org.hamcrest.CoreMatchers.equalTo;
import static org.hamcrest.CoreMatchers.notNullValue;
import static steps.CourierSteps.*;


public class CourierTest extends BaseTest {
    CourierModel courier;

    @Test
    @DisplayName("Create Courier Success")
    public void testCreateCourierSuccess(){
        courier = new CourierModel(LOGIN, PASSWORD, FIRST_NAME);

        createCourier(courier)
                .then()
                .statusCode(HTTP_CREATED)
                .body("ok", equalTo(true));

    }

    @Test
    @DisplayName("Create Two Identical Courier Failure")
    public void testCreateTwoIdenticalCourierFailure(){
        courier = new CourierModel(LOGIN, PASSWORD, FIRST_NAME);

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
        courier = new CourierModel(LOGIN, null, FIRST_NAME);

        createCourier(courier)
                .then()
                .statusCode(HTTP_BAD_REQUEST)
                .body("message", equalTo("Недостаточно данных для создания учетной записи"));
        courier = null;
    }

    @Test
    @DisplayName("Create Courier Without First Name Success")
    public void testCreateCourierWithoutFirstNameSuccess(){
        courier = new CourierModel(LOGIN, PASSWORD, null);

        createCourier(courier)
                .then()
                .statusCode(HTTP_CREATED)
                .body("ok", equalTo(true));
    }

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
        courier = new CourierModel("", PASSWORD, null);

        logInCourier(courier)
                .then()
                .statusCode(HTTP_BAD_REQUEST)
                .body("message", equalTo("Недостаточно данных для входа"));
        courier = null;
    }

    @Test
    @DisplayName("Log In Courier Without Password Failure")
    public void testLogInCourierWithoutPasswordFailure(){
        courier = new CourierModel(LOGIN, "", null);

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

    @Test
    @DisplayName("Delete Courier Success")
    public void testDeleteCourierSuccess(){
        courier = new CourierModel(LOGIN, PASSWORD, FIRST_NAME);

        createCourier(courier);
        int id = getIdCourier(courier);
        deleteCourier(String.valueOf(id))
                .then()
                .statusCode(HTTP_OK)
                .body("ok", equalTo(true));
        courier = null;
    }

    @Test
    @DisplayName("Delete Courier Without Id Failure")
    public void testDeleteCourierWithoutIdFailure(){
        deleteCourier("")
                .then()
                .statusCode(HTTP_BAD_REQUEST)
                .body("message", equalTo("Недостаточно данных для удаления курьера"));
    }

    @Test
    @DisplayName("Delete Courier Not Existant Id Failure")
    public void testDeleteCourierNotExistantIdFailure(){
        deleteCourier(INVALID_ID)
                .then()
                .statusCode(HTTP_NOT_FOUND)
                .body("message", equalTo("Курьера с таким id нет"));
    }

    @After
    public void cleanUp(){
        if (courier != null) {
            deleteCreatedCourier(courier);
        }
    }
}
