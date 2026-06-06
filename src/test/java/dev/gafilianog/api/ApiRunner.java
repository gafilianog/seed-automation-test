package dev.gafilianog.api;

/*
 * @author Gafiliano Gapili
 * @created 06/06/2026 - 19.00
 * @project seed-automation-test
 */


import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;
import org.junit.AfterClass;
import org.junit.BeforeClass;
import org.junit.runner.RunWith;

//TODO: Check after complete if possible to upgrade to JUnit 5
@RunWith(Cucumber.class)
@CucumberOptions(
    features = "src/test/resources/features/api",
    glue = "dev.gafilianog.api.steps",
    plugin = {
        "pretty",
        "html:target/reports/api-report.html"
    },
    tags = "@api"
)
public class ApiRunner {

    @BeforeClass
    public static void beforeTests() throws Exception {}

    @AfterClass
    public static void afterClass() throws Exception {}
}
