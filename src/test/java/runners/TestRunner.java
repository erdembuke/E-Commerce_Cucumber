package runners;

import org.junit.platform.suite.api.IncludeEngines;
import org.junit.platform.suite.api.SelectClasspathResource;
import org.junit.platform.suite.api.Suite;

@Suite                                  // Bu sınıf bir test paketi (suite)
@IncludeEngines("cucumber")             // Bu paketi Cucumber engine'i çalıştırsın
@SelectClasspathResource("features")    // resources/features altındaki .feature'ları al
public class TestRunner {
}
