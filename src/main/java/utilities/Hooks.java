package utilities;


import io.cucumber.java.After;
import io.cucumber.java.Before;

import java.net.MalformedURLException;

public  class Hooks {

        @Before
        public void beforeScenario() throws MalformedURLException {
            // This code will run before each scenario
            System.out.println("This will run before the scenario");
            DriverUtilities.initiateDriver();


        }
        @After
    public void afterScenario() throws MalformedURLException {
        // This code will run before each scenario
        System.out.println("This will run after the scenario");
        DriverManager.getDriver().quit();


    }
    }
