import io.qameta.allure.junit4.DisplayName;
import models.CourierModel;
import models.OrdersModel;
import org.junit.After;
import org.junit.Test;

import static data.DataTest.*;
import static java.net.HttpURLConnection.*;
import static org.hamcrest.CoreMatchers.equalTo;
import static org.hamcrest.CoreMatchers.notNullValue;
import static steps.CourierSteps.*;
import static steps.OrdersSteps.*;

public class OrdersTest extends BaseTest {
    CourierModel courier;
    OrdersModel order;

    @Test
    @DisplayName("Get List Orders Success")
    public void testGetListOrdersSuccess(){
        getListOrders()
                .then()
                .statusCode(HTTP_OK)
                .body("orders", notNullValue());
    }

    @Test
    @DisplayName("Accept Order Success")
    public void testAcceptOrderSuccess(){
        courier = new CourierModel(LOGIN, PASSWORD, FIRST_NAME);
        createCourier(courier);
        int idCourier = getIdCourier(courier);

        order = new OrdersModel(FIRST_NAME, LAST_NAME, ADDRESS, METRO_STATION, PHONE, RENT_TIME, DELIVERY_TIME, COMMENT, null);
        int track = createOrder(order)
                .then()
                .extract().path("track");
        order.setTrack(String.valueOf(track));

        int idOrder = getOrderByTrack(String.valueOf(track))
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

        courier = new CourierModel(LOGIN, PASSWORD, FIRST_NAME);
        createCourier(courier);
        int idCourier = getIdCourier(courier);

        order = new OrdersModel(FIRST_NAME, LAST_NAME, ADDRESS, METRO_STATION, PHONE, RENT_TIME, DELIVERY_TIME, COMMENT, null);
        int track = createOrder(order)
                .then()
                .extract().path("track");
        order.setTrack(String.valueOf(track));


        acceptOrder("", String.valueOf(idCourier))
                .then()
                .statusCode(HTTP_BAD_REQUEST)
                .body("message", equalTo("Недостаточно данных для поиска"));
    }

    @Test
    @DisplayName("Accept Order With Invalid Order Id Failure")
    public void testAcceptOrderWithInvalidOrderIdFailure(){

        courier = new CourierModel(LOGIN, PASSWORD, FIRST_NAME);
        createCourier(courier);
        int idCourier = getIdCourier(courier);

        order = new OrdersModel(FIRST_NAME, LAST_NAME, ADDRESS, METRO_STATION, PHONE, RENT_TIME, DELIVERY_TIME, COMMENT, null);
        int track = createOrder(order)
                .then()
                .extract().path("track");
        order.setTrack(String.valueOf(track));


        acceptOrder(INVALID_ID, String.valueOf(idCourier))
                .then()
                .statusCode(HTTP_NOT_FOUND)
                .body("message", equalTo("Заказа с таким id не существует"));
    }

    @Test
    @DisplayName("Accept Order Without Courier Id Failure")
    public void testAcceptOrderWithoutCourierIdFailure(){
        order = new OrdersModel(FIRST_NAME, LAST_NAME, ADDRESS, METRO_STATION, PHONE, RENT_TIME, DELIVERY_TIME, COMMENT, null);
        int track = createOrder(order)
                .then()
                .extract().path("track");
        order.setTrack(String.valueOf(track));

        int idOrder = getOrderByTrack(String.valueOf(track))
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
        int track = createOrder(order)
                .then()
                .extract().path("track");
        order.setTrack(String.valueOf(track));

        int idOrder = getOrderByTrack(String.valueOf(track))
                .then()
                .extract().path("order.id");

        acceptOrder(String.valueOf(idOrder), INVALID_ID)
                .then()
                .statusCode(HTTP_NOT_FOUND)
                .body("message", equalTo("Курьера с таким id не существует"));
    }

    @Test
    @DisplayName("Get Order By Track Success")
    public void testGetOrderByTrackSuccess(){
        order = new OrdersModel(FIRST_NAME, LAST_NAME, ADDRESS, METRO_STATION, PHONE, RENT_TIME, DELIVERY_TIME, COMMENT, null);
        int track = createOrder(order)
                .then()
                .extract().path("track");
        order.setTrack(String.valueOf(track));

        getOrderByTrack(String.valueOf(track))
                .then()
                .statusCode(HTTP_OK)
                .body("order", notNullValue());
    }

    @Test
    @DisplayName("Get Order By Track With Invalid Track Failure")
    public void testGetOrderByTrackWithInvalidTrackFailure(){
        getOrderByTrack(INVALID_ID)
                .then()
                .statusCode(HTTP_NOT_FOUND)
                .body("message", equalTo("Заказ не найден"));
    }

    @Test
    @DisplayName("Get Order By Track Without Track Failure")
    public void testGetOrderByTrackWithoutTrackFailure(){
        getOrderByTrack("")
                .then()
                .statusCode(HTTP_BAD_REQUEST)
                .body("message", equalTo("Недостаточно данных для поиска"));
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
