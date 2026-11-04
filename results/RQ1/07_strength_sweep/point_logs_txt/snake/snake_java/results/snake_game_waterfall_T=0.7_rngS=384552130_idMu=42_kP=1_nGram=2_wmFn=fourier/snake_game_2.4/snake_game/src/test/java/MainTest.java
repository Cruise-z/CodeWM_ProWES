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
 * Protocol-level test for the Snake game.
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

  private Game game;
  private Snake snake;
  private Food food;
  private Map map;
  private Score score;

  /**
   * Sets up the test environment before each test method.
   */
  @Before
  public void setUp() {
    // Initialize game components
    snake = new Snake();
    food = new Food();
    map = new Map();
    score = new Score();
    game = new Game();
  }

  /**
   * Tests basic runtime wiring by ensuring the game can be instantiated and started.
   */
  @Test
  public void testGameInitialization() {
    // Verify that game components are properly initialized
    assertNotNull(game);
    assertNotNull(snake);
    assertNotNull(food);
    assertNotNull(map);
    assertNotNull(score);
  }

  /**
   * Tests one small core rule: snake movement logic.
   * Specifically tests that the snake moves correctly in each direction.
   */
  @Test
  public void testSnakeMovement() {
    // Store initial position
    int initialX = snake.getX();
    int initialY = snake.getY();

    // Move snake up
    snake.setDirection(Snake.Direction.UP);
    snake.move();
    assertEquals(initialX, snake.getX());
    assertEquals(initialY - 25, snake.getY());

    // Reset position
    snake = new Snake();
    
    // Move snake down
    snake.setDirection(Snake.Direction.DOWN);
    snake.move();
    assertEquals(initialX, snake.getX());
    assertEquals(initialY + 25, snake.getY());

    // Reset position
    snake = new Snake();
    
    // Move snake left
    snake.setDirection(Snake.Direction.LEFT);
    snake.move();
    assertEquals(initialX - 25, snake.getX());
    assertEquals(initialY, snake.getY());

    // Reset position
    snake = new Snake();
    
    // Move snake right
    snake.setDirection(Snake.Direction.RIGHT);
    snake.move();
    assertEquals(initialX + 25, snake.getX());
    assertEquals(initialY, snake.getY());
  }

  /**
   * Tests food generation logic to ensure it avoids snake body positions.
   */
  @Test
  public void testFoodGenerationAvoidsSnakeBody() {
    // Generate food initially
    food.generate(snake, map);
    int foodX = food.getX();
    int foodY = food.getY();

    // Ensure food is not on snake body
    boolean onSnakeBody = false;
    for (int i = 0; i < snake.getLength(); i++) {
      if (snake.getX(i) == foodX && snake.getY(i) == foodY) {
        onSnakeBody = true;
        break;
      }
    }
    assertFalse("Food should not be generated on snake body", onSnakeBody);
  }

  /**
   * Tests collision detection with boundaries.
   */
  @Test
  public void testBoundaryCollisionDetection() {
    // Create a snake positioned at boundary
    Snake boundarySnake = new Snake();
    boundarySnake = new Snake();
    boundarySnake.setDirection(Snake.Direction.UP);
    boundarySnake.move(); // Move up to hit top boundary
    
    assertTrue("Should detect collision with top boundary", map.checkCollision(boundarySnake));
  }

  /**
   * Tests scoring functionality.
   */
  @Test
  public void testScoreUpdate() {
    int initialScore = score.getValue();
    score.update();
    assertEquals("Score should increment by 1", initialScore + 1, score.getValue());
  }

  /**
   * Helper method to check if object is not null.
   * @param obj the object to check
   */
  private void assertNotNull(Object obj) {
    assertTrue("Object should not be null", obj != null);
  }
}