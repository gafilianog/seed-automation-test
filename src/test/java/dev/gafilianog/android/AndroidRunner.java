package dev.gafilianog.android;

/*
 * @author Gafiliano Gapili
 * @created 07/06/2026 - 16.34
 * @project seed-automation-test
 */


import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;
import org.junit.AfterClass;
import org.junit.BeforeClass;
import org.junit.runner.RunWith;

@RunWith(Cucumber.class)
@CucumberOptions(
    features = "src/test/resources/features/android",
    glue = "dev.gafilianog.android.steps",
    plugin = {
        "pretty",
        "html:target/reports/android-report.html"
    },
    tags = "@LoginSuccess"
)
public class AndroidRunner {

    @BeforeClass
    public static void beforeTests() throws Exception {}

    @AfterClass
    public static void afterClass() throws Exception {}
}
