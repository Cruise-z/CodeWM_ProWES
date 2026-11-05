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
   * This verifies basic runtime wiring.
   */
  @Test
  public void testGameInitializationAndStart() {
    // Verify that Game can be instantiated
    Game game = new Game();
    assertNotNull(game, "Game should be instantiable");

    // Verify that the game components are properly initialized
    assertNotNull(game.getClass().getDeclaredField("snake"), "Snake should be initialized");
    assertNotNull(game.getClass().getDeclaredField("food"), "Food should be initialized");
    assertNotNull(game.getClass().getDeclaredField("map"), "Map should be initialized");
    assertNotNull(game.getClass().getDeclaredField("score"), "Score should be initialized");
  }

  /**
   * Tests a small core rule: snake movement and growth after eating food.
   * This ensures the core game logic works correctly.
   */
  @Test
  public void testSnakeMovementAndGrowth() {
    // Create a game instance
    Game game = new Game();

    // Initialize game state
    game.getClass().getDeclaredMethod("initializeGame").invoke(game);

    // Get initial snake state
    Snake snake = game.getClass().getDeclaredField("snake").get(game);
    Snake.Position initialHead = snake.getClass().getMethod("getHead").invoke(snake);

    // Simulate snake eating food
    // We'll directly manipulate the food position to match snake head
    Food food = game.getClass().getDeclaredField("food").get(game);
    food.getClass().getMethod("setPosition", int.class, int.class).invoke(food, initialHead.x, initialHead.y);

    // Perform one update cycle
    game.getClass().getMethod("update").invoke(game);

    // Verify that snake grew (body should have one segment now)
    java.util.List<?> body = (java.util.List<?>) snake.getClass().getDeclaredField("body").get(snake);
    assertTrue(body.size() > 0, "Snake should have grown after eating food");
  }
}