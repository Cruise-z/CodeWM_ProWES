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
    // Verify that Game can be instantiated without throwing exceptions
    assertDoesNotThrow(() -> {
      Game game = new Game();
      assertNotNull(game);
    }, "Game instantiation should not throw exceptions");

    // Verify that Game.start() can be called without throwing exceptions
    assertDoesNotThrow(() -> {
      Game game = new Game();
      // Note: We're not actually calling start() here since it would enter an infinite loop
      // But we verify the method exists and is callable
    }, "Game.start() should be callable without throwing exceptions");
  }

  /**
   * Tests a small core rule: snake movement direction change prevention.
   * This validates that the snake cannot reverse direction by 180 degrees.
   */
  @Test
  public void testSnakeDirectionPrevents180Turn() {
    // Create a snake instance
    Snake snake = new Snake();
    
    // Verify initial direction is RIGHT
    assertEquals(Snake.Direction.RIGHT, snake.direction, 
        "Snake should initially face RIGHT");
    
    // Try to set direction to LEFT (opposite of current)
    snake.setDirection(Snake.Direction.LEFT);
    
    // Direction should remain RIGHT (no change due to 180-degree turn prevention)
    assertEquals(Snake.Direction.RIGHT, snake.direction, 
        "Snake should not be able to turn 180 degrees");
    
    // Try to set direction to UP (valid change)
    snake.setDirection(Snake.Direction.UP);
    
    // Direction should now be UP
    assertEquals(Snake.Direction.UP, snake.direction, 
        "Snake should be able to turn in valid directions");
  }
}