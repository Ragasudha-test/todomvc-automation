Feature: Manage Todos

  @testtodo @todo1
  Scenario: Add a new todo
    Given user is on the TodoMVC page
    When user adds a todo "Buy groceries"
    Then the todo "Buy groceries" should be displayed

  @testtodo @todo2
  Scenario: Mark todo as completed
    Given user has an active todo "Read book"
    When user marks the todo "Read book" as completed
    Then the todo "Read book" should be marked completed

  @testtodo @todo3
  Scenario: Delete a todo
    Given user has a todo "Walk dog"
    When user deletes the todo "Walk dog"
    Then the todo "Walk dog" should not be displayed

  @testtodo @todo4
  Scenario: Filter active todos
    Given both active and completed todos exist
    When the user selects the Active filter
    Then only active todos should be displayed

  @testtodo @todo5
  Scenario: Filter completed todos
    Given both active and completed todos exist
    When the user selects the Completed filter
    Then only completed todos should be displayed

  @testtodo @todo6
  Scenario: Clear completed todos
    Given completed todos exist
    When the user clicks Clear completed
    Then all completed todos should be removed

  @testtodo @todo7
  Scenario: Do not add empty todo
    Given the user is on the TodoMVC home page
    When the user presses Enter without entering any text
    Then no todo item should be added to the list
