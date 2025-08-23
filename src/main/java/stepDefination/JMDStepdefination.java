package stepDefination;

import com.opencsv.CSVReader;
import com.opencsv.CSVReaderBuilder;
import com.opencsv.bean.CsvToBean;
import com.opencsv.bean.CsvToBeanBuilder;
import io.cucumber.java.en.Given;

import io.cucumber.java.en.When;
import org.testng.annotations.Test;
import pojos.TestCasesInput;
import utilities.DriverUtilities;
import utilities.FeatureContext;
import utilities.FeatureData;

import java.io.*;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.List;
import java.util.Properties;

public class JMDStepdefination {


    TestCasesInput ti=new TestCasesInput();
    @Given("God is great")
    public void god_is_great() {
        // Write code here that turns the phrase above into concrete actions
     System.out.print("JMD");
        DriverUtilities.initiateDriver();
        DriverUtilities.openBrowser("https://www.orangehrm.com/");
    }

    @When("Read the file {string} using config file")
    public void readTheFileUsingConfigFile(String file_name) throws IOException, InstantiationException, IllegalAccessException {

        Properties p=new Properties();
        p.load(Files.newInputStream(Paths.get("C:\\\\\\\\Users\\\\\\\\Abhishek\\\\\\\\Desktop\\\\\\\\Eclipse project\\\\\\\\untitled\\\\\\\\src\\\\\\\\test\\\\\\\\files.properties")));
        String testCaseFileName= p.get("internalTestCases").toString();
        System.out.print(testCaseFileName);
        FileReader filereader = new FileReader(testCaseFileName);
        CSVReader csvReader = new CSVReaderBuilder(filereader).build();
        List<TestCasesInput> n= new CsvToBeanBuilder<TestCasesInput>(csvReader).withType(TestCasesInput.class)
                .withSeparator(',')
                .withIgnoreLeadingWhiteSpace(true)
                .withIgnoreEmptyLine(true)
                .withSkipLines(0)
                .build()
                .parse();
        System.out.println("0----"+n.size());

        System.out.println(n.get(0).getName());
        System.out.println(n.get(1).getName());
        FeatureContext fc=new FeatureContext();
        fc.setL(n);
        fc.setT(n.get(1));
        FeatureData.featureda.set(fc);


        System.out.println("hfdhgdhghgchfdgf"+FeatureData.featureda.get().getL().get(0).getName());









    }
}
