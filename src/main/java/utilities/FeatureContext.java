package utilities;

import pojos.TestCasesInput;

import java.util.List;

public class FeatureContext {


    public List<TestCasesInput> getL() {
        return l;
    }

    public void setL(List<TestCasesInput> l) {
        this.l = l;
    }

    List<TestCasesInput> l;

    public TestCasesInput getT() {
        return t;
    }

    public void setT(TestCasesInput t) {
        this.t = t;
    }

    TestCasesInput t;

}
