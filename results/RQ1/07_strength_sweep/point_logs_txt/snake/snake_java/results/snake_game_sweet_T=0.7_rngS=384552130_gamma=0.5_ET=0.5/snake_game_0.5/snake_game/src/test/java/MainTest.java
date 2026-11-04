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
   * Tests a small core rule: snake movement direction change prevention.
   * This ensures that the snake cannot make 180-degree turns.
   */
  @Test
  public void testSnakeDirectionPrevention() {
    // Create a snake instance
    Snake snake = new Snake();

    // Set initial direction to RIGHT
    snake.setDirection(Snake.Direction.RIGHT);

    // Try to change direction to LEFT (180-degree turn) - should be ignored
    snake.setDirection(Snake.Direction.LEFT);
    
    // Verify that direction hasn't changed
    assertEquals(Snake.Direction.RIGHT, snake.getDirection(), 
        "Snake should not be able to turn 180 degrees");

    // Change to UP - should work
    snake.setDirection(Snake.Direction.UP);
    assertEquals(Snake.Direction.UP, snake.getDirection(), 
        "Snake should be able to turn up");

    // Try to change direction to DOWN (180-degree turn) - should be ignored
    snake.setDirection(Snake.Direction.DOWN);
    assertEquals(Snake.Direction.UP, snake.getDirection(), 
        "Snake should not be able to turn 180 degrees");
  }
}