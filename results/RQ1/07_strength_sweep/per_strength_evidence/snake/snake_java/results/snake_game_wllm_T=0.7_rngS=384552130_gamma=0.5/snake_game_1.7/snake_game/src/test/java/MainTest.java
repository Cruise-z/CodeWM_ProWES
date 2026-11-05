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

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import java.awt.Point;
import org.junit.Test;

/**
 * Protocol-level test for the Snake game.
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

  /**
   * Tests basic runtime wiring by ensuring the game can be instantiated and started.
   * This validates that all core components are properly connected.
   */
  @Test
  public void testGameInitializationAndStart() {
    // Create a new Game instance - this should not throw any exceptions
    Game game = new Game();
    
    // Verify that the game components are properly initialized
    assertNotNull(game);
    assertNotNull(game.snake);
    assertNotNull(game.food);
    assertNotNull(game.map);
    assertNotNull(game.score);
  }

  /**
   * Tests one small core rule: snake movement and collision detection.
   * This validates that the snake moves correctly and detects collisions.
   */
  @Test
  public void testSnakeMovementAndCollision() {
    // Create a new game instance
    Game game = new Game();
    
    // Get the snake and map
    Snake snake = game.snake;
    Map map = game.map;
    
    // Verify initial snake position
    Point initialHead = snake.getHead();
    assertEquals(new Point(10, 10), initialHead);
    
    // Move the snake once
    snake.move();
    
    // Verify the snake moved correctly (should move right by default)
    Point newHead = snake.getHead();
    assertEquals(new Point(11, 10), newHead);
    
    // Test collision detection - move snake outside bounds
    // Reset snake to a position near boundary
    snake.reset();
    snake.changeDirection(Snake.Direction.LEFT);
    
    // Move snake left until it hits the left boundary
    for (int i = 0; i < 11; i++) { // Move 11 times to hit boundary
      snake.move();
    }
    
    // Check that the snake has collided
    assertTrue(map.checkCollision(snake));
  }

  /**
   * Helper method to assert non-null values.
   * This avoids importing Assert directly and keeps the test self-contained.
   */
  private void assertNotNull(Object obj) {
    assertTrue("Object should not be null", obj != null);
  }
}