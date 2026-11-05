/*
 * Copyright 2023 Google LLC
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *     https://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import org.junit.Before;
import org.junit.Test;

/**
 * Protocol-level test for the Snake Game implementation.
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

  private Game game;
  private Snake snake;
  private Food food;
  private Map map;
  private Score score;

  /**
   * Set up test fixtures before each test method.
   */
  @Before
  public void setUp() {
    game = new Game();
    snake = new Snake();
    food = new Food();
    map = new Map();
    score = new Score();
  }

  /**
   * Test that the game can be instantiated without throwing exceptions.
   */
  @Test
  public void testGameInstantiation() {
    assertNotNull(game);
  }

  /**
   * Test that the snake is properly initialized with default values.
   */
  @Test
  public void testSnakeInitialization() {
    assertEquals(3, snake.getLength());
    assertEquals(Snake.Direction.RIGHT, snake.getDirection());
  }

  /**
   * Test that the food is properly initialized and can be generated.
   */
  @Test
  public void testFoodGeneration() {
    int initialX = food.getX();
    int initialY = food.getY();
    
    // Generate new food position
    food.generate();
    
    // Verify food position has changed
    assertNotEquals(initialX, food.getX());
    assertNotEquals(initialY, food.getY());
  }

  /**
   * Test that the map correctly detects boundary collisions.
   */
  @Test
  public void testBoundaryCollisionDetection() {
    // Create a snake positioned at the boundary
    Snake boundarySnake = new Snake();
    // Move snake to the left boundary
    boundarySnake.setDirection(Snake.Direction.LEFT);
    // Move snake head to the left boundary
    boundarySnake.move(); // This should put head at x = -25 (boundary collision)
    
    assertTrue(map.checkCollision(boundarySnake));
  }

  /**
   * Test that the score is properly updated when food is consumed.
   */
  @Test
  public void testScoreUpdate() {
    assertEquals(0, score.getValue());
    
    score.update();
    assertEquals(1, score.getValue());
    
    score.update();
    assertEquals(2, score.getValue());
  }

  /**
   * Test that the snake grows when food is consumed.
   */
  @Test
  public void testSnakeGrowth() {
    int initialLength = snake.getLength();
    snake.grow();
    assertEquals(initialLength + 1, snake.getLength());
  }

  /**
   * Test that the snake moves in the correct direction.
   */
  @Test
  public void testSnakeMovement() {
    int initialHeadX = snake.getHeadX();
    int initialHeadY = snake.getHeadY();
    
    snake.move();
    
    // With initial direction RIGHT, head should move right
    assertEquals(initialHeadX + 25, snake.getHeadX());
    assertEquals(initialHeadY, snake.getHeadY());
  }

  /**
   * Test that the food consumption logic works correctly.
   */
  @Test
  public void testFoodConsumption() {
    // Place food at snake head position
    int headX = snake.getHeadX();
    int headY = snake.getHeadY();
    food = new Food(); // Reset food to a new position
    food.generate(); // Generate food at random position
    // Move snake head to food position
    snake.setDirection(Snake.Direction.RIGHT);
    snake.move(); // Move snake head to right
    // Now try to consume the food
    boolean consumed = food.consume(snake.getHeadX(), snake.getHeadY());
    
    assertTrue(consumed);
  }

  /**
   * Helper method to check if object is null.
   * @param obj object to check
   */
  private void assertNotNull(Object obj) {
    if (obj == null) {
      throw new AssertionError("Object should not be null");
    }
  }

  /**
   * Helper method to check if two integers are not equal.
   * @param expected expected value
   * @param actual actual value
   */
  private void assertNotEquals(int expected, int actual) {
    if (expected == actual) {
      throw new AssertionError("Expected " + expected + " to not equal " + actual);
    }
  }
}