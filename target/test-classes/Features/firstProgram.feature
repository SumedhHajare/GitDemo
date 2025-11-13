Feature: Application login

  Background:
    Given setup the entries in database
    And launch the browser from config variable
    And hit the home page url of banking site

  @SmokeTest @RegressionTest
  Scenario: Admin Page default login
#	Given User is on NetBanking landing page
    When User logininto application with "admin" and password 1234
    Then Home page is displayed
    And Cards are displayed
# Reusable

  @RegressionTest @DefaultUser
  Scenario: User Page default login
    Given User is on NetBanking landing page
    When User logininto application with "user" and password 0987
    Then Home page is displayed
    And Cards are displayed
# Parameterization

  @SmokeTest
  Scenario Outline: Paramterization Page default login
    Given User is on NetBanking landing page
    When User logininto application with <username> and password <Password>
    Then Home page is displayed
    And Cards are displayed

    Examples:
      | username | Password |
      | user     | 1234     |
      | admin    | 2345     |
# Data Driven Testing using Cucumber

  @RegressionTest @DDUser
  Scenario: DDUser Page default Sign up
    Given User is on Practice landing page
    When User Signup into application
      | rahul             |
      | Shetty            |
      | contact@gmail.com |
      | 9323932344        |
    Then Home page is displayed
    And Cards are displayed
