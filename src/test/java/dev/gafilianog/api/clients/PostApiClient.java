package dev.gafilianog.api.clients;

/*
 * @author Gafiliano Gapili
 * @created 06/06/2026 - 21.38
 * @project seed-automation-test
 */


import dev.gafilianog.api.models.PostReq;
import dev.gafilianog.api.models.PostRes;
import dev.gafilianog.api.utils.PostContext;
import io.restassured.response.Response;

import java.util.Arrays;

import static io.restassured.RestAssured.given;

public class PostApiClient {

    private static final String BASE_URL = "https://jsonplaceholder.typicode.com/";
    private final PostContext ctx;

    public PostApiClient(PostContext ctx) {
        this.ctx = ctx;
    }

    public void createPost(PostReq req) {
        Response res = given()
            .baseUri(BASE_URL)
            .contentType("application/json")
            .body(req)
            .when()
            .post("/posts");

        res.getBody().prettyPrint();

        ctx.setRawResponse(res);
        ctx.setPostResponse(res.as(PostRes.class));
    }

    public void retrievePosts() {
        Response res = given()
            .baseUri(BASE_URL)
            .when()
            .get("/posts");

        res.getBody().prettyPrint();

        ctx.setRawResponse(res);
        ctx.setPostResponseList(Arrays.asList(res.as(PostRes[].class)));
    }

    public void deletePost(int id) {
        Response res = given()
            .baseUri(BASE_URL)
            .when()
            .delete("/posts/" + id);

        res.getBody().prettyPrint();

        ctx.setRawResponse(res);
    }

    public void updatePost(int id, PostReq req) {
        Response res = given()
            .baseUri(BASE_URL)
            .contentType("application/json")
            .body(req)
            .when()
            .put("/posts" + id);

        res.getBody().prettyPrint();

        ctx.setRawResponse(res);
        ctx.setPostResponse(res.as(PostRes.class));
    }
}
