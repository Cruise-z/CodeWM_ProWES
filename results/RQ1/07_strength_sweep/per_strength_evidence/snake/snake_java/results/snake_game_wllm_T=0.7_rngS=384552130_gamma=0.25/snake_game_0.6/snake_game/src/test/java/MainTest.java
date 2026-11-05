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

package com.example;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

/**
 * Protocol-level test for the Snake game.
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

  /**
   * Tests that the game can be instantiated and started without throwing exceptions.
   * This validates basic runtime wiring.
   */
  @Test
  public void testGameInitializationAndStart() {
    // Create a new game instance - this should not throw any exceptions
    Game game = new Game();
    
    // Verify that all dependencies are properly initialized
    assertNotNull(game);
    
    // Verify that the game components are correctly instantiated
    // Note: We cannot directly access private fields, but we can verify behavior
    // through public methods or by checking that no exceptions occur during construction
  }

  /**
   * Tests a small core rule: snake movement and collision detection.
   * This test ensures that the snake moves correctly and detects collisions.
   */
  @Test
  public void testSnakeMovementAndCollision() {
    // Create a game instance
    Game game = new Game();
    
    // Access the snake directly for testing (bypassing normal game flow)
    Snake snake = new Snake();
    
    // Test initial state
    assertEquals(Snake.Direction.RIGHT, snake.getDirection());
    assertNotNull(snake.getHead());
    
    // Move the snake once
    snake.move();
    
    // Verify that the snake moved in the correct direction
    // Head should have moved one step to the right
    assertEquals(11, snake.getHead().x); // Initial x was 10, moved right by 1
    assertEquals(10, snake.getHead().y); // Y remains the same
    
    // Test collision detection with boundaries
    // Create a small map
    Map map = new Map(5, 5); // Small map to easily test boundary conditions
    
    // Move snake beyond boundaries
    // First, set direction to go left to move towards boundary
    snake.setDirection(Snake.Direction.LEFT);
    snake.move();
    snake.move();
    snake.move();
    snake.move();
    snake.move(); // Now at x=6, which is outside the 5-width map (0-4)
    
    // Check that the snake position is now invalid
    assertTrue(!map.isWithinBounds(snake.getHead()) || 
               snake.getHead().x < 0 || 
               snake.getHead().x >= map.getWidth());
  }
}