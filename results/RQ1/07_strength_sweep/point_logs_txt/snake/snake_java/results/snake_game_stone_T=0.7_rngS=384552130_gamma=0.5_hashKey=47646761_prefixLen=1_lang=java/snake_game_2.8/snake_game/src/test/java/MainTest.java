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

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Protocol-level test for the Snake game.
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

  /**
   * Tests that the game can be instantiated and started without exceptions.
   * This verifies basic runtime wiring.
   */
  @Test
  public void testGameInitialization() {
    // Verify that we can create a game instance
    Game game = new Game();
    
    // Verify that the game components are properly initialized
    assertNotNull(game);
  }

  /**
   * Tests the basic snake movement functionality.
   * This verifies one small core rule: snake movement logic.
   */
  @Test
  public void testSnakeMovement() {
    // Create a snake instance
    Snake snake = new Snake();
    
    // Store initial head position
    Snake.Direction initialDirection = snake.getDirection();
    Point initialHead = snake.getHead();
    
    // Move the snake
    snake.move();
    
    // Verify that the snake moved in the correct direction
    Point newHead = snake.getHead();
    
    // Since initial direction is RIGHT, head x-coordinate should increase
    assertEquals(initialHead.x + Snake.UNIT_SIZE, newHead.x);
    assertEquals(initialHead.y, newHead.y);
    
    // Verify direction is unchanged
    assertEquals(initialDirection, snake.getDirection());
  }

  /**
   * Tests that the snake can change direction properly.
   * This verifies one small core rule: direction control.
   */
  @Test
  public void testSnakeDirectionChange() {
    Snake snake = new Snake();
    
    // Store initial direction
    Snake.Direction initialDirection = snake.getDirection();
    
    // Try to change direction to UP
    snake.setDirection(Snake.Direction.UP);
    
    // Verify direction changed
    assertEquals(Snake.Direction.UP, snake.getDirection());
    
    // Try to change to opposite direction (should be ignored)
    snake.setDirection(Snake.Direction.DOWN);
    
    // Verify direction remains unchanged
    assertEquals(Snake.Direction.UP, snake.getDirection());
  }

  /**
   * Tests food generation does not overlap with snake.
   * This verifies one small core rule: food placement logic.
   */
  @Test
  public void testFoodGeneration() {
    // Create snake and food
    Snake snake = new Snake();
    Food food = new Food();
    
    // Generate food
    food.generate(snake);
    
    // Verify food position is not on snake
    Point foodPosition = food.getPosition();
    boolean onSnake = false;
    
    for (Point segment : snake.getBody()) {
      if (segment.equals(foodPosition)) {
        onSnake = true;
        break;
      }
    }
    
    assertFalse(onSnake, "Food should not be generated on snake");
  }

  /**
   * Tests basic score functionality.
   * This verifies one small core rule: scoring system.
   */
  @Test
  public void testScoreUpdate() {
    Score score = new Score();
    
    // Initial score should be 0
    assertEquals(0, score.getScore());
    
    // Update score
    score.update();
    
    // Score should be 1
    assertEquals(1, score.getScore());
    
    // Reset score
    score.reset();
    
    // Score should be 0 again
    assertEquals(0, score.getScore());
  }

  /**
   * Tests map boundary collision detection.
   * This verifies one small core rule: collision detection.
   */
  @Test
  public void testBoundaryCollision() {
    Map map = new Map();
    Snake snake = new Snake();
    
    // Move snake outside of bounds (x coordinate becomes negative)
    // First, we need to get the snake moving left to go out of bounds
    snake.setDirection(Snake.Direction.LEFT);
    
    // Move snake multiple times to ensure it goes out of bounds
    for (int i = 0; i < 50; i++) {
      snake.move();
    }
    
    // Check if collision occurred
    boolean collision = map.checkCollision(snake);
    
    assertTrue(collision, "Snake should collide with boundary when going out of bounds");
  }
}