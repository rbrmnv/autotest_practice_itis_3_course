package com.example.UntitledTestSuite.tests;

import com.example.UntitledTestSuite.base.Settings;
import com.example.UntitledTestSuite.base.TestBase;
import com.example.UntitledTestSuite.model.AccountData;
import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;

public class LoginTests extends TestBase {

    @Before
    public void ensureLoggedOut() {
        if (app.getAuth().isLoggedIn()) {
            app.getAuth().logout();
        }
    }

    @Test
    public void loginWithValidData() {
        AccountData user = new AccountData(Settings.LOGIN, Settings.PASSWORD);
        app.getAuth().login(user);
        Assert.assertTrue(app.getAuth().isLoggedIn(user.getUsername()));
    }

    @Test
    public void loginWithInvalidData() {
        AccountData user = new AccountData(Settings.LOGIN, "wrongPassword123!");
        app.getAuth().login(user);
        Assert.assertFalse(app.getAuth().isLoggedIn());
        Assert.assertFalse(
                app.getDriver().findElements(By.cssSelector(".message-error, .validation-summary-errors")).isEmpty()
        );
    }
}