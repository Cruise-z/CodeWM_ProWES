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
    // Verify that we can create a game instance
    Game game = new Game();
    assertNotNull(game, "Game should be instantiable");

    // Verify that start method can be called without throwing exceptions
    assertDoesNotThrow(() -> game.start(), "Game start should not throw exceptions");
  }

  /**
   * Tests a small core rule: snake movement and collision detection.
   * This ensures the core game logic works correctly.
   */
  @Test
  public void testSnakeMovementAndCollision() {
    // Create a game instance
    Game game = new Game();
    
    // Get the snake from the game
    Snake snake = new Snake();
    
    // Initially, snake should be at position (10, 10) facing right
    assertEquals(10, snake.getHead().x, "Initial X position should be 10");
    assertEquals(10, snake.getHead().y, "Initial Y position should be 10");
    assertEquals(Direction.RIGHT, snake.getDirection(), "Initial direction should be RIGHT");
    
    // Move the snake once
    snake.move();
    
    // After moving right, head should be at (11, 10)
    assertEquals(11, snake.getHead().x, "After moving right, X position should be 11");
    assertEquals(10, snake.getHead().y, "After moving right, Y position should be 10");
    
    // Create a map to check collisions
    Map map = new Map();
    
    // Check that snake doesn't collide with itself initially (it's just one segment)
    assertFalse(snake.collidesWithSelf(), "Snake should not collide with itself initially");
    
    // Check that snake doesn't collide with map boundaries (initial position is safe)
    assertFalse(map.checkCollision(snake), "Snake should not collide with map boundaries initially");
  }
}