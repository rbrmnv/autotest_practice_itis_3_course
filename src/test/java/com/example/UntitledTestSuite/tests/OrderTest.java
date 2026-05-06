package com.example.UntitledTestSuite.tests;

import com.example.UntitledTestSuite.base.TestBase;
import com.example.UntitledTestSuite.model.AccountData;
import com.example.UntitledTestSuite.model.OrderAdressData;
import com.example.UntitledTestSuite.model.OrderAdressDataList;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.junit.runners.Parameterized;

import java.util.List;

import static org.junit.Assert.assertTrue;

@RunWith(Parameterized.class)
public class OrderTest extends TestBase {

    private final OrderAdressData address;

    public OrderTest(OrderAdressData address) {
        this.address = address;
    }

    @Parameterized.Parameters
    public static List<OrderAdressData> ordersFromXmlFile() throws Exception {
        return OrderAdressDataList.fromXml("orders.xml");
    }

    @Test
    public void testOrderCase() {
        AccountData user = new AccountData("robertromanov2018@mail.ru", "Qweasdzxc123$");
        app.getAuth().login(user);
        app.getOrder().addItemToCart();
        app.getOrder().startCheckout();
        app.getOrder().fillAddress(address);
        app.getOrder().confirmOrder();

        assertTrue(app.getDriver().getCurrentUrl().contains("checkout/completed"));
    }
}