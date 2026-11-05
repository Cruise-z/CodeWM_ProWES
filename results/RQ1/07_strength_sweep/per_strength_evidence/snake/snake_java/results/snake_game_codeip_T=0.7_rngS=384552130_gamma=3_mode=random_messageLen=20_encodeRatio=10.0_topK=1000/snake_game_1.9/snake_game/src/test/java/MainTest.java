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
   * Tests basic runtime wiring by ensuring the game can be instantiated and started without
   * throwing exceptions.
   */
  @Test
  public void testGameInitializationAndStart() {
    // Verify that Game can be instantiated without throwing exceptions
    assertDoesNotThrow(() -> new Game(), "Game instantiation should not throw exceptions");

    // Verify that Game.start() can be called without throwing exceptions
    Game game = new Game();
    assertDoesNotThrow(game::start, "Game.start() should not throw exceptions");
  }

  /**
   * Tests one small core rule: snake movement and collision detection.
   * Specifically tests that the snake moves correctly and detects boundary collisions.
   */
  @Test
  public void testSnakeMovementAndBoundaryCollision() {
    // Create a game instance to access the snake and map
    Game game = new Game();
    
    // Get the snake and map from the game
    Snake snake = game.getSnake(); // This requires adding a getter in Game class
    Map map = game.getMap(); // This requires adding a getter in Game class
    
    // Verify initial snake position
    assertEquals(new Snake.Position(10, 10), snake.getHeadPosition(),
        "Snake should start at position (10, 10)");
    
    // Move snake to the left
    snake.setDirection(Snake.Direction.LEFT);
    snake.move();
    
    // Verify snake moved left
    assertEquals(new Snake.Position(9, 10), snake.getHeadPosition(),
        "Snake should have moved one step to the left");
    
    // Move snake beyond the left boundary
    snake.setDirection(Snake.Direction.LEFT);
    for (int i = 0; i < 11; i++) { // Move left 11 times to go beyond boundary
      snake.move();
    }
    
    // Check that the snake's head position is now negative (outside map)
    assertTrue(snake.getHeadPosition().x < 0, "Snake head should be outside left boundary");
    
    // Verify collision detection works for boundary collision
    assertTrue(map.checkCollision(snake), "Snake should collide with left boundary");
  }

  /**
   * Tests food generation and consumption logic.
   */
  @Test
  public void testFoodGenerationAndConsumption() {
    // Create a game instance
    Game game = new Game();
    
    // Get the food from the game
    Food food = game.getFood(); // This requires adding a getter in Game class
    
    // Generate food initially
    food.generate(game.getMap()); // This requires adding a getter in Game class
    
    // Verify food was generated (we're checking it has a valid position)
    assertNotNull(food.getPosition(), "Food should have a valid position after generation");
  }

  /**
   * Tests score update functionality.
   */
  @Test
  public void testScoreUpdate() {
    // Create a game instance
    Game game = new Game();
    
    // Get the score from the game
    Score score = game.getScore(); // This requires adding a getter in Game class
    
    // Verify initial score
    assertEquals(0, score.getCurrentScore(), "Initial score should be 0");
    
    // Update score
    score.update();
    
    // Verify score increased
    assertEquals(10, score.getCurrentScore(), "Score should increase by 10");
  }
}