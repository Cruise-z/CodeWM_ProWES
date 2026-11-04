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
   * Tests that the main class can be instantiated and the game can be started without exceptions.
   */
  @Test
  public void testGameInitialization() {
    // Verify that we can create a Game instance without exceptions
    assertDoesNotThrow(() -> {
      Game game = new Game();
      assertNotNull(game);
    });
  }

  /**
   * Tests that the snake movement logic works correctly for a simple case.
   */
  @Test
  public void testSnakeMovement() {
    // Create a snake instance
    Snake snake = new Snake();
    
    // Get initial position
    var initialBody = snake.getBody();
    assertEquals(3, initialBody.size(), "Snake should have initial length of 3");
    
    // Store initial head position
    var initialHead = initialBody.get(0);
    
    // Move the snake
    snake.move();
    
    // Check that snake moved correctly
    var newBody = snake.getBody();
    assertEquals(3, newBody.size(), "Snake length should remain the same after moving");
    
    // Head should have moved right (default direction)
    var newHead = newBody.get(0);
    assertEquals(initialHead.x + 25, newHead.x, "Head should move right by 25 units");
    assertEquals(initialHead.y, newHead.y, "Head y-coordinate should remain the same");
  }

  /**
   * Tests that the snake grows when instructed.
   */
  @Test
  public void testSnakeGrowth() {
    Snake snake = new Snake();
    
    // Store initial size
    int initialSize = snake.getBody().size();
    
    // Grow the snake
    snake.grow();
    
    // Check that snake grew
    assertEquals(initialSize + 1, snake.getBody().size(), "Snake should grow by 1 segment");
  }

  /**
   * Tests that food generation produces valid positions.
   */
  @Test
  public void testFoodGeneration() {
    // Create necessary dependencies
    var random = new java.util.Random(0); // Fixed seed for reproducible results
    var map = new Map(600, 600, 25);
    var snake = new Snake();
    
    // Generate food
    Food food = new Food(random);
    food.generate(snake.getBody(), map);
    
    // Verify food was created
    assertNotNull(food.getPosition(), "Food position should not be null");
    
    // Verify food position is within bounds
    assertTrue(map.isValidPosition(food.getPosition()), 
               "Food position should be within map boundaries");
  }

  /**
   * Tests that score updates correctly.
   */
  @Test
  public void testScoreUpdate() {
    Score score = new Score();
    
    // Initial score should be 0
    assertEquals(0, score.getValue(), "Initial score should be 0");
    
    // Update score
    score.update();
    
    // Score should now be 1
    assertEquals(1, score.getValue(), "Score should be 1 after update");
    
    // Reset score
    score.reset();
    
    // Score should be back to 0
    assertEquals(0, score.getValue(), "Score should be 0 after reset");
  }

  /**
   * Tests that map validation works correctly.
   */
  @Test
  public void testMapValidation() {
    Map map = new Map(600, 600, 25);
    
    // Valid position
    assertTrue(map.isValidPosition(new java.awt.Point(100, 100)), 
               "Valid position should return true");
    
    // Invalid positions
    assertFalse(map.isValidPosition(new java.awt.Point(-10, 100)), 
                "Position with negative x should be invalid");
    assertFalse(map.isValidPosition(new java.awt.Point(100, -10)), 
                "Position with negative y should be invalid");
    assertFalse(map.isValidPosition(new java.awt.Point(600, 100)), 
                "Position with x at boundary should be invalid");
    assertFalse(map.isValidPosition(new java.awt.Point(100, 600)), 
                "Position with y at boundary should be invalid");
  }
}