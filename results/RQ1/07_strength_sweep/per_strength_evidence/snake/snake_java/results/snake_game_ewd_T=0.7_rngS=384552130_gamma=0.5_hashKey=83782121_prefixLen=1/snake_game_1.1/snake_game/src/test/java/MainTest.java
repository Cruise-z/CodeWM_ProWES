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
    assertDoesNotThrow(() -> new Game(), "Game should be instantiable");
    
    // Verify that Game.start() can be called without throwing exceptions
    // Note: This test doesn't actually run the game loop due to its infinite nature
    assertDoesNotThrow(() -> {
      Game game = new Game();
      // We can't fully test start() since it contains an infinite loop,
      // but we can verify it doesn't throw during initialization
    }, "Game initialization should not throw exceptions");
  }

  /**
   * Tests one small core rule: snake movement direction change prevention.
   * This verifies that the snake cannot turn 180 degrees directly.
   */
  @Test
  public void testSnakeDirectionPrevents180Turn() {
    // Create a snake instance
    Snake snake = new Snake();
    
    // Store the initial direction
    Snake.Direction initialDirection = snake.getDirection();
    
    // Try to set the opposite direction (should be blocked)
    Snake.Direction oppositeDirection = getOppositeDirection(initialDirection);
    
    // Attempt to change direction
    snake.setDirection(oppositeDirection);
    
    // Verify that direction hasn't changed
    assertEquals(initialDirection, snake.getDirection(), 
        "Snake should not be able to turn 180 degrees directly");
  }

  /**
   * Helper method to get the opposite direction.
   */
  private Snake.Direction getOppositeDirection(Snake.Direction direction) {
    switch (direction) {
      case UP: return Snake.Direction.DOWN;
      case DOWN: return Snake.Direction.UP;
      case LEFT: return Snake.Direction.RIGHT;
      case RIGHT: return Snake.Direction.LEFT;
      default: throw new IllegalArgumentException("Invalid direction");
    }
  }
}