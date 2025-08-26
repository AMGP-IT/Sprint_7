package OrdersTests;

import data.BaseTest;
import io.qameta.allure.junit4.DisplayName;
import models.CourierModel;
import models.OrdersModel;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;

import static data.DataTest.*;
import static java.net.HttpURLConnection.*;
import static org.hamcrest.CoreMatchers.equalTo;
import static steps.CourierSteps.*;
import static steps.OrdersSteps.*;

public class AcceptOrdersTest extends BaseTest {
    CourierModel courier;
    OrdersModel order;
    private int idCourier;
    private int idOrder;

    @Before
    public void setUp(){
        courier = new CourierModel(LOGIN1, PASSWORD, FIRST_NAME);
        createCourier(courier);
        idCourier = getIdCourier(courier);
    }

    @Test
    @DisplayName("Accept Order Success")
    public void testAcceptOrderSuccess(){
        order = new OrdersModel(FIRST_NAME, LAST_NAME, ADDRESS, METRO_STATION, PHONE, RENT_TIME, DELIVERY_TIME, COMMENT, null);
        createOrderAndSetTrackOrder(order);

        idOrder = getOrderByTrack(order.getTrack())
                .then()
                .extract().path("order.id");

        acceptOrder(String.valueOf(idOrder), String.valueOf(idCourier))
                .then()
                .statusCode(HTTP_OK)
                .body("ok", equalTo(true));
    }

    @Test
    @DisplayName("Accept Order Without Order Id Failure")
    public void testAcceptOrderWithoutOrderIdFailure(){
        acceptOrder("", String.valueOf(idCourier))
                .then()
                .statusCode(HTTP_BAD_REQUEST)
                .body("message", equalTo("Недостаточно данных для поиска"));
    }

    @Test
    @DisplayName("Accept Order With Invalid Order Id Failure")
    public void testAcceptOrderWithInvalidOrderIdFailure(){
        acceptOrder(INVALID_ID, String.valueOf(idCourier))
                .then()
                .statusCode(HTTP_NOT_FOUND)
                .body("message", equalTo("Заказа с таким id не существует"));
    }

    @Test
    @DisplayName("Accept Order Without Courier Id Failure")
    public void testAcceptOrderWithoutCourierIdFailure(){
        order = new OrdersModel(FIRST_NAME, LAST_NAME, ADDRESS, METRO_STATION, PHONE, RENT_TIME, DELIVERY_TIME, COMMENT, null);
        createOrderAndSetTrackOrder(order);

        idOrder = getOrderByTrack(order.getTrack())
                .then()
                .extract().path("order.id");

        acceptOrder(String.valueOf(idOrder), "")
                .then()
                .statusCode(HTTP_BAD_REQUEST)
                .body("message", equalTo("Недостаточно данных для поиска"));
    }

    @Test
    @DisplayName("Accept Order With Invalid Courier Id Failure")
    public void testAcceptOrderWithInvalidCourierIdFailure(){
        order = new OrdersModel(FIRST_NAME, LAST_NAME, ADDRESS, METRO_STATION, PHONE, RENT_TIME, DELIVERY_TIME, COMMENT, null);
        createOrderAndSetTrackOrder(order);

        idOrder = getOrderByTrack(order.getTrack())
                .then()
                .extract().path("order.id");

        acceptOrder(String.valueOf(idOrder), INVALID_ID)
                .then()
                .statusCode(HTTP_NOT_FOUND)
                .body("message", equalTo("Курьера с таким id не существует"));
    }

    @After
    public void cleanUp(){
        if (order != null){
            cancelOrder(order);
        }
        if (courier != null){
            deleteCreatedCourier(courier);
        }
    }
}
