package runner;



import io.cucumber.junit.Cucumber;
//import io.cucumber.junit.CucumberOptions;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;
import org.junit.runner.RunWith;
import org.testng.annotations.DataProvider;
//import org.junit.runner.RunWith;


//@RunWith(Cucumber.class)
@CucumberOptions(features = "C:\\Users\\Abhishek\\Desktop\\Eclipse project\\untitled\\src\\test\\java\\Feature\\flipkartSearch.feature",
        glue ={ "stepDefination","utilities"},
        tags= "@t"
)

public class JMDRunner extends AbstractTestNGCucumberTests {

    @DataProvider(parallel = true)
    @Override
    public Object[][] scenarios() {
        return super.scenarios();
    }
}
