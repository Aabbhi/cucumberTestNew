package runner;

import io.cucumber.junit.Cucumber;

import io.cucumber.junit.CucumberOptions;
import org.junit.runner.RunWith;

@RunWith(Cucumber.class)
@CucumberOptions(features = "C:\\Users\\Abhishek\\Desktop\\Eclipse project\\untitled\\src\\test\\java\\Feature\\flipkartSearch.feature",
        glue ={ "stepDefination","utilities"},
        tags= "@t or @t1"
)

public class JMDRunner1 {
}
