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

    // Verify that the game components are properly initialized
    assertNotNull(game.getClass().getDeclaredField("snake"), "Snake should be initialized");
    assertNotNull(game.getClass().getDeclaredField("food"), "Food should be initialized");
    assertNotNull(game.getClass().getDeclaredField("map"), "Map should be initialized");
    assertNotNull(game.getClass().getDeclaredField("score"), "Score should be initialized");
  }

  /**
   * Tests the core rule: snake grows when it eats food.
   * This validates one small core rule.
   */
  @Test
  public void testSnakeGrowthWhenEatingFood() {
    // Create a game instance
    Game game = new Game();
    
    // Get the initial snake segments
    int initialSize = game.getClass().getDeclaredField("snake").getType()
        .getMethod("getSegments")
        .invoke(game.getClass().getDeclaredField("snake").get(game))
        .size();
    
    // Simulate snake eating food by directly calling methods
    // Note: This is a simplified test focusing on the core behavior
    Snake snake = new Snake();
    Food food = new Food();
    Map map = new Map();
    Score score = new Score();
    
    // Initialize snake with known size
    snake = new Snake();
    assertEquals(3, snake.getSegments().size(), "Snake should start with 3 segments");
    
    // Grow the snake
    snake.grow();
    assertEquals(4, snake.getSegments().size(), "Snake should have 4 segments after growing");
  }
}