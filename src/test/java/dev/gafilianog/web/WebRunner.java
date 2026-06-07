package dev.gafilianog.web;

/*
 * @author Gafiliano Gapili
 * @created 06/06/2026 - 17.24
 * @project seed-automation-test
 */


import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;
import org.junit.AfterClass;
import org.junit.BeforeClass;
import org.junit.runner.RunWith;

@RunWith(Cucumber.class)
@CucumberOptions(
    features = "src/test/resources/features/web",
    glue = "dev.gafilianog.web.steps",
    plugin = {
        "pretty",
        "html:target/reports/web-report.html"
    },
    tags = "@web"
)
public class WebRunner {

    @BeforeClass
    public static void beforeTests() throws Exception {}

    @AfterClass
    public static void afterClass() throws Exception {}
}

//TODO: create note to setup logged in state:
/*
/Applications/Google\ Chrome.app/Contents/MacOS/Google\ Chrome \
  --remote-debugging-port=9333 \
  --user-data-dir="$HOME/IdeaProjects/chrome-dummy-profile"
 */
// correspond to port in WebDriverManager.java