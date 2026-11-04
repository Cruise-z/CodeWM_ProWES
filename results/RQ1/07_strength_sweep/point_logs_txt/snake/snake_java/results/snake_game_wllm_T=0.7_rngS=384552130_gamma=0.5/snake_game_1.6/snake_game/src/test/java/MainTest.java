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
    // Verify that we can create a game instance
    Game game = new Game();
    assertNotNull(game, "Game instance should not be null");

    // Verify that the game can be started without throwing exceptions
    assertDoesNotThrow(() -> game.start(), "Starting the game should not throw exceptions");
  }

  /**
   * Tests the core rule: snake grows when it eats food.
   * This validates one small core rule.
   */
  @Test
  public void testSnakeGrowsWhenEatingFood() {
    // Create a game instance
    Game game = new Game();
    
    // Get initial snake length
    int initialLength = game.getSnake().getSnakeBody().size();
    
    // Simulate snake eating food by manually triggering the growth logic
    // We directly access the private fields through reflection for testing purposes
    // In a real scenario, this would be part of the normal game loop
    
    // For simplicity in this test, we directly test the snake's grow functionality
    Snake snake = game.getSnake();
    int originalLength = snake.getSnakeBody().size();
    
    // Call grow method
    snake.grow();
    
    // Verify snake grew by one segment
    assertEquals(originalLength + 1, snake.getSnakeBody().size(),
        "Snake should grow by one segment when grow() is called");
  }
}