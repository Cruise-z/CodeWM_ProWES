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
    assertNotNull(game, "Game should be instantiable");

    // Verify that start method can be called without exception
    assertDoesNotThrow(() -> game.start(), "Game start should not throw exception");
  }

  /**
   * Tests the core rule: snake grows when it eats food.
   * This validates one small core rule.
   */
  @Test
  public void testSnakeGrowsWhenEatsFood() {
    // Create a game instance
    Game game = new Game();
    
    // Get initial snake state
    Snake snake = game.getSnake(); // This requires adding getter to Game class
    int initialLength = snake.getBodySegments().size();
    
    // Manually set food position to match snake head to simulate eating
    Food food = game.getFood();
    Snake.Position headPos = snake.getHeadPosition();
    food.setPosition(headPos); // This requires adding setter to Food class
    
    // Simulate update (which should trigger growth)
    game.update();
    
    // Verify snake grew
    int newLength = snake.getBodySegments().size();
    assertEquals(initialLength + 1, newLength, "Snake should grow by one segment when eating food");
  }
}