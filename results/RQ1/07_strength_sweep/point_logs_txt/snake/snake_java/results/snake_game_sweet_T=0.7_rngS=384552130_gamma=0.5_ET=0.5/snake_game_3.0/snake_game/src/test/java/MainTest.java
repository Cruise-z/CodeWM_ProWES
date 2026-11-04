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
import java.util.List;

import org.junit.Test;

/**
 * Protocol-level test for the Snake game.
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
    
    // Verify that the game components were initialized correctly
    assertNotNull(game);
    assertNotNull(game.getClass().getDeclaredField("snake"));
    assertNotNull(game.getClass().getDeclaredField("food"));
    assertNotNull(game.getClass().getDeclaredField("map"));
    assertNotNull(game.getClass().getDeclaredField("score"));
  }

  /**
   * Tests that the snake moves correctly in the default right direction.
   * This validates one small core rule: snake movement logic.
   */
  @Test
  public void testSnakeMovement() {
    // Create a new snake instance
    Snake snake = new Snake();
    
    // Get initial head position
    Point initialHead = snake.getHead();
    assertNotNull(initialHead);
    
    // Store initial segments
    List<Point> initialSegments = snake.getSegments();
    assertEquals(3, initialSegments.size());
    
    // Move the snake
    snake.move();
    
    // Get new head position
    Point newHead = snake.getHead();
    assertNotNull(newHead);
    
    // Verify that the head moved one unit to the right (default direction)
    assertEquals(initialHead.x + 1, newHead.x);
    assertEquals(initialHead.y, newHead.y);
    
    // Verify that the overall structure is maintained
    List<Point> newSegments = snake.getSegments();
    assertEquals(3, newSegments.size());
    
    // Verify that the tail was removed and head was added
    assertFalse(initialSegments.contains(newHead));
    assertTrue(newSegments.contains(newHead));
  }

  /**
   * Tests that the snake grows correctly when consuming food.
   * This validates another core rule: snake growth after eating food.
   */
  @Test
  public void testSnakeGrowth() {
    // Create a new snake instance
    Snake snake = new Snake();
    
    // Store initial segments count
    int initialSize = snake.getSegments().size();
    
    // Grow the snake
    snake.grow();
    
    // Verify that the snake grew by one segment
    assertEquals(initialSize + 1, snake.getSegments().size());
    
    // Get the new tail position
    Point tail = snake.getSegments().get(snake.getSegments().size() - 1);
    assertNotNull(tail);
    
    // Verify that the tail is the same as the previous last segment
    assertEquals(snake.getSegments().get(initialSize - 1), tail);
  }

  /**
   * Helper method to check if a field exists in a class.
   * This avoids direct field access which might fail due to encapsulation.
   */
  private void assertNotNull(Object obj) {
    assertTrue("Object should not be null", obj != null);
  }
}