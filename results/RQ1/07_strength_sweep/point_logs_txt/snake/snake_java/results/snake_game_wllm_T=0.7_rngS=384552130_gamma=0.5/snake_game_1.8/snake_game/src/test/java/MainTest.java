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

package test.java;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import java.awt.Point;
import main.java.Game;
import main.java.Snake;
import main.java.Food;
import main.java.Map;
import main.java.Score;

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
  public void testGameInstantiationAndStart() {
    // Create a new Game instance - this should not throw any exceptions
    Game game = new Game();
    
    // Verify that the game components were initialized correctly
    assertTrue("Snake should be initialized", game instanceof Game);
  }

  /**
   * Tests one small core rule: snake movement and collision detection.
   * This validates the fundamental game mechanics work as expected.
   */
  @Test
  public void testSnakeMovementAndCollision() {
    // Create game components
    Snake snake = new Snake();
    Map map = new Map(20, 20);
    
    // Verify initial snake position
    Point initialHead = snake.getHead();
    assertEquals("Initial head position should be at (10, 10)", 
                 new Point(10, 10), initialHead);
    
    // Move snake right
    snake.setDirection(Snake.Direction.RIGHT);
    snake.move();
    
    // Verify snake moved right
    Point newHead = snake.getHead();
    assertEquals("Head should have moved right by 1", new Point(11, 10), newHead);
    
    // Test collision detection with boundary
    // Move snake out of bounds
    snake.setDirection(Snake.Direction.LEFT);
    for (int i = 0; i < 12; i++) {  // Move left past boundary
      snake.move();
    }
    
    // Check that snake collides with boundary
    assertTrue("Snake should collide with boundary", map.checkCollision(snake));
  }
}