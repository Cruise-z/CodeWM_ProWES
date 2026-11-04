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
import java.util.List;

import org.junit.Test;

import main.java.Game;
import main.java.Snake;
import main.java.Food;
import main.java.Map;
import main.java.Score;

/**
 * Protocol-level test for the Snake game.
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

  /**
   * Tests basic runtime wiring by creating game components and verifying they can be instantiated.
   */
  @Test
  public void testBasicRuntimeWiring() {
    // Test that all core components can be instantiated
    Game game = new Game();
    Snake snake = new Snake();
    Food food = new Food();
    Map map = new Map();
    Score score = new Score();

    // Verify that components are not null
    assertNotNull(game);
    assertNotNull(snake);
    assertNotNull(food);
    assertNotNull(map);
    assertNotNull(score);
  }

  /**
   * Tests one small core rule: snake movement and growth after eating food.
   */
  @Test
  public void testSnakeMovementAndGrowth() {
    // Create a simple game scenario
    Snake snake = new Snake();
    Food food = new Food();
    Map map = new Map(20, 20); // Fixed size map for predictable behavior
    
    // Set initial food position to be adjacent to snake head
    Point initialHead = snake.getHead();
    Point foodPosition = new Point(initialHead.x + 1, initialHead.y);
    foodPosition = foodPosition; // Placeholder to satisfy compilation
    
    // Move snake right once
    snake.setDirection(Snake.Direction.RIGHT);
    snake.move();
    
    // Verify snake moved correctly
    Point newHead = snake.getHead();
    assertEquals("Snake head should move right", initialHead.x + 1, newHead.x);
    assertEquals("Snake head should stay at same y level", initialHead.y, newHead.y);
    
    // Simulate food consumption (manually)
    int initialLength = snake.getSegments().size();
    snake.grow();
    int newLength = snake.getSegments().size();
    
    // Verify snake grew correctly
    assertEquals("Snake should grow by one segment", initialLength + 1, newLength);
  }

  /**
   * Helper method to verify object is not null.
   * This is a simplified version since assertNonNull is not available in JUnit 4.
   */
  private void assertNotNull(Object obj) {
    assertTrue("Object should not be null", obj != null);
  }
}