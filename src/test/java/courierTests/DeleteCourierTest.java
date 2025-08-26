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
import static steps.CourierSteps.*;


public class DeleteCourierTest extends BaseTest {
    CourierModel courier;

    @Before
    public void setUp(){
        courier = new CourierModel(LOGIN1, PASSWORD, FIRST_NAME);
        createCourier(courier);
    }

    @Test
    @DisplayName("Delete Courier Success")
    public void testDeleteCourierSuccess(){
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
