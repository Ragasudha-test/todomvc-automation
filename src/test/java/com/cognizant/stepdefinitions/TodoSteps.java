package com.cognizant.stepdefinitions;

import com.cognizant.pages.TodoPage;
import com.cognizant.utils.DriverManager;
import com.cognizant.utils.ExtentLogger;
import io.cucumber.java.en.*;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;

public class TodoSteps {

	WebDriver driver;
	TodoPage todoPage;

	public TodoSteps() {
		this.driver = DriverManager.getDriver();
		todoPage = new TodoPage(driver);
	}

	@Given("user is on the TodoMVC page")
	public void openTodoApp() {
		todoPage.openApp();
		ExtentLogger.logStep("User is on the TodoMVC page");
	}

	@When("user adds a todo {string}")
	public void addTodo(String todo) {
		todoPage.addTodo(todo);
		ExtentLogger.logStep("User adds a todo '" + todo + "'");
	}

	@Then("the todo {string} should be displayed")
	public void verifyTodo(String todo) {
		Assert.assertTrue(todoPage.isTodoPresent(todo));
		ExtentLogger.logStep("The todo '" + todo + "'  should be displayed");
	}

	@Given("user has an active todo {string}")
	public void userHasTodo(String todo) {
		openTodoApp();
		todoPage.addTodo(todo);
		ExtentLogger.logStep("User has an active todo '" + todo + "'");
	}

	@When("user marks the todo {string} as completed")
	public void completeTodo(String todo) {
		todoPage.completeTodo(todo);
		ExtentLogger.logStep("User marks the todo '" + todo + "' as completed");
	}

	@Then("the todo {string} should be marked completed")
	public void verifyCompleted(String todo) {
		Assert.assertTrue(todoPage.isTodoCompleted(todo));
		ExtentLogger.logStep("The todo '" + todo + "'  should be marked completed");
	}

	@Given("user has a todo {string}")
	public void userHasAnyTodo(String todo) {
		openTodoApp();
		todoPage.addTodo(todo);
		ExtentLogger.logStep("User has a todo: '" + todo + "'");
	}

	@When("user deletes the todo {string}")
	public void deleteTodo(String todo) {
		todoPage.deleteTodo(todo);
		ExtentLogger.logStep("When user deletes the todo '" + todo + "'");
	}

	@Then("the todo {string} should not be displayed")
	public void verifyTodoDeleted(String todo) {
		Assert.assertTrue(todoPage.isTodoNotPresent(todo), "Todo item '" + todo + "' is still displayed");
		ExtentLogger.logStep("Then the todo '" + todo + "' should not be displayed");
}

	@Given("both active and completed todos exist")
	public void bothActiveAndCompletedTodosExist() {
		todoPage.openApp();

		// Add active todo
		todoPage.addTodo("Active Task");

		// Add completed todo
		todoPage.addTodo("Completed Task");
		todoPage.completeTodo("Completed Task");
		ExtentLogger.logStep("Both active and completed todos exist");

	}

	@When("the user selects the Active filter")
	public void selectActiveFilter() {
		todoPage.clickActiveFilter();
		ExtentLogger.logStep("The user selects the Active filter");

	}

	@Then("only active todos should be displayed")
	public void verifyOnlyActiveTodosDisplayed() {
		Assert.assertTrue(todoPage.areOnlyActiveTodosDisplayed(),
				"Completed todos are still visible under Active filter");
		ExtentLogger.logStep("Only active todos should be displayed");

	}

	@When("the user selects the Completed filter")
	public void selectCompletedFilter() {
		todoPage.clickCompletedFilter();
		ExtentLogger.logStep("The user selects the Completed filter");

	}

	@Then("only completed todos should be displayed")
	public void verifyOnlyCompletedTodosDisplayed() {
		Assert.assertTrue(todoPage.areOnlyCompletedTodosDisplayed(),
				"Active todos are still visible under Completed filter");
		ExtentLogger.logStep("Only completed todos should be displayed");

	}

	@Given("completed todos exist")
	public void completedTodosExist() {
		todoPage.openApp();
		todoPage.addTodo("Completed Task 1");
		todoPage.completeTodo("Completed Task 1");
		todoPage.addTodo("Completed Task 2");
		todoPage.completeTodo("Completed Task 2");
		ExtentLogger.logStep("Completed todos exist");

	}

	@When("the user clicks Clear completed")
	public void clickClearCompleted() {
		todoPage.clickClearCompleted();
		ExtentLogger.logStep("The user clicks Clear completed");

	}

	@Then("all completed todos should be removed")
	public void verifyCompletedTodosRemoved() {
		Assert.assertTrue(todoPage.areCompletedTodosCleared(), "Completed todos were not cleared");
		ExtentLogger.logStep("All completed todos should be removed");
	}

	@Given("the user is on the TodoMVC home page")
	public void userIsOnTodoHomePage() {
		todoPage.openApp();
		ExtentLogger.logStep("The user is on the TodoMVC home page");

	}

	@When("the user presses Enter without entering any text")
	public void pressEnterWithoutText() {
		todoPage.pressEnterWithoutTodo();
		ExtentLogger.logStep("The user presses Enter without entering any text");

	}

	@Then("no todo item should be added to the list")
	public void verifyNoTodoAdded() {
		Assert.assertEquals(todoPage.getTodoCount(), 0, "Empty todo was added, which should not happen");
		ExtentLogger.logStep("No todo item should be added to the list");
}

}
