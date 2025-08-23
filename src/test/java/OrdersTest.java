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
    public void testGetListOrdersSuccess(){
        getListOrders()
                .then()
                .statusCode(HTTP_OK)
                .body("orders", notNullValue());
    }

    @Test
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
    public void testGetOrderByTrackWithInvalidTrackFailure(){
        getOrderByTrack(INVALID_ID)
                .then()
                .statusCode(HTTP_NOT_FOUND)
                .body("message", equalTo("Заказ не найден"));
    }

    @Test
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
