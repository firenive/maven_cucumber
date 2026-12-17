import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
        features = "classpath:features/chapter7",
        glue = {"steps", "hooks"},
        tags = "@withdrawal",
        plugin = {
                "pretty",
                "html:target/cucumber-testng-report.html"
        },
        snippets = CucumberOptions.SnippetType.CAMELCASE
)
public class CashWithdrawalTestNG extends AbstractTestNGCucumberTests {
}
