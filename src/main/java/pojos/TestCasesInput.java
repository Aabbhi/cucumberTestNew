package pojos;

import com.opencsv.bean.CsvBindByName;
import io.cucumber.java.it.Data;


public class TestCasesInput {

    @CsvBindByName(column = "testCaseName")
    public  String name;

    @CsvBindByName(column = "input")
    public  String input;

    public  String getInput() {
        return input;
    }

    public  void setInput(String input) {
        this.input = input;
    }



    public  String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }



}
