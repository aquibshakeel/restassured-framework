
package com.bank.wealth.services;

import com.bank.wealth.core.ApiClient;
import io.restassured.response.Response;

public class ReqresService {

    public Response listUsers(int page) {
        return ApiClient.request().queryParam("page", page).when().get("/api/users");
    }

    public Response singleUser(int id) {
        return ApiClient.request().when().get("/api/users/{id}", id);
    }

    public Response createUser(String body) {
        return ApiClient.request().body(body).when().post("/api/users");
    }

    public Response updateUserPut(int id, String body) {
        return ApiClient.request().body(body).when().put("/api/users/{id}", id);
    }

    public Response updateUserPatch(int id, String body) {
        return ApiClient.request().body(body).when().patch("/api/users/{id}", id);
    }

    public Response deleteUser(int id) {
        return ApiClient.request().when().delete("/api/users/{id}", id);
    }

    public Response register(String body) {
        return ApiClient.request().body(body).when().post("/api/register");
    }

    public Response login(String body) {
        return ApiClient.request().body(body).when().post("/api/login");
    }
}
