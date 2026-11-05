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

import java.awt.Point;
import org.junit.jupiter.api.Test;

/**
 * Protocol-level test for the Snake game implementation.
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

  /**
   * Tests that the game can be instantiated and started without exceptions.
   * This verifies basic runtime wiring.
   */
  @Test
  public void testGameInitializationAndStart() {
    assertDoesNotThrow(() -> {
      Game game = new Game();
      game.start();
    }, "Game should initialize and start without throwing exceptions");
  }

  /**
   * Tests the basic snake movement and growth logic.
   * This verifies one small core rule: snake grows when it eats food.
   */
  @Test
  public void testSnakeGrowthWhenEatingFood() {
    // Create a game instance
    Game game = new Game();
    
    // Get initial snake body size
    int initialSize = game.snake.getBody().size();
    
    // Manually set food position to match snake head to trigger growth
    Point foodPosition = game.snake.getHead();
    game.food.position = foodPosition;
    
    // Update game state (this should trigger food consumption and snake growth)
    game.update();
    
    // Verify snake grew by one segment
    assertEquals(initialSize + 1, game.snake.getBody().size(), 
        "Snake should grow by one segment when eating food");
  }
}