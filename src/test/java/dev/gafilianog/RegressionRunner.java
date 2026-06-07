package dev.gafilianog;

/*
 * @author Gafiliano Gapili
 * @created 07/06/2026 - 20.58
 * @project seed-automation-test
 */


import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;
import org.junit.runner.RunWith;

@RunWith(Cucumber.class)
@CucumberOptions(
    features = "src/test/resources/features",
    glue     = {
        "dev.gafilianog.api.steps",
        "dev.gafilianog.web.steps",
        "dev.gafilianog.android.steps",
        "dev.gafilianog.hooks"
    },
    plugin   = {
        "pretty",
        "html:target/reports/regression-report.html"
    },
    tags     = "@Regression"
)
public class RegressionRunner {
}
