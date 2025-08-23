package utilities;

import pojos.TestCasesInput;

public class FeatureData {

    public static ThreadLocal<FeatureContext> featureda=new ThreadLocal<>();
    public static ThreadLocal<FeatureContext> getFeatureda() {
        return featureda;
    }

    public void setFeatureda(ThreadLocal<FeatureContext> featureda) {
        FeatureData.featureda = featureda;
    }




}
