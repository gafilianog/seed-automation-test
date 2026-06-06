package dev.gafilianog.api.steps;

/*
 * @author Gafiliano Gapili
 * @created 06/06/2026 - 22.51
 * @project seed-automation-test
 */

import dev.gafilianog.api.clients.PostApiClient;
import dev.gafilianog.api.models.PostReq;
import dev.gafilianog.api.models.PostRes;
import dev.gafilianog.api.utils.PostContext;
import dev.gafilianog.api.utils.SchemaValidator;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.junit.Assert;

import java.util.List;

public class PostSteps {

    private final PostContext ctx;
    private final PostApiClient client;

    public PostSteps(PostContext ctx) {
        this.ctx = ctx;
        this.client = new PostApiClient(ctx);
    }

    @When("user creates a post with title {string} body {string} and userId {int}")
    public void userCreatesPost(String title, String body, int userId) {
        client.createPost(new PostReq(
            title,
            body,
            userId
        ));
    }

    @Then("response status should be {int}")
    public void responseStatusShouldBeSuccess(int expectedStatusCode) {
        Assert.assertEquals(expectedStatusCode, ctx.getRawResponse().getStatusCode());
    }

    @And("response should contain title {string} body {string} and userId {int}")
    public void responseShouldContain(String title, String body, int userId) {
        Assert.assertEquals(title, ctx.getPostResponse().title());
        Assert.assertEquals(body, ctx.getPostResponse().body());
        Assert.assertEquals(userId, ctx.getPostResponse().userId());
    }

    @And("response should be valid against {string} schema")
    public void responseShouldBeValidAgainstSchema(String schemaFilename) {
        SchemaValidator.validate(ctx.getRawResponse(), schemaFilename);
    }

    @When("user retrieves all posts")
    public void userRetrievesAllPosts() {
        client.retrievePosts();
    }

    @And("all posts should have non-null id")
    public void allPostsShouldHaveNonNullId() {
        List<PostRes> posts = ctx.getPostResponseList();
        posts.forEach(post ->
            Assert.assertNotNull("id should not be null", post.id())
        );
    }

    @When("user deletes post with id {int}")
    public void userDeletesPostById(int id) {
        client.deletePost(id);
    }

    @And("response body should be empty object")
    public void responseBodyShouldBeEmptyObject() {
        Assert.assertEquals("{}", ctx.getRawResponse().getBody().asString().trim());
    }

    @When("user updates post {int} with title {string} body {string} and userId {int}")
    public void userUpdatesPostById(int id, String title, String body, int userId) {
        client.updatePost(id, new PostReq(
            title,
            body,
            userId
        ));
    }
}
