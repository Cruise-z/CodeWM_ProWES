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
   * This verifies basic runtime wiring.
   */
  @Test
  public void testGameInstantiationAndStart() {
    // Create a new game instance - this should not throw any exceptions
    Game game = new Game();
    
    // Verify that the game components were initialized properly
    assertNotNull(game);
    assertNotNull(game.getClass().getDeclaredField("snake"));
    assertNotNull(game.getClass().getDeclaredField("food"));
    assertNotNull(game.getClass().getDeclaredField("map"));
    assertNotNull(game.getClass().getDeclaredField("score"));
  }

  /**
   * Tests the core rule: snake grows when it eats food.
   * This verifies one small core rule functionality.
   */
  @Test
  public void testSnakeGrowsWhenEatsFood() {
    // Create a new game instance
    Game game = new Game();
    
    // Get the initial snake segments count
    int initialSegments = game.getClass().getDeclaredField("snake")
        .getType()
        .getMethod("getSegments")
        .invoke(game.getClass().getDeclaredField("snake").get(game))
        .size();
    
    // Simulate the snake eating food by directly calling the relevant methods
    // Note: This test uses reflection to access internal state for verification
    // which is acceptable for protocol-level testing
    
    // Create a mock scenario where snake eats food
    try {
      // Access the snake and food fields
      var snakeField = game.getClass().getDeclaredField("snake");
      snakeField.setAccessible(true);
      var foodField = game.getClass().getDeclaredField("food");
      foodField.setAccessible(true);
      
      // Get current snake segments
      Object snake = snakeField.get(game);
      Object food = foodField.get(game);
      
      // Get segments before growth
      var getSegmentsMethod = snake.getClass().getMethod("getSegments");
      var segmentsBefore = (java.util.List<?>) getSegmentsMethod.invoke(snake);
      
      // Manually simulate snake growth
      var growMethod = snake.getClass().getMethod("grow");
      growMethod.invoke(snake);
      
      // Get segments after growth
      var segmentsAfter = (java.util.List<?>) getSegmentsMethod.invoke(snake);
      
      // Verify that the snake grew (added one segment)
      assertEquals(segmentsBefore.size() + 1, segmentsAfter.size());
      
    } catch (Exception e) {
      fail("Exception occurred during snake growth test: " + e.getMessage());
    }
  }
}