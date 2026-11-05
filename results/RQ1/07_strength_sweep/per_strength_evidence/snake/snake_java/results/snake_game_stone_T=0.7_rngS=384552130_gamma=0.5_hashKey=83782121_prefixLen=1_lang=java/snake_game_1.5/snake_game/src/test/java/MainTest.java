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

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.awt.Point;
import java.util.List;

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
  public void testGameInitialization() {
    // Just creating the game object should not throw any exceptions
    Game game = new Game();
    
    // Verify that all components are properly initialized
    assertNotNull(game);
  }

  /**
   * Tests the basic snake movement and growth functionality.
   * This verifies one small core rule.
   */
  @Test
  public void testSnakeMovementAndGrowth() {
    // Create a snake at a known position
    Snake snake = new Snake();
    
    // Verify initial state
    assertEquals(1, snake.getBody().size(), "Snake should start with one segment");
    assertEquals(new Point(10, 10), snake.getHead(), "Snake should start at initial position");
    
    // Move the snake right
    snake.setDirection(Snake.Direction.RIGHT);
    snake.move();
    
    // Verify the snake moved correctly
    assertEquals(1, snake.getBody().size(), "Snake size should remain the same after moving");
    assertEquals(new Point(11, 10), snake.getHead(), "Snake head should have moved right");
    
    // Grow the snake
    snake.grow();
    
    // Verify the snake grew correctly
    assertEquals(2, snake.getBody().size(), "Snake should have grown by one segment");
    assertEquals(new Point(11, 10), snake.getHead(), "Snake head should remain at the same position");
    
    // Move again to see the full effect
    snake.move();
    assertEquals(2, snake.getBody().size(), "Snake size should remain the same after moving");
    assertEquals(new Point(12, 10), snake.getHead(), "Snake head should have moved right again");
  }

  /**
   * Helper method to assert that an object is not null.
   * This avoids importing Asserts from JUnit 5 which might not be available.
   */
  private void assertNotNull(Object obj) {
    assertTrue(obj != null, "Object should not be null");
  }
}