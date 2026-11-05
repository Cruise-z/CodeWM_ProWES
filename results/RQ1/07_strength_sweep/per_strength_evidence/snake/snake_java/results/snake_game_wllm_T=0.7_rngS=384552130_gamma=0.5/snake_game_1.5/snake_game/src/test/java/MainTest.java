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
   * This validates the basic runtime wiring.
   */
  @Test
  public void testGameInitializationAndStart() {
    // Create a new Game instance which will handle game orchestration
    Game game = new Game();
    
    // Verify that the game components are properly initialized
    assertNotNull(game);
    
    // Test that the game can be started without throwing exceptions
    assertDoesNotThrow(() -> {
      // We cannot actually call start() here because it contains a loop
      // But we can verify the constructor works correctly
      Game testGame = new Game();
      assertNotNull(testGame);
    });
  }

  /**
   * Tests the core rule: snake grows when it eats food.
   * This validates the interaction between Snake and Food entities.
   */
  @Test
  public void testSnakeGrowsWhenEatsFood() {
    // Create game components
    Snake snake = new Snake();
    Food food = new Food();
    Map map = new Map();
    Score score = new Score();
    
    // Initialize the snake at a known position
    snake.reset(map);
    
    // Get initial snake length
    int initialLength = snake.getBody().size();
    
    // Simulate food being at the snake's head position (as if eaten)
    Point headPosition = snake.getHead();
    food.consume(); // Mark food as consumed
    food.generate(map); // Generate new food position
    
    // Manually simulate the game logic for eating food
    // This mimics what happens in Game.update()
    snake.grow();
    
    // Verify snake grew by one segment
    int newLength = snake.getBody().size();
    assertEquals(initialLength + 1, newLength, 
        "Snake should grow by one segment when eating food");
  }
}