package OrdersTests;

import data.BaseTest;
import io.qameta.allure.junit4.DisplayName;
import org.junit.Test;

import static java.net.HttpURLConnection.HTTP_OK;
import static org.hamcrest.CoreMatchers.notNullValue;
import static steps.OrdersSteps.getListOrders;


public class GetListOrdersTest extends BaseTest {

    @Test
    @DisplayName("Get List Orders Success")
    public void testGetListOrdersSuccess(){
        getListOrders()
                .then()
                .statusCode(HTTP_OK)
                .body("orders", notNullValue());
    }

}
