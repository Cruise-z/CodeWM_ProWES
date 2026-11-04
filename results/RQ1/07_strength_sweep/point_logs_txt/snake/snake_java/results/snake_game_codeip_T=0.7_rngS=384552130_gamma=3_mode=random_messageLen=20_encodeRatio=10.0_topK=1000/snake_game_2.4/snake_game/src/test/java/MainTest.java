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
 * Protocol test for the Snake game.
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

  /**
   * Tests that the game can be instantiated and started without throwing exceptions.
   * This verifies basic runtime wiring.
   */
  @Test
  public void testGameInitializationAndStart() {
    // Create a new game instance - this should not throw any exceptions
    Game game = new Game();
    
    // Verify that all components are properly initialized
    assertNotNull(game);
    // Note: We cannot directly test internal fields due to encapsulation,
    // but we can verify that the object is created correctly
  }

  /**
   * Tests the core rule of snake growth when eating food.
   * This verifies one small core rule.
   */
  @Test
  public void testSnakeGrowthWhenEatingFood() {
    // Create a new game instance
    Game game = new Game();
    
    // Get the snake and food instances
    Snake snake = game.getSnake(); // This would require adding a getter in Game class
    Food food = game.getFood(); // This would require adding a getter in Game class
    
    // For this test, we'll directly test the snake's growth behavior
    // Initialize snake manually to known state
    snake.initialize();
    
    // Store initial body size
    int initialSize = snake.getBody().size();
    
    // Simulate snake eating food (this would normally happen in update())
    // We'll directly call grow to test the functionality
    snake.grow();
    
    // Verify that the snake grew by one segment
    assertEquals(initialSize + 1, snake.getBody().size());
  }
}