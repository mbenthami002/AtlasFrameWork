@Integration @API @SprintP1
Feature: API health checks
  As a QA automation engineer
  I want to centralize API checks
  So that UI and API validations are executed in the same framework

  Scenario: Retrieve a public resource
    When the client requests GET "/posts/1"
    Then the API response status should be 200
