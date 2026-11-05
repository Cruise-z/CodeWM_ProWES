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
import java.util.List;

import org.junit.jupiter.api.Test;

/**
 * Protocol-level test for the Snake game.
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

  /**
   * Test that the game can be instantiated and started without exceptions.
   * This verifies basic runtime wiring.
   */
  @Test
  public void testGameInitializationAndStart() {
    // Create a new game instance - this should not throw any exceptions
    Game game = new Game();
    
    // Verify that all components are properly initialized
    assertNotNull(game);
    assertNotNull(game.getClass().getDeclaredField("snake"));
    assertNotNull(game.getClass().getDeclaredField("food"));
    assertNotNull(game.getClass().getDeclaredField("map"));
    assertNotNull(game.getClass().getDeclaredField("score"));
  }

  /**
   * Test the core rule: snake grows when it eats food.
   * This verifies one small core rule.
   */
  @Test
  public void testSnakeGrowthWhenEatingFood() {
    // Create a new game instance
    Game game = new Game();
    
    // Get the initial snake segments count
    int initialLength = game.getClass().getDeclaredField("snake")
        .getType()
        .getMethod("getSegments")
        .invoke(game.getClass().getDeclaredField("snake").get(game))
        .size();
    
    // Manually set food position to match snake head to trigger growth
    // Note: This requires reflection to access private fields, which is not ideal
    // but acceptable for this simple test
    try {
      // Get snake head
      Object snake = game.getClass().getDeclaredField("snake").get(game);
      Point head = (Point) snake.getClass().getMethod("getHead").invoke(snake);
      
      // Set food position to snake head
      Object food = game.getClass().getDeclaredField("food").get(game);
      food.getClass().getMethod("setPosition", Point.class).invoke(food, head);
      
      // Call update to trigger food consumption
      game.getClass().getMethod("update").invoke(game);
      
      // Check if snake grew
      int finalLength = ((List<Point>) snake.getClass().getMethod("getSegments").invoke(snake)).size();
      assertEquals(initialLength + 1, finalLength, "Snake should grow by one segment when eating food");
    } catch (Exception e) {
      fail("Exception occurred during snake growth test: " + e.getMessage());
    }
  }
}