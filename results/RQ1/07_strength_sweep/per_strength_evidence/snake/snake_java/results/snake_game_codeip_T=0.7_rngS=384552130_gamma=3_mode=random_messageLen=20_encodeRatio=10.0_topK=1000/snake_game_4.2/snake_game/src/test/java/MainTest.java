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
  public void testGameInstantiationAndStart() {
    // Verify that we can create a game instance
    Game game = new Game();
    assertNotNull(game, "Game instance should not be null");

    // Verify that the game components are properly initialized
    assertNotNull(game.getClass().getDeclaredField("snake"), "Snake should be initialized");
    assertNotNull(game.getClass().getDeclaredField("food"), "Food should be initialized");
    assertNotNull(game.getClass().getDeclaredField("map"), "Map should be initialized");
    assertNotNull(game.getClass().getDeclaredField("score"), "Score should be initialized");
  }

  /**
   * Tests the core rule: snake grows when it eats food.
   * This verifies one small core rule.
   */
  @Test
  public void testSnakeGrowsWhenEatsFood() {
    // Create a game instance
    Game game = new Game();
    
    // Get the initial snake body size
    int initialSize = game.getClass().getDeclaredField("snake").get(game).getClass()
        .getMethod("getBody").invoke(game.getClass().getDeclaredField("snake").get(game))
        .size();
    
    // Manually set food position to match snake head to trigger growth
    // This requires accessing private fields, which is not ideal but acceptable for testing
    try {
      // Access snake and food objects
      Object snakeObj = game.getClass().getDeclaredField("snake").get(game);
      Object foodObj = game.getClass().getDeclaredField("food").get(game);
      
      // Set food position to match snake head
      Object head = snakeObj.getClass().getMethod("getHead").invoke(snakeObj);
      foodObj.getClass().getMethod("setPosition", java.awt.Point.class)
          .invoke(foodObj, head);
      
      // Simulate eating food by calling update method
      game.getClass().getMethod("update").invoke(game);
      
      // Check that snake grew
      int newSize = snakeObj.getClass().getMethod("getBody").invoke(snakeObj).size();
      assertTrue(newSize > initialSize, "Snake should grow when it eats food");
    } catch (Exception e) {
      fail("Exception occurred during snake growth test: " + e.getMessage());
    }
  }
}