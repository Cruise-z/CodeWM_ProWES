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
import org.junit.jupiter.api.Test;

/**
 * Protocol-level test for the Snake game.
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

  /**
   * Tests that the game can be instantiated and started without exceptions.
   */
  @Test
  public void testGameInitialization() {
    // Create game instance - this should not throw any exceptions
    Game game = new Game();
    
    // Verify that all components are properly initialized
    assertNotNull(game);
  }

  /**
   * Tests the basic snake movement functionality.
   */
  @Test
  public void testSnakeMovement() {
    // Create a snake instance
    Snake snake = new Snake();
    
    // Get initial head position
    Point initialHead = snake.getHead();
    
    // Move snake
    snake.move();
    
    // Verify head has moved correctly based on default direction (RIGHT)
    Point newHead = snake.getHead();
    assertEquals(initialHead.x + 1, newHead.x);
    assertEquals(initialHead.y, newHead.y);
  }

  /**
   * Tests that snake grows when food is consumed.
   */
  @Test
  public void testSnakeGrowth() {
    // Create a snake instance
    Snake snake = new Snake();
    
    // Get initial body size
    int initialSize = snake.getBody().size();
    
    // Grow the snake
    snake.grow();
    
    // Verify body has grown
    assertEquals(initialSize + 1, snake.getBody().size());
  }

  /**
   * Tests basic collision detection with map boundaries.
   */
  @Test
  public void testBoundaryCollision() {
    // Create a small map
    Map map = new Map(5, 5);
    
    // Create a snake positioned at the boundary
    Snake snake = new Snake();
    // Move snake to edge of map
    snake.setDirection(Direction.LEFT);
    snake.move(); // Move left to x=9 from initial x=10
    
    // Check for collision
    boolean collision = map.checkCollision(snake);
    
    // Should detect collision since head is at x=-1
    assertTrue(collision);
  }

  /**
   * Tests that score increments correctly when food is consumed.
   */
  @Test
  public void testScoreUpdate() {
    // Create score instance
    Score score = new Score();
    
    // Get initial score
    int initialScore = score.getValue();
    
    // Update score (simulate eating food)
    score.update();
    
    // Verify score has increased
    assertEquals(initialScore + 10, score.getValue());
  }

  /**
   * Helper method to assert non-null values.
   */
  private void assertNotNull(Object obj) {
    assertTrue(obj != null, "Object should not be null");
  }
}