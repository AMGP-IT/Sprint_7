package OrdersTests;

import data.BaseTest;
import io.qameta.allure.junit4.DisplayName;
import models.OrdersModel;
import org.junit.After;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.junit.runners.Parameterized;

import static data.DataTest.*;
import static java.net.HttpURLConnection.HTTP_CREATED;
import static org.hamcrest.CoreMatchers.notNullValue;
import static steps.OrdersSteps.cancelOrder;
import static steps.OrdersSteps.createOrder;

@RunWith(Parameterized.class)
public class OrdersSetColorsParametrizedTest extends BaseTest {
    OrdersModel order;
    String[] colors;
    int track;

    public OrdersSetColorsParametrizedTest(String[] colors) {
        this.colors = colors;
    }

    @Parameterized.Parameters
    public static Object[][] setColor() {
        return new Object[][] {
                {new String[] {COLOR_BLACK}},
                {new String[] {COLOR_GREY}},
                {new String[] {COLOR_BLACK, COLOR_GREY}},
                {null}
        };
    }

    @Test
    @DisplayName("Create Order Success")
    public void testCreateOrderSuccess(){
        order = new OrdersModel(FIRST_NAME, LAST_NAME, ADDRESS, METRO_STATION, PHONE, RENT_TIME, DELIVERY_TIME, COMMENT, colors);

        track = createOrder(order)
                .then()
                .statusCode(HTTP_CREATED)
                .body("track", notNullValue())
                .extract().path("track");
    }

    @After
    public void cleanUp(){
        order.setTrack(String.valueOf(track));
        cancelOrder(order);
    }
}
