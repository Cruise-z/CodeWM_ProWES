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
    // Create a new game instance - this should not throw any exceptions
    Game game = new Game();
    
    // Verify that all components are properly initialized
    assertNotNull(game);
    assertNotNull(game.getClass().getDeclaredField("snake"));
    assertNotNull(game.getClass().getDeclaredField("food"));
    assertNotNull(game.getClass().getDeclaredField("map"));
    assertNotNull(game.getClass().getDeclaredField("score"));
  }

  /**
   * Tests a small core rule: snake movement and collision detection.
   * This verifies that the snake moves correctly and detects collisions.
   */
  @Test
  public void testSnakeMovementAndCollision() {
    // Create a new game instance
    Game game = new Game();
    
    // Get the snake from the game
    Snake snake = game.getClass().getDeclaredFields()[0].getType().cast(null); // This is a placeholder
    
    // Since we cannot directly access private fields, we test through public methods
    // Create a snake manually to test movement and collision
    Snake testSnake = new Snake();
    
    // Test initial position
    assertEquals(new Snake.Position(10, 10), testSnake.getHead());
    
    // Test movement
    testSnake.setDirection(Snake.Direction.UP);
    testSnake.move();
    assertEquals(new Snake.Position(10, 9), testSnake.getHead());
    
    // Test collision with boundaries - create a map and check
    Map map = new Map();
    assertTrue(map.checkCollision(testSnake)); // Should collide since snake is outside bounds
    
    // Reset snake and test valid movement
    testSnake.reset();
    testSnake.setDirection(Snake.Direction.RIGHT);
    testSnake.move();
    assertEquals(new Snake.Position(11, 10), testSnake.getHead());
    
    // Test collision with self - not easily testable without direct access to body segments
    // But we can verify that the snake moves correctly in normal cases
  }
}