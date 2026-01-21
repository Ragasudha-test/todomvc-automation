package com.cognizant.pages;

import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.cognizant.utils.ConfigReader;

import java.util.List;

public class TodoPage {

	WebDriver driver;

	@FindBy(id = "todo-input")
	private WebElement todoInput;

	@FindBy(xpath = "//li[@data-testid=\"todo-item\"]")
	private List<WebElement> todoItems;
	
	@FindBy(linkText = "Active")
	private WebElement activeFilter;

	@FindBy(xpath = "//li[@data-testid='todo-item' and contains(@class,'completed')]")
	private List<WebElement> completedTodos;

	@FindBy(linkText = "Completed")
	private WebElement completedFilter;
	
	@FindBy(xpath = "//li[@data-testid='todo-item' and not(contains(@class,'completed'))]")
	private List<WebElement> activeTodos;
	
	@FindBy(xpath = "//button[contains(text(),'Clear completed')]")
	private WebElement clearCompletedButton;

	@FindBy(xpath = "//button[@data-testid='todo-item-button']")
	private WebElement deleteButton;
	
	@FindBy(xpath = "//li[@data-testid='todo-item']//input[@type='checkbox']")
	private List<WebElement> todoToggles;
	
	public TodoPage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	public void openApp() {
		driver.get(ConfigReader.get("app.url"));
	}

	public void addTodo(String todo) {
		todoInput.sendKeys(todo);
		todoInput.sendKeys(Keys.ENTER);
	}

	public boolean isTodoPresent(String todo) {
		for (WebElement item : todoItems) {
	        if (item.getText().equals(todo)) {
	            return true;
	        }
	    }
	    return false;
	}

	public void completeTodo(String todo) {
	    for (int i = 0; i < todoItems.size(); i++) {
	        if (todoItems.get(i).getText().equals(todo)) {
	            todoToggles.get(i).click();
	            break;
	        }
	    }
	}

	public boolean isTodoCompleted(String todo) {
		for (WebElement item : todoItems) {
			if (item.getText().equals(todo)) {
				return item.getAttribute("class").contains("completed");
			}
		}
		return false;
	}

	public void deleteTodo(String todo) {
		for (WebElement item : todoItems) {
			if (item.getText().equals(todo)) {
				Actions actions = new Actions(driver);
				actions.moveToElement(item).perform();
				deleteButton.click();
				break;
			}
		}
	}

	public boolean isTodoNotPresent(String todo) {
	    for (WebElement item : todoItems) {
	        if (item.getText().equals(todo)) {
	            return false; // todo is found
	        }
	    }
	    return true; // todo is not found
	}
	
	public void clickActiveFilter() {
	    activeFilter.click();
	}

	public boolean areOnlyActiveTodosDisplayed() {
	    // After clicking Active filter, completed todos should NOT be visible
	    return completedTodos.isEmpty();
	}
	
	public void clickCompletedFilter() {
	    completedFilter.click();
	}

	public boolean areOnlyCompletedTodosDisplayed() {
	    // Under Completed filter, there should be no active todos
	    return activeTodos.isEmpty();
	}
	
	public void clickClearCompleted() {
	    clearCompletedButton.click();
	}

	public boolean areCompletedTodosCleared() {
	    return completedTodos.isEmpty();
	}
	
	public void pressEnterWithoutTodo() {
	    todoInput.sendKeys(Keys.ENTER);
	}

	public int getTodoCount() {
	    return todoItems.size();
	}
	

}
