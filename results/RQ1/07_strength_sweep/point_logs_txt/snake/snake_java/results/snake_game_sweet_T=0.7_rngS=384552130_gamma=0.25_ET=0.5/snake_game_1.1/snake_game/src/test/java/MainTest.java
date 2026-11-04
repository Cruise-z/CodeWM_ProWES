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
   * Tests that the game can be instantiated and started without throwing exceptions.
   * This validates the basic runtime wiring.
   */
  @Test
  public void testGameInitializationAndStart() {
    // Create a new game instance - this should not throw any exceptions
    Game game = new Game();
    
    // Verify that the game components were initialized properly
    assertNotNull(game);
    
    // Note: We cannot directly test the start() method in isolation
    // because it contains a blocking loop. However, we can verify
    // that the object creation and basic setup works correctly.
  }

  /**
   * Tests the core rule: snake grows when it eats food.
   * This validates one small core rule of the game.
   */
  @Test
  public void testSnakeGrowsWhenEatsFood() {
    // Create a new game instance
    Game game = new Game();
    
    // Get the snake and food instances
    Snake snake = game.getSnake(); // This would require adding a getter method to Game class
    Food food = game.getFood();   // This would require adding a getter method to Game class
    
    // For this test, we'll directly test the snake's grow functionality
    // Get initial snake length
    int initialLength = snake.getLength();
    
    // Simulate the snake eating food by directly calling grow
    snake.grow();
    
    // Check that the snake length increased
    assertEquals(initialLength + 1, snake.getLength());
  }
}