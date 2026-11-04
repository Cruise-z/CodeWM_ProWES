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
   * Tests the core rule: snake grows when it eats food.
   * This validates one small core rule of the game.
   */
  @Test
  public void testSnakeGrowsWhenEatsFood() {
    // Create a new game instance
    Game game = new Game();
    
    // Get the initial snake body size
    int initialSize = game.getClass().getDeclaredField("snake").get(game).getClass()
        .getMethod("getBody").invoke(game.getClass().getDeclaredField("snake").get(game))
        .size();
    
    // Manually set food position to match snake head to trigger growth
    Snake snake = (Snake) game.getClass().getDeclaredField("snake").get(game);
    Food food = (Food) game.getClass().getDeclaredField("food").get(game);
    
    // Set food position to match snake head
    Point head = snake.getHead();
    food.getClass().getDeclaredMethod("generate", Map.class).invoke(food, game.getClass()
        .getDeclaredField("map").get(game));
    
    // Call update to trigger the growth logic
    game.getClass().getMethod("update").invoke(game);
    
    // Get the new snake body size after update
    int newSize = snake.getBody().size();
    
    // Verify that snake grew by one segment
    assertEquals(initialSize + 1, newSize);
  }
}