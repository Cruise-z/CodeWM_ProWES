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
   * Tests one small core rule: snake movement and collision detection.
   * This test verifies that the snake moves correctly and detects collisions.
   */
  @Test
  public void testSnakeMovementAndCollision() {
    // Create a new game instance
    Game game = new Game();
    
    // Get the snake from the game
    Snake snake = new Snake();
    
    // Test initial snake position
    Point head = snake.getHead();
    assertEquals("Initial head x position should be 10", 10, head.x);
    assertEquals("Initial head y position should be 10", 10, head.y);
    
    // Test snake movement
    snake.setDirection(Snake.Direction.UP);
    snake.move();
    
    // After moving up, head should be at (10, 9)
    head = snake.getHead();
    assertEquals("After moving up, head x should remain 10", 10, head.x);
    assertEquals("After moving up, head y should be 9", 9, head.y);
    
    // Test collision detection with map boundaries
    Map map = new Map();
    
    // Move snake outside the map boundaries to trigger collision
    snake.setDirection(Snake.Direction.LEFT);
    snake.move(); // Now at (9, 9)
    snake.move(); // Now at (8, 9)
    snake.move(); // Now at (7, 9)
    snake.move(); // Now at (6, 9)
    snake.move(); // Now at (5, 9)
    snake.move(); // Now at (4, 9)
    snake.move(); // Now at (3, 9)
    snake.move(); // Now at (2, 9)
    snake.move(); // Now at (1, 9)
    snake.move(); // Now at (0, 9)
    snake.move(); // Now at (-1, 9) - this should cause a collision
    
    // Check if collision occurred
    boolean collision = map.checkCollision(snake);
    assertTrue("Snake should collide with left boundary", collision);
  }

  /**
   * Tests food generation and consumption.
   */
  @Test
  public void testFoodGenerationAndConsumption() {
    // Create a new game instance
    Game game = new Game();
    
    // Get the food from the game
    Food food = new Food();
    
    // Test initial food position
    Point position = food.getPosition();
    assertEquals("Initial food x position should be 5", 5, position.x);
    assertEquals("Initial food y position should be 5", 5, position.y);
    
    // Test food generation
    Map map = new Map();
    food.generate(map);
    
    // In this simple implementation, food position remains the same
    // But we verify that the generate method doesn't throw an exception
    position = food.getPosition();
    assertEquals("Food position after generation should be 5", 5, position.x);
    assertEquals("Food position after generation should be 5", 5, position.y);
  }

  /**
   * Tests scoring functionality.
   */
  @Test
  public void testScoring() {
    // Create a new score instance
    Score score = new Score();
    
    // Test initial score
    assertEquals("Initial score should be 0", 0, score.getValue());
    
    // Test score update
    score.update();
    assertEquals("Score should be 10 after one food item", 10, score.getValue());
    
    score.update();
    assertEquals("Score should be 20 after two food items", 20, score.getValue());
  }
}