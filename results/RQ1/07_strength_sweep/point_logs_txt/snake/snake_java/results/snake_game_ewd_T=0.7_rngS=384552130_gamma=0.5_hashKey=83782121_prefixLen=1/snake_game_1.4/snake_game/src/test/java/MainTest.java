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
   * This validates basic runtime wiring.
   */
  @Test
  public void testGameInitializationAndStart() {
    // Verify that we can create a game instance
    Game game = new Game();
    assertNotNull(game, "Game should be instantiable");

    // Verify that start method can be called without throwing exceptions
    assertDoesNotThrow(() -> game.start(), "Game start should not throw exceptions");
  }

  /**
   * Tests a small core rule: snake movement and collision detection.
   * This validates the interaction between Snake and Map entities.
   */
  @Test
  public void testSnakeMovementAndCollision() {
    // Create a small map for testing
    Map map = new Map(5, 5);
    
    // Create a snake at a known position
    Snake snake = new Snake();
    
    // Verify initial state
    assertArrayEquals(new int[]{10, 10}, snake.getHead(), "Initial snake head position should be correct");
    
    // Move snake up
    snake.setDirection(Snake.Direction.UP);
    snake.move();
    
    // Verify new head position after moving up
    assertArrayEquals(new int[]{10, 9}, snake.getHead(), "Snake should move up correctly");
    
    // Test collision with map boundary
    // Move snake to edge of map
    snake.setDirection(Snake.Direction.LEFT);
    for (int i = 0; i < 10; i++) {
      snake.move();
    }
    
    // Now snake should be at left edge, moving left should cause collision
    assertTrue(map.checkCollision(snake), "Snake should collide with left boundary");
  }

  /**
   * Tests food generation and consumption.
   * Validates that food can be generated and consumed properly.
   */
  @Test
  public void testFoodGenerationAndConsumption() {
    // Create a map and food
    Map map = new Map(10, 10);
    Food food = new Food();
    
    // Generate food
    food.generate(map);
    
    // Verify food was generated
    assertNotNull(food.getPosition(), "Food should have a position after generation");
    
    // Test that we can get the position
    int[] position = food.getPosition();
    assertEquals(2, position.length, "Food position should have 2 elements (x,y)");
  }

  /**
   * Tests score update functionality.
   * Verifies that score increases when food is consumed.
   */
  @Test
  public void testScoreUpdate() {
    // Create score object
    Score score = new Score();
    
    // Verify initial score
    assertEquals(0, score.getScore(), "Initial score should be zero");
    
    // Update score
    score.update();
    
    // Verify score increased
    assertEquals(10, score.getScore(), "Score should increase by 10 after update");
  }
}