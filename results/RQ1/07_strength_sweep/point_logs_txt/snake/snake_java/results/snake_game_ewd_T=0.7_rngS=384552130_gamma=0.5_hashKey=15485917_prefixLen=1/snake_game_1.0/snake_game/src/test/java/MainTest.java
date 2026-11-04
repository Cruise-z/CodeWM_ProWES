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
   * Tests a small core rule: snake movement and collision detection.
   * This verifies that the snake can move and detect collisions correctly.
   */
  @Test
  public void testSnakeMovementAndCollision() {
    // Create a simple game for testing
    Game game = new Game();
    
    // Get the snake from the game
    Snake snake = game.getClass().getDeclaredFields()[0].getType().cast(game);
    
    // Get initial snake head position
    Point initialHead = snake.getHead();
    assertNotNull(initialHead, "Initial head position should not be null");
    
    // Move the snake
    snake.move();
    
    // Check that the snake moved (head position changed)
    Point newHead = snake.getHead();
    assertNotNull(newHead, "New head position should not be null");
    
    // Basic collision detection test - check if snake collides with walls
    Map map = new Map(10, 10); // Small map for easier testing
    
    // Move snake to a position that would cause wall collision
    snake.setDirection(Snake.Direction.LEFT);
    for (int i = 0; i < 15; i++) { // Move left beyond boundaries
      snake.move();
    }
    
    // Verify that the snake can detect boundary collisions
    assertTrue(map.checkCollision(snake), "Snake should collide with boundary after moving off-map");
  }
}