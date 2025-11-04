package com.bank.wealth.tests;

import com.bank.wealth.services.ReqresService;
import com.bank.wealth.utils.JsonUtils;
import com.bank.wealth.models.AuthResponse;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;

public class LoginTests {
    private ReqresService svc = new ReqresService();

    @Test(description = "Valid login returns token")
    public void validLoginTest() {
        String body = JsonUtils.resourceAsString("data/login_success.json");
        Response r = svc.login(body);
        Assert.assertEquals(r.getStatusCode(), 200, "Status code should be 200 for valid login");
        String token = r.jsonPath().getString("token");
        Assert.assertNotNull(token, "Token should not be null for valid login");
        AuthResponse a = r.as(AuthResponse.class);
        Assert.assertNotNull(a.getToken(), "AuthResponse token should not be null");
    }

    @Test(description = "Register returns token")
    public void registerTest() {
        String body = JsonUtils.resourceAsString("data/register_success.json");
        Response r = svc.register(body);
        Assert.assertEquals(r.getStatusCode(), 200, "Status code should be 200 for register");
        String token = r.jsonPath().getString("token");
        Assert.assertNotNull(token, "Token should not be null for register");
    }
}
