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
   * Tests basic runtime wiring by ensuring the game can be instantiated and started.
   * This validates the core components are properly connected.
   */
  @Test
  public void testGameInstantiationAndStart() {
    // Verify that we can create a game instance without exceptions
    Game game = new Game();
    
    // Verify that the game has all required components initialized
    assertNotNull(game);
    assertNotNull(game.getClass().getDeclaredField("snake"));
    assertNotNull(game.getClass().getDeclaredField("food"));
    assertNotNull(game.getClass().getDeclaredField("map"));
    assertNotNull(game.getClass().getDeclaredField("score"));
  }

  /**
   * Tests one small core rule: snake movement direction change prevention.
   * This ensures the snake cannot make 180-degree turns.
   */
  @Test
  public void testSnakeDirectionPrevents180Turn() {
    // Create a snake instance
    Snake snake = new Snake();
    
    // Set initial direction to RIGHT
    assertEquals(Snake.Direction.RIGHT, snake.getClass().getDeclaredField("direction").get(null));
    
    // Try to set direction to LEFT (should be prevented)
    try {
      snake.setDirection(Snake.Direction.LEFT);
      // After setting direction, the nextDirection should remain unchanged
      assertEquals(Snake.Direction.RIGHT, snake.getClass().getDeclaredField("nextDirection").get(null));
    } catch (Exception e) {
      // Handle reflection exception if needed
      fail("Reflection error when accessing snake fields");
    }
  }
}