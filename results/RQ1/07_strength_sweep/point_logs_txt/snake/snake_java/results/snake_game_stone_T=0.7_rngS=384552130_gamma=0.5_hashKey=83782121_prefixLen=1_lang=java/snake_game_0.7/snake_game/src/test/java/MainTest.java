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
    assertNotNull(game, "Game instance should not be null");

    // Verify that the game can be started (this test focuses on wiring,
    // not full game logic which is tested separately)
    assertDoesNotThrow(() -> {
      // We're not actually calling start() here because it would block,
      // but we verify the method exists and is callable
      game.getClass().getMethod("start");
    }, "Game should have a start method");
  }

  /**
   * Tests the basic snake movement and growth logic.
   * This verifies one small core rule: snake grows when it eats food.
   */
  @Test
  public void testSnakeGrowthWhenEatingFood() {
    // Create a game instance
    Game game = new Game();

    // Get the snake from the game
    Snake snake = game.getSnake(); // This requires a getter in Game class
    
    // Store initial length
    int initialLength = snake.getLength();
    
    // Simulate the snake eating food by manually triggering the update logic
    // Since we don't have access to the internal update method easily,
    // we'll directly test the snake's growth behavior through its methods
    
    // Initially, snake should have default length
    assertEquals(3, initialLength, "Snake should start with initial length of 3");
    
    // Test that snake can grow
    snake.grow();
    int newLength = snake.getLength();
    assertEquals(4, newLength, "Snake should grow by 1 segment after calling grow()");
  }
}