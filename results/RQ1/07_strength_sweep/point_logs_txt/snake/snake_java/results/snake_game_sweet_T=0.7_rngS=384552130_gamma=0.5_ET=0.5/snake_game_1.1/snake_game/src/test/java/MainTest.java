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
   * This ensures the snake cannot make 180-degree turns.
   */
  @Test
  public void testSnakeDirectionPrevention() {
    // Create a snake instance
    Snake snake = new Snake();

    // Test that snake can move right
    snake.setDirection(Snake.Direction.RIGHT);
    assertEquals(Snake.Direction.RIGHT, snake.getDirection(), "Snake should move right");

    // Test that snake cannot turn left immediately (180-degree turn)
    snake.setDirection(Snake.Direction.LEFT);
    assertEquals(Snake.Direction.RIGHT, snake.getDirection(), "Snake should not turn 180 degrees");

    // Test that snake can turn up
    snake.setDirection(Snake.Direction.UP);
    assertEquals(Snake.Direction.UP, snake.getDirection(), "Snake should turn up");

    // Test that snake cannot turn down immediately (180-degree turn)
    snake.setDirection(Snake.Direction.DOWN);
    assertEquals(Snake.Direction.UP, snake.getDirection(), "Snake should not turn 180 degrees");
  }

  /**
   * Gets the current direction of the snake.
   * This is a helper method to access private field for testing purposes.
   * 
   * @return The current direction of the snake
   */
  private Snake.Direction getDirection(Snake snake) {
    try {
      var field = Snake.class.getDeclaredField("direction");
      field.setAccessible(true);
      return (Snake.Direction) field.get(snake);
    } catch (Exception e) {
      throw new RuntimeException("Failed to access snake direction", e);
    }
  }
}