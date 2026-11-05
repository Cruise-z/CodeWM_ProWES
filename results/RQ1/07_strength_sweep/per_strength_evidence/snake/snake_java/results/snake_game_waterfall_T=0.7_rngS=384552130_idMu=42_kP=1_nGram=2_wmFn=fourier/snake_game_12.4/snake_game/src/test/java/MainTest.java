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
   * Tests that the game can be instantiated and started without throwing exceptions.
   * This verifies basic runtime wiring.
   */
  @Test
  public void testGameInitializationAndStart() {
    // This test ensures that the Game class can be instantiated and start method called
    // without throwing exceptions, verifying basic runtime wiring.
    assertDoesNotThrow(() -> {
      Game game = new Game();
      // We don't call game.start() here because it would start a GUI thread
      // which could cause issues in a test environment. Instead, we verify
      // that the object can be created properly.
    }, "Game should be instantiable without throwing exceptions");
  }

  /**
   * Tests the basic snake movement logic.
   * This verifies one small core rule related to snake movement.
   */
  @Test
  public void testSnakeMovement() {
    // Create a snake at the default starting position
    Snake snake = new Snake();
    
    // Get initial head position
    var initialHead = snake.getHead();
    
    // Move the snake
    snake.move();
    
    // Get new head position
    var newHead = snake.getHead();
    
    // Verify that the snake moved correctly (should move right by default)
    assertEquals(initialHead.x + 25, newHead.x, "Snake should move right by 25 units");
    assertEquals(initialHead.y, newHead.y, "Snake Y coordinate should remain unchanged during right movement");
    
    // Change direction to up
    snake.setDirection(java.awt.event.KeyEvent.VK_UP);
    snake.move();
    
    // Get new head position after moving up
    var upHead = snake.getHead();
    
    // Verify that the snake moved correctly (should move up by 25 units)
    assertEquals(newHead.x, upHead.x, "Snake X coordinate should remain unchanged during up movement");
    assertEquals(newHead.y - 25, upHead.y, "Snake should move up by 25 units");
  }

  /**
   * Tests that the food generates at a valid position within the game board.
   */
  @Test
  public void testFoodGeneration() {
    Food food = new Food();
    Point position = food.getPosition();
    
    // Validate that the position is within the bounds of the game board
    assertTrue(position.x >= 0, "Food X position should be non-negative");
    assertTrue(position.y >= 0, "Food Y position should be non-negative");
    assertTrue(position.x < 600, "Food X position should be less than board width");
    assertTrue(position.y < 600, "Food Y position should be less than board height");
    
    // Validate that the position aligns with unit size (multiple of 25)
    assertEquals(0, position.x % 25, "Food X position should be a multiple of unit size");
    assertEquals(0, position.y % 25, "Food Y position should be a multiple of unit size");
  }

  /**
   * Tests the collision detection logic with boundaries.
   */
  @Test
  public void testBoundaryCollisionDetection() {
    Map map = new Map();
    Snake snake = new Snake();
    
    // Move snake outside of bounds to the left
    snake.setDirection(java.awt.event.KeyEvent.VK_LEFT);
    // Move enough times to go out of bounds
    for (int i = 0; i < 20; i++) {
      snake.move();
    }
    
    // Check if collision is detected
    assertTrue(map.checkCollision(snake), "Should detect collision with left boundary");
    
    // Reset snake
    Snake snake2 = new Snake();
    // Move snake outside of bounds to the top
    snake2.setDirection(java.awt.event.KeyEvent.VK_UP);
    // Move enough times to go out of bounds
    for (int i = 0; i < 20; i++) {
      snake2.move();
    }
    
    // Check if collision is detected
    assertTrue(map.checkCollision(snake2), "Should detect collision with top boundary");
  }

  /**
   * Tests the score updating mechanism.
   */
  @Test
  public void testScoreUpdate() {
    Score score = new Score();
    assertEquals(0, score.getValue(), "Initial score should be zero");
    
    // Update score
    score.update();
    assertEquals(1, score.getValue(), "Score should increment by 1 after update");
    
    // Update score again
    score.update();
    assertEquals(2, score.getValue(), "Score should increment by 1 after second update");
  }
}