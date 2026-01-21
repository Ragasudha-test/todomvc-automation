package com.cognizant.runner;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(features = "src/test/resources/features", glue = { "com.cognizant.stepdefinitions",
		"com.cognizant.hooks" }, tags = ("@testtodo"), monochrome = true)
public class TestRunner extends AbstractTestNGCucumberTests {
}
