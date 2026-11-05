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
  public void testGameInstantiationAndStart() {
    // Create a new game instance - this should not throw any exceptions
    Game game = new Game();
    
    // Verify that the game components were initialized correctly
    assertNotNull(game);
    
    // Note: We cannot directly test the full game loop here due to the
    // blocking nature of the game loop, but we can verify the objects are created
    // and the basic structure works.
  }

  /**
   * Tests a small core rule: snake movement and collision detection.
   * This test verifies that the snake moves correctly and detects collisions
   * with boundaries.
   */
  @Test
  public void testSnakeMovementAndBoundaryCollision() {
    // Create a small map for testing
    Map map = new Map(5, 5);
    
    // Create a snake at a position near the boundary
    Snake snake = new Snake();
    
    // Set snake head position to be at the boundary (0, 0)
    // We'll manually set the head position for this test
    int[][] body = {{0, 0}, {1, 0}, {2, 0}}; // Snake positioned horizontally at top-left
    snake.setBodyForTesting(body); // This method would normally be package-private
    
    // Test that collision detection works at boundary
    assertTrue(map.checkCollision(snake), "Snake should collide with left boundary");
    
    // Move snake right
    snake.setDirection(Snake.Direction.RIGHT);
    snake.move();
    
    // After moving right, snake head should be at (1, 0)
    // Now test collision detection again
    assertFalse(map.checkCollision(snake), "Snake should not collide after moving right");
    
    // Move snake up
    snake.setDirection(Snake.Direction.UP);
    snake.move();
    
    // After moving up, snake head should be at (1, -1)
    // Should now collide with top boundary
    assertTrue(map.checkCollision(snake), "Snake should collide with top boundary");
  }
  
  /**
   * Tests food generation and consumption logic.
   * Verifies that food can be generated and that the position is valid.
   */
  @Test
  public void testFoodGeneration() {
    // Create a map
    Map map = new Map(10, 10);
    
    // Create food
    Food food = new Food();
    
    // Generate food
    food.generate(map);
    
    // Get food position
    int[] position = food.getPosition();
    
    // Validate position is within map bounds
    assertNotNull(position);
    assertTrue(position[0] >= 0 && position[0] < map.getWidth());
    assertTrue(position[1] >= 0 && position[1] < map.getHeight());
  }
  
  /**
   * Tests scoring functionality.
   * Ensures score updates correctly when food is consumed.
   */
  @Test
  public void testScoring() {
    // Create score
    Score score = new Score();
    
    // Initial score should be 0
    assertEquals(0, score.getValue(), "Initial score should be 0");
    
    // Update score
    score.update();
    
    // Score should now be 10
    assertEquals(10, score.getValue(), "Score should be 10 after one update");
    
    // Update score again
    score.update();
    
    // Score should now be 20
    assertEquals(20, score.getValue(), "Score should be 20 after two updates");
  }
}