
package com.bank.wealth.tests;

import com.bank.wealth.services.ReqresService;
import com.bank.wealth.utils.JsonUtils;
import com.bank.wealth.utils.SchemaValidator;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;

public class UserAPITests {
    private ReqresService svc = new ReqresService();

    @Test(description = "Create and validate user")
    public void createUserTest() {
        String body = JsonUtils.resourceAsString("data/create_user.json");
        Response r = svc.createUser(body);
        Assert.assertEquals(r.getStatusCode(), 201);
        Assert.assertEquals(r.jsonPath().getString("name"), "morpheus");
    }

    @Test(description = "List users and validate schema")
    public void listUsersSchemaTest() {
        Response r = svc.listUsers(2);
        Assert.assertEquals(r.getStatusCode(), 200);
        Assert.assertTrue(r.jsonPath().getList("data").size() > 0);
        SchemaValidator.validateResponseSchema(r, "schemas/list_users_schema.json");
    }

    @Test(description = "Update user with PATCH and validate fields")
    public void updateUserPatchTest() {
        String body = JsonUtils.resourceAsString("data/update_user.json");
        Response r = svc.updateUserPatch(2, body);
        Assert.assertTrue(r.getStatusCode() == 200 || r.getStatusCode() == 201);
        Assert.assertNotNull(r.jsonPath().getString("updatedAt"));
    }
}
