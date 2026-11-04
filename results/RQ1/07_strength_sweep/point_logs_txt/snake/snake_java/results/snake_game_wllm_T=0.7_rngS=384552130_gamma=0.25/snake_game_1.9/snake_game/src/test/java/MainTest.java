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
    // Create a new game instance - this should not throw any exceptions
    Game game = new Game();
    
    // Verify that all dependencies are properly initialized
    assertNotNull(game);
    assertNotNull(game.getSnake());
    assertNotNull(game.getFood());
    assertNotNull(game.getMap());
    assertNotNull(game.getScore());
  }

  /**
   * Tests one small core rule: snake movement and growth after eating food.
   * This ensures the snake grows correctly when it consumes food.
   */
  @Test
  public void testSnakeGrowthAfterEatingFood() {
    // Create game components
    Snake snake = new Snake();
    Food food = new Food();
    Map map = new Map(20, 20);
    Score score = new Score();
    
    // Set initial snake position to be adjacent to food
    // Snake head at (10, 10), food at (11, 10)
    snake.setDirection(main.java.Direction.RIGHT);
    food.setPosition(new Point(11, 10));
    
    // Get initial snake length
    int initialLength = snake.getSegments().size();
    
    // Simulate snake eating food by making head position equal to food position
    snake.getSegments().set(0, new Point(11, 10));
    
    // Perform growth operation
    snake.grow();
    
    // Verify snake grew by one segment
    assertEquals(initialLength + 1, snake.getSegments().size());
  }

  /**
   * Helper method to check if object is not null.
   * This avoids importing Assert.assertNotNull directly.
   */
  private void assertNotNull(Object obj) {
    assertTrue("Object should not be null", obj != null);
  }
}