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

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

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
    // Create a new game instance
    Game game = new Game();
    
    // Verify that the game can be created without throwing exceptions
    assertNotNull(game);
    
    // Verify that all components are properly initialized
    assertNotNull(game.getSnake());
    assertNotNull(game.getFood());
    assertNotNull(game.getMap());
    assertNotNull(game.getScore());
  }

  /**
   * Tests the core rule: snake grows when it eats food.
   * This verifies one small core rule.
   */
  @Test
  public void testSnakeGrowsWhenEatsFood() {
    // Create a new game instance
    Game game = new Game();
    
    // Get initial snake length
    int initialLength = game.getSnake().getBody().length;
    
    // Simulate the snake eating food by directly manipulating the game state
    // Set food position to snake's head position to trigger consumption
    game.getFood().setPosition(game.getSnake().getHead()[0], game.getSnake().getHead()[1]);
    
    // Perform one game update cycle
    game.update();
    
    // Check that snake has grown
    int newLength = game.getSnake().getBody().length;
    assertEquals(initialLength + 1, newLength, "Snake should grow by one segment when eating food");
  }

  /**
   * Tests that the game correctly detects collisions with boundaries.
   */
  @Test
  public void testBoundaryCollisionDetection() {
    // Create a new game instance
    Game game = new Game();
    
    // Move snake to boundary (outside map)
    game.getSnake().setDirection(0); // Move up
    game.getSnake().move(); // Move into invalid position
    
    // Check collision
    boolean collision = game.getMap().checkCollision(game.getSnake());
    assertTrue(collision, "Should detect collision with map boundary");
  }

  /**
   * Tests that the score updates correctly when food is consumed.
   */
  @Test
  public void testScoreUpdate() {
    // Create a new game instance
    Game game = new Game();
    
    // Get initial score
    int initialScore = game.getScore().getValue();
    
    // Simulate food consumption
    game.getFood().setPosition(game.getSnake().getHead()[0], game.getSnake().getHead()[1]);
    game.update();
    
    // Check that score increased
    int newScore = game.getScore().getValue();
    assertEquals(initialScore + 1, newScore, "Score should increase by one when food is consumed");
  }

  /**
   * Helper method to check if object is not null.
   * This is a simplified version of Assert.notNull from other libraries.
   */
  private void assertNotNull(Object obj) {
    assertTrue(obj != null, "Object should not be null");
  }
}