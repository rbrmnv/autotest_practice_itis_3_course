package com.example.UntitledTestSuite.base;

import com.example.UntitledTestSuite.model.AccountData;
import org.junit.Before;

public class AuthBase extends TestBase {

    @Before
    public void ensureLoggedIn() {
        AccountData user = new AccountData(Settings.LOGIN, Settings.PASSWORD);
        app.getAuth().login(user);
    }
}