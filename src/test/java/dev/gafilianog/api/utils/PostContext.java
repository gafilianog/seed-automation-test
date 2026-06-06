package dev.gafilianog.api.utils;

/*
 * @author Gafiliano Gapili
 * @created 06/06/2026 - 20.31
 * @project seed-automation-test
 */


import dev.gafilianog.api.models.PostRes;
import io.restassured.response.Response;

import java.util.List;

public class PostContext {

    private Response rawResponse;
    private PostRes postResponse;
    private List<PostRes> postResponseList;

    public Response getRawResponse() {
        return rawResponse;
    }

    public void setRawResponse(Response rawResponse) {
        this.rawResponse = rawResponse;
    }

    public PostRes getPostResponse() {
        return postResponse;
    }

    public void setPostResponse(PostRes postResponse) {
        this.postResponse = postResponse;
    }

    public List<PostRes> getPostResponseList() {
        return postResponseList;
    }

    public void setPostResponseList(List<PostRes> postResponseList) {
        this.postResponseList = postResponseList;
    }
}
