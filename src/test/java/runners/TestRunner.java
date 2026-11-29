package runners;

import org.junit.platform.suite.api.IncludeEngines;
import org.junit.platform.suite.api.SelectClasspathResource;
import org.junit.platform.suite.api.Suite;

/**
 * Entry point for running all Cucumber features with the JUnit 5 Platform.
 * Cucumber options (glue, plugins, tags, parallel) live in junit-platform.properties
 * so they can be overriden with -D on the command line
 */
@Suite
@IncludeEngines("cucumber")
@SelectClasspathResource("features")
public class TestRunner {
}
