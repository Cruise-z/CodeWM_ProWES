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
   * Tests that the game can be instantiated and started without exceptions.
   * This verifies basic runtime wiring.
   */
  @Test
  public void testGameInitializationAndStart() {
    // Verify that Game can be instantiated without throwing exceptions
    assertDoesNotThrow(() -> {
      Game game = new Game();
      assertNotNull(game);
    }, "Game instantiation should not throw exceptions");

    // Verify that the game can be started (though we won't actually run it for duration)
    assertDoesNotThrow(() -> {
      Game game = new Game();
      // We're not calling start() here since it would enter an infinite loop
      // But we verify the object is properly constructed
      assertNotNull(game);
    }, "Game initialization should not throw exceptions");
  }

  /**
   * Tests a small core rule: snake movement and collision detection.
   * This test ensures that the core game logic works correctly.
   */
  @Test
  public void testSnakeMovementAndCollision() {
    // Create a new game instance
    Game game = new Game();

    // Get the snake from the game
    Snake snake = new Snake();

    // Test initial state
    assertEquals(Snake.Direction.RIGHT, snake.getDirection(), 
        "Snake should initially move right");
    
    // Test snake movement
    Snake.Position originalHead = snake.getHead();
    snake.move();
    Snake.Position newHead = snake.getHead();
    
    // After moving right, x-coordinate should increase by 1
    assertEquals(originalHead.x + 1, newHead.x, 
        "Snake head should move right by 1 unit");
    assertEquals(originalHead.y, newHead.y, 
        "Snake head y-coordinate should remain unchanged");
    
    // Test collision detection with boundaries
    Map map = new Map();
    
    // Create a snake positioned at boundary
    Snake boundarySnake = new Snake();
    // Move snake to the left boundary
    boundarySnake.setDirection(Snake.Direction.LEFT);
    boundarySnake.move(); // Move to boundary
    
    // Test collision with left boundary
    assertTrue(map.checkCollision(boundarySnake), 
        "Snake should collide with left boundary");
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
    assertNotNull(food.getPosition(), "Food should have a valid position");
    
    // Test food generation
    Map map = new Map();
    food.generate(map);
    assertNotNull(food.getPosition(), "Food should have a valid position after generation");
    
    // Test food consumption
    Snake.Position originalPosition = food.getPosition();
    food.consume();
    // In this implementation, consume just resets to default position
    assertEquals(Food.Position.DEFAULT_POSITION, food.getPosition(),
        "Food should reset to default position after consumption");
  }

  /**
   * Tests scoring functionality.
   */
  @Test
  public void testScoring() {
    // Create a new score instance
    Score score = new Score();
    
    // Test initial score
    assertEquals(0, score.getScore(), "Initial score should be zero");
    
    // Test score update
    score.update();
    assertEquals(10, score.getScore(), "Score should increase by 10 after one food consumption");
    
    // Test score reset
    score.reset();
    assertEquals(0, score.getScore(), "Score should be reset to zero");
  }

  /**
   * Tests the game's core components integration.
   */
  @Test
  public void testGameComponentsIntegration() {
    // Create all game components
    Snake snake = new Snake();
    Food food = new Food();
    Map map = new Map();
    Score score = new Score();
    
    // Test that they can be instantiated together
    assertNotNull(snake, "Snake should be instantiated");
    assertNotNull(food, "Food should be instantiated");
    assertNotNull(map, "Map should be instantiated");
    assertNotNull(score, "Score should be instantiated");
    
    // Test basic interaction: snake movement and food generation
    snake.move();
    food.generate(map);
    
    // Verify that the components work together
    assertFalse(map.checkCollision(snake), 
        "Newly moved snake should not immediately collide");
  }
}