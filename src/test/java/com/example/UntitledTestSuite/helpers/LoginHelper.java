package com.example.UntitledTestSuite.helpers;

import com.example.UntitledTestSuite.base.ApplicationManager;
import com.example.UntitledTestSuite.base.HelperBase;
import com.example.UntitledTestSuite.base.Settings;
import com.example.UntitledTestSuite.model.AccountData;
import org.openqa.selenium.By;

public class LoginHelper extends HelperBase {

    public LoginHelper(ApplicationManager app) {
        super(app);
    }

    public boolean isLoggedIn() {
        return !driver.findElements(By.linkText("Log out")).isEmpty();
    }

    public boolean isLoggedIn(String username) {
        return isLoggedIn()
                && driver.findElements(By.cssSelector(".header-links a.account"))
                .stream().anyMatch(e -> e.getText().equals(username));
    }

    public void logout() {
        driver.findElement(By.linkText("Log out")).click();
    }

    public void login(AccountData user) {
        if (isLoggedIn()) {
            if (isLoggedIn(user.getUsername())) {
                return;
            }
            logout();
        }
        driver.get(Settings.BASE_URL + "login");
        driver.findElement(By.id("Email")).clear();
        driver.findElement(By.id("Email")).sendKeys(user.getUsername());
        driver.findElement(By.id("Password")).clear();
        driver.findElement(By.id("Password")).sendKeys(user.getPassword());
        driver.findElement(By.xpath("//input[@value='Log in']")).click();
    }
}