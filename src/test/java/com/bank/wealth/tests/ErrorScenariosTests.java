
package com.bank.wealth.tests;

import com.bank.wealth.services.ReqresService;
import com.bank.wealth.utils.JsonUtils;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;

public class ErrorScenariosTests {
    private ReqresService svc = new ReqresService();

    @Test(description = "Single user not found returns 404")
    public void singleUserNotFoundTest() {
        Response r = svc.singleUser(23);
        Assert.assertEquals(r.getStatusCode(), 404);
    }

    @Test(description = "Login failure returns 400 and error message")
    public void invalidLoginTest() {
        String body = JsonUtils.resourceAsString("data/login_fail.json");
        Response r = svc.login(body);
        Assert.assertEquals(r.getStatusCode(), 400);
        Assert.assertTrue(r.jsonPath().getString("error").length() > 0);
    }
}
