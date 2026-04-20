package com.qa.runners;

import org.junit.runner.RunWith;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;

@RunWith(Cucumber.class)
@CucumberOptions(
		features = {"src/test/resources/features"},
		glue = {"com.qa.tests"},
		plugin = {"pretty", "html:target/report.html",
				"rerun:target/failedtests.txt"},
		tags = "not @Regression"
		)
public class DatatableRunner {

}
