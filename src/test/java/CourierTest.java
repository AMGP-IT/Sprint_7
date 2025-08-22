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
    boolean skipDeleteTestData = false;

    @Test
    public void testCreateCourierSuccess(){
        courier = new CourierModel(LOGIN, PASSWORD, FIRST_NAME);

        createCourier(courier)
                .then()
                .statusCode(HTTP_CREATED)
                .body("ok", equalTo(true));

    }

    @Test
    public void testCreateTwoIdenticalCourierFailure(){
        courier = new CourierModel(LOGIN, PASSWORD, FIRST_NAME);

        createCourier(courier);

        createCourier(courier)
                .then()
                .statusCode(HTTP_CONFLICT)
                .body("message", equalTo("Этот логин уже используется"));
    }

    @Test
    public void testCreateCourierWithoutLoginFailure(){
        courier = new CourierModel(null, PASSWORD, FIRST_NAME);
        skipDeleteTestData = true;

        createCourier(courier)
                .then()
                .statusCode(HTTP_BAD_REQUEST)
                .body("message", equalTo("Недостаточно данных для создания учетной записи"));
    }

    @Test
    public void testCreateCourierWithoutPasswordFailure(){
        courier = new CourierModel(LOGIN, null, FIRST_NAME);
        skipDeleteTestData = true;

        createCourier(courier)
                .then()
                .statusCode(HTTP_BAD_REQUEST)
                .body("message", equalTo("Недостаточно данных для создания учетной записи"));
    }

    @Test
    public void testCreateCourierWithoutFirstNameSuccess(){
        courier = new CourierModel(LOGIN, PASSWORD, null);

        createCourier(courier)
                .then()
                .statusCode(HTTP_CREATED)
                .body("ok", equalTo(true));
    }

    @Test
    public void testLogInCourierSuccess(){
        courier = new CourierModel(LOGIN, PASSWORD, FIRST_NAME);

        createCourier(courier);

        logInCourier(courier)
                .then()
                .statusCode(HTTP_OK)
                .body("id", notNullValue());
    }

    @Test
    public void testLogInCourierWithoutLoginFailure(){
        courier = new CourierModel(null, PASSWORD, FIRST_NAME);
        skipDeleteTestData = true;

        logInCourier(courier)
                .then()
                .statusCode(HTTP_BAD_REQUEST)
                .body("message", equalTo("Недостаточно данных для входа"));
    }

    @Test
    public void testLogInCourierWithoutPasswordFailure(){
        courier = new CourierModel(LOGIN, null, FIRST_NAME);
        skipDeleteTestData = true;

        logInCourier(courier)
                .then()
                .statusCode(HTTP_BAD_REQUEST)
                .body("message", equalTo("Недостаточно данных для входа"));
    }

    @Test
    public void testLogInNotExistantCourierFailure(){
        courier = new CourierModel(LOGIN, PASSWORD, FIRST_NAME);
        skipDeleteTestData = true;

        logInCourier(courier)
                .then()
                .statusCode(HTTP_NOT_FOUND)
                .body("message", equalTo("Учетная запись не найдена"));
    }

    @Test
    public void testDeleteCourierSuccess(){
        courier = new CourierModel(LOGIN, PASSWORD, FIRST_NAME);
        skipDeleteTestData = true;

        createCourier(courier);
        int id = getIdCourier(courier);
        deleteCourier(String.valueOf(id))
                .then()
                .statusCode(HTTP_OK)
                .body("ok", equalTo(true));
    }

    @Test
    public void testDeleteCourierWithoutIdFailure(){
        skipDeleteTestData = true;

        deleteCourier("")
                .then()
                .statusCode(HTTP_BAD_REQUEST)
                .body("message", equalTo("Недостаточно данных для удаления курьера"));
    }

    @Test
    public void testDeleteCourierNotExistantIdFailure(){
        skipDeleteTestData = true;

        deleteCourier(INVALID_ID)
                .then()
                .statusCode(HTTP_NOT_FOUND)
                .body("message", equalTo("Курьера с таким id нет"));
    }

    @After
    public void cleanUp(){
        if (!skipDeleteTestData) {
            deleteCreatedCourier(courier);
        }
    }
}
