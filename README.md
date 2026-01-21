# TodoMVC Automation Framework

## Overview:
This repository contains an automation testing framework developed for the TodoMVC application, based on the following user story.

User Story:
As a user, I should be able to manage my todos effectively.

Based on this user story, 7 acceptance criteria were identified, designed, and automated.
Each acceptance criterion is implemented as an individual scenario in the Cucumber feature file, following a BDD approach.

## Implementation Strategy:
The framework is designed using the following approach-
	•	Selenium WebDriver for browser automation
	•	Java as the programming language
	•	Cucumber BDD for readable and business-friendly test scenarios
	•	Page Object Model (POM) for reusable & maintainable UI interactions
	•	Extent Reports for detailed test execution reports with screenshots
	•	Maven for dependency and build management
	•	Hooks for centralized browser management and automatic screenshot capture

## Project Structure:
todomvc-automation/
├── pom.xml
├── README.md
├── src
│   ├── main
│   │   ├── java
│   │   │   ├── com.cognizant.pages
│   │   │   └── com.cognizant.utils
│   │   └── resources
│   │       └── config.properties
│   ├── test
│   │   ├── java
│   │   │   ├── com.cognizant.hooks
│   │   │   ├── com.cognizant.runner
│   │   │   └── com.cognizant.stepdefinitions
│   │   └── resources
│   │       └── features
│   │           
├── target
│   ├── extent-report.html
│   └── test-output
└── Maven Dependencies

## Package Responsibilities:
	•	com.cognizant.pages
		Page Object Model (POM) classes containing UI locators and reusable page actions.
	•	com.cognizant.utils
		Common utilities such as WebDriver management, configuration handling, and Extent Report helpers.
	•	com.cognizant.hooks
		Cucumber hooks for browser setup/teardown and Extent Report lifecycle management.
	•	com.cognizant.runner
		Cucumber TestNG runner class with tag-based execution support.
	•	com.cognizant.stepdefinitions
		Step definition classes that map Gherkin steps to automation logic.
	•	features
		Cucumber feature files defining acceptance criteria using Gherkin syntax.
	•	target
		Contains generated execution artifacts including the Extent HTML test report.

## How to run the Tests
The framework supports tag-based execution. You can control which tests to run by updating the tag in @CucumberOptions within the TestRunner class.

Step 1: Open TestRunner
	Navigate to the following file:
	/todomvc/src/test/java/com/cognizant/runner/TestRunner.java

Step 2: Update Test Tags
	Modify the tag value in @CucumberOptions as required:
	-Tag to run all 7 test cases: @testtodo
	-Tag to run individual test cases:
	@todo1
	@todo2
	@todo3
	@todo4
	@todo5
	@todo6
	@todo7

Step 3: Execute the Tests
	•	Right-click on TestRunner.java
	•	Select Run As → TestNG Test (or use your IDE’s standard run option)

## Test Report:
After execution, a detailed Extent Report with screenshots is generated in below path:
/todomvc/target/extent-report.html

To View the report:
	•	Right-click on extent-report.html
	•	Select Open with Browser

The report includes:
	•	Scenario name
	•	Step description
	•	Screenshot after each step
	•	Pass/Fail status
