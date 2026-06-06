package dev.gafilianog.api.utils;

/*
 * @author Gafiliano Gapili
 * @created 06/06/2026 - 22.12
 * @project seed-automation-test
 */


import io.restassured.module.jsv.JsonSchemaValidator;
import io.restassured.response.Response;

public class SchemaValidator {

    public static void validate(Response res, String schemaFilename) {
        res
            .then()
            .assertThat()
            .body(JsonSchemaValidator.matchesJsonSchemaInClasspath(
                "schemas/" + schemaFilename
            ));
    }
}
