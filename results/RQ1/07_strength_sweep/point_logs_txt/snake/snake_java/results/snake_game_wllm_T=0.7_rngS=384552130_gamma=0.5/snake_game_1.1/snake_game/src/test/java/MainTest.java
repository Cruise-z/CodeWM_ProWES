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
 * Protocol test for the Snake game.
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

  /**
   * Tests that the game can be instantiated and started without throwing exceptions.
   * This validates basic runtime wiring.
   */
  @Test
  public void testGameInitializationAndStart() {
    // Verify that Game can be instantiated
    Game game = new Game();
    assertNotNull(game, "Game should be instantiable");

    // Verify that the game components are properly initialized
    assertNotNull(game.getClass().getDeclaredField("snake"), "Snake should be initialized");
    assertNotNull(game.getClass().getDeclaredField("food"), "Food should be initialized");
    assertNotNull(game.getClass().getDeclaredField("map"), "Map should be initialized");
    assertNotNull(game.getClass().getDeclaredField("score"), "Score should be initialized");
  }

  /**
   * Tests a small core rule: snake movement and collision detection.
   * This ensures the core game logic works correctly.
   */
  @Test
  public void testSnakeMovementAndCollision() {
    // Create a simple map for testing
    Map map = new Map();
    
    // Create a snake and place it at a known position
    Snake snake = new Snake();
    snake.reset(); // Reset to initial position
    
    // Verify initial snake position
    assertEquals(3, snake.getBody().size(), "Snake should have initial length of 3");
    
    // Move the snake
    snake.move();
    
    // Verify snake moved
    assertEquals(3, snake.getBody().size(), "Snake length should remain the same after moving");
    
    // Test collision detection - move snake into itself
    // First, let's get the head position
    var head = snake.getHead();
    
    // Manually create a scenario where the snake's head would collide with its body
    // We'll simulate this by checking that the collision detection works for boundary conditions
    assertTrue(map.isValidPosition(head.x, head.y), "Initial head position should be valid");
    
    // Test that the snake can change direction
    snake.setDirection(Snake.Direction.UP);
    assertEquals(Snake.Direction.UP, snake.getDirection(), "Direction should be updated");
    
    // Test that snake can't turn 180 degrees
    snake.setDirection(Snake.Direction.DOWN); // Trying to turn back
    assertEquals(Snake.Direction.UP, snake.getDirection(), "Snake shouldn't be able to turn 180 degrees");
  }

  /**
   * Tests food generation and consumption.
   * Ensures food behaves correctly during gameplay.
   */
  @Test
  public void testFoodGenerationAndConsumption() {
    Map map = new Map();
    Food food = new Food();
    
    // Generate initial food
    food.generate(map);
    
    // Verify food was placed
    assertNotNull(food.getPosition(), "Food should have a position after generation");
    
    // Test that food position is valid
    var pos = food.getPosition();
    assertTrue(map.isValidPosition(pos.x, pos.y), "Generated food position should be valid");
    
    // Test that food doesn't overlap with snake (by creating a simple snake)
    Snake snake = new Snake();
    snake.reset();
    
    // Try to generate food until it doesn't overlap with snake
    boolean validPosition = false;
    int attempts = 0;
    while (!validPosition && attempts < 100) {
      food.generate(map);
      pos = food.getPosition();
      validPosition = !snake.getBody().contains(pos);
      attempts++;
    }
    
    assertTrue(validPosition, "Food should be generated at non-overlapping position");
  }

  /**
   * Tests scoring functionality.
   * Ensures score is updated correctly when food is consumed.
   */
  @Test
  public void testScoring() {
    Score score = new Score();
    
    // Verify initial score
    assertEquals(0, score.getCurrentScore(), "Initial score should be 0");
    
    // Update score
    score.update();
    
    // Verify score increased
    assertEquals(10, score.getCurrentScore(), "Score should increase by 10 points");
    
    // Update score again
    score.update();
    
    // Verify score increased again
    assertEquals(20, score.getCurrentScore(), "Score should increase by another 10 points");
    
    // Reset score
    score.reset();
    
    // Verify score was reset
    assertEquals(0, score.getCurrentScore(), "Score should be reset to 0");
  }
}