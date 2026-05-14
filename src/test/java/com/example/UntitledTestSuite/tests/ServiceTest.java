package com.example.UntitledTestSuite.tests;

import com.example.UntitledTestSuite.base.AuthBase;
import com.example.UntitledTestSuite.model.OrderAdressData;
import org.junit.Assert;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

public class ServiceTest extends AuthBase {

  @Test
  public void orderTest() {
    OrderAdressData address = new OrderAdressData("Казань", "ул. Пушкина", "89127231257", "123");

    app.getOrder().addItemToCart();
    app.getOrder().startCheckout();
    app.getOrder().fillAddress(address);
    app.getOrder().confirmOrder();

    WebElement thankYouHeading = app.getDriver().findElement(By.tagName("h1"));
    Assert.assertEquals("Thank you", thankYouHeading.getText());

    WebElement successMessage = app.getDriver().findElement(
            By.cssSelector(".order-completed .title strong")
    );
    Assert.assertEquals("Your order has been successfully processed!", successMessage.getText());
  }

  @Test
  public void removeFromCartTest() {
    app.getOrder().addItemToCart();
    app.getOrder().removeItemFromCart();

    Assert.assertTrue("Cart should be empty after removing item",
            app.getOrder().isCartEmpty());
  }
}