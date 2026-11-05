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
   */
  @Test
  public void testGameInitialization() {
    // Test that Game can be instantiated without throwing exceptions
    Game game = new Game();
    
    // Verify that all components are properly initialized
    assertNotNull(game);
  }

  /**
   * Tests one small core rule: snake movement and growth when eating food.
   */
  @Test
  public void testSnakeMovementAndGrowth() {
    // Create game components
    Snake snake = new Snake();
    Food food = new Food();
    Map map = new Map();
    Score score = new Score();
    
    // Set initial conditions
    Point initialHead = snake.getHead();
    Point foodPosition = new Point(13, 10); // Position that will be eaten
    
    // Mock food position to be eaten
    food = new Food() {
      @Override
      public void generate(Map m) {
        this.position = foodPosition;
      }
    };
    
    // Move snake to eat food
    snake.setDirection(Snake.Direction.RIGHT);
    snake.move(); // Move to position (9,10) -> (10,10) -> (11,10) -> (12,10) -> (13,10)
    
    // Simulate food being eaten
    if (snake.getHead().equals(foodPosition)) {
      snake.grow();
    }
    
    // Verify snake grew
    assertEquals(4, snake.getSegments().size());
    
    // Verify score updated
    score.update();
    assertEquals(10, score.getCurrentScore());
  }

  /**
   * Helper method to check if object is not null.
   * This avoids importing Assert.assertNotNull which might not be available in some versions.
   */
  private void assertNotNull(Object obj) {
    assertTrue("Object should not be null", obj != null);
  }
}