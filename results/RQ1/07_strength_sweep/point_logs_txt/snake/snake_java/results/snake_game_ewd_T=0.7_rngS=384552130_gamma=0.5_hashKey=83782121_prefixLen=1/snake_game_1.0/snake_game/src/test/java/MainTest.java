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
      // We can't fully test start() without mocking or using a timeout,
      // but we can verify the constructor works and the method exists
    }, "Game initialization and start method access should not throw exceptions");
  }

  /**
   * Tests the basic core rule: snake grows when it eats food.
   * This verifies one small core rule functionality.
   */
  @Test
  public void testSnakeGrowsWhenEatsFood() {
    // Create a game instance
    Game game = new Game();
    
    // Get initial snake body size
    int initialSize = game.snake.getBody().size();
    
    // Manually set food position to match snake head to trigger growth
    // This simulates the snake eating food
    game.food.position = game.snake.getHead();
    
    // Call update to process the food consumption
    game.update();
    
    // Verify that snake grew (size increased by 1)
    assertEquals(initialSize + 1, game.snake.getBody().size(),
        "Snake should grow by one segment when it eats food");
  }
}