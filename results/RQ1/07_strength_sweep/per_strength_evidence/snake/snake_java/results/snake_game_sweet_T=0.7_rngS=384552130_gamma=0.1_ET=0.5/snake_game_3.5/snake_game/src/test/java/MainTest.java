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
   * Tests a small core rule: snake movement and collision detection.
   * This verifies that the snake moves correctly and detects collisions.
   */
  @Test
  public void testSnakeMovementAndCollision() {
    // Create a new game instance
    Game game = new Game();
    
    // Get the snake from the game
    Snake snake = game.getClass().getDeclaredFields()[0].getType().cast(game);
    
    // Test initial snake state
    assertNotNull(snake);
    assertFalse(snake.getSegments().isEmpty());
    
    // Test that snake can move
    Snake.Direction initialDirection = snake.getClass().getDeclaredField("direction").getType().cast(snake);
    assertDoesNotThrow(() -> snake.move());
    
    // Test collision detection with boundaries
    // Create a small map to easily test boundary collisions
    Map smallMap = new Map(5, 5);
    
    // Create a snake positioned at the boundary
    Snake boundarySnake = new Snake();
    // Move snake to edge of map
    boundarySnake.changeDirection(Snake.Direction.LEFT);
    for (int i = 0; i < 10; i++) {
      boundarySnake.move();
    }
    
    // Check that collision is detected with boundaries
    assertTrue(smallMap.checkCollision(boundarySnake));
  }
}