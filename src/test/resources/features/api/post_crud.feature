@Regression @api
Feature: Posts CRUD operations on JSONPlaceholder

  @CreatePost
  Scenario Outline: Create a new post
    When user creates a post with title "<title>" body "<body>" and userId <userId>
    Then response status should be 201
    And response should contain title "<title>" body "<body>" and userId <userId>
    And response should be valid against "post_schema.json" schema
    Examples:
      | title             | body                                         | userId |
      | Learn API Testing | Practicing API testing with JSONPlaceholder  | 101    |

  @RetrieveAllPosts
  Scenario: Retrieve all posts
    When user retrieves all posts
    Then response status should be 200
    And all posts should have non-null id
    And response should be valid against "post_list_schema.json" schema

  @DeletePost
  Scenario: Delete a post
    When user deletes post with id 1
    Then response status should be 200
    And response body should be empty object
    And response should be valid against "empty_res_schema.json" schema

  @UpdatePost
  Scenario Outline: Update a post
    When user updates post <id> with title "<title>" body "<body>" and userId <userId>
    Then response status should be 200
    And response should contain title "<title>" body "<body>" and userId <userId>
    And response should be valid against "post_schema.json" schema
    Examples:
      | id | title               | body                              | userId |
      | 1  | Updated Post Title  | This is the updated body content. | 99     |