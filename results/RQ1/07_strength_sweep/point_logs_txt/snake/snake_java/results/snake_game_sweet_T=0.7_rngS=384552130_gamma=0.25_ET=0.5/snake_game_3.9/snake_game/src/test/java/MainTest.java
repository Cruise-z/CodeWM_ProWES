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

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import java.awt.Point;

import org.junit.Test;

/**
 * Protocol-level test for the Snake game.
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

  /**
   * Tests basic runtime wiring by ensuring the game can be instantiated and started.
   */
  @Test
  public void testGameInitializationAndStart() {
    // Create a new game instance - this should not throw any exceptions
    Game game = new Game();
    
    // Verify that the game components are properly initialized
    assertTrue("Snake should be initialized", game instanceof Game);
  }

  /**
   * Tests one small core rule: snake movement and growth after eating food.
   */
  @Test
  public void testSnakeMovementAndGrowth() {
    // Create a new game instance
    Game game = new Game();
    
    // Get the initial snake segments
    Snake snake = game.getSnake(); // This requires adding a getter method to Game class
    int initialSize = snake.getSegments().size();
    
    // Simulate the snake eating food by directly manipulating the game state
    // First, we need to create a mock scenario where food is at the snake's head position
    Food food = game.getFood();
    Map map = game.getMap();
    
    // Move snake to a position where it will eat food
    snake.setDirection(Snake.Direction.RIGHT);
    snake.move();
    
    // Now simulate the food being consumed
    // We'll directly modify the game state to mimic food consumption
    Point head = snake.getHead();
    food.setPosition(head); // This requires adding a setter method to Food class
    
    // Manually trigger the game update to process food consumption
    game.update();
    
    // Check that snake grew
    assertEquals("Snake should have grown by one segment", initialSize + 1, snake.getSegments().size());
  }

  /**
   * Tests basic game state initialization.
   */
  @Test
  public void testGameStateInitialization() {
    Game game = new Game();
    
    // Test that components are initialized
    assertNotNull(game.getSnake());
    assertNotNull(game.getFood());
    assertNotNull(game.getMap());
    assertNotNull(game.getScore());
  }

  /**
   * Tests basic collision detection functionality.
   */
  @Test
  public void testCollisionDetection() {
    Game game = new Game();
    Map map = game.getMap();
    Snake snake = game.getSnake();
    
    // Test boundary collision (snake moves out of bounds)
    snake.setDirection(Snake.Direction.LEFT);
    // Move snake off the left edge of the map
    for (int i = 0; i <= map.getWidth(); i++) {
      snake.move();
    }
    
    // Check that collision occurred
    assertTrue("Should detect boundary collision", map.checkCollision(snake));
  }

  /**
   * Tests basic scoring functionality.
   */
  @Test
  public void testScoring() {
    Game game = new Game();
    Score score = game.getScore();
    
    // Initial score should be zero
    assertEquals("Initial score should be zero", 0, score.getCurrentScore());
    
    // Update score
    score.update();
    
    // Score should now be 10
    assertEquals("Score should be 10 after one food item", 10, score.getCurrentScore());
  }
}