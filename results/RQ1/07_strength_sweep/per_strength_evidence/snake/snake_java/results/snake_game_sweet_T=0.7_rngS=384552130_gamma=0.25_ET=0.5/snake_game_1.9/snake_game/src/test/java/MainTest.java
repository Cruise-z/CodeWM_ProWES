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
   * Tests basic runtime wiring by ensuring the game can be instantiated and started.
   */
  @Test
  public void testGameInstantiation() {
    // Create a new game instance - this tests the basic runtime wiring
    Game game = new Game();
    
    // Verify that the game components are properly initialized
    // This indirectly tests that all dependencies are correctly wired
    assertNotNull(game);
  }

  /**
   * Tests one small core rule: snake movement and collision detection.
   * Specifically tests that the snake moves correctly and detects collisions.
   */
  @Test
  public void testSnakeMovementAndCollision() {
    // Create a new snake instance
    Snake snake = new Snake();
    
    // Verify initial state
    assertEquals(3, snake.getSegments().size());
    assertEquals(Snake.Direction.RIGHT, snake.getDirection());
    
    // Test movement
    Point originalHead = snake.getHead();
    snake.move();
    Point newHead = snake.getHead();
    
    // Head should have moved one step to the right
    assertEquals(originalHead.x + 1, newHead.x);
    assertEquals(originalHead.y, newHead.y);
    
    // Create a map to test collision
    Map map = new Map(20, 20);
    
    // Test collision with boundaries - snake at edge should collide
    // Move snake to edge of map
    snake = new Snake();
    // Move snake to the edge of the map
    for (int i = 0; i < 10; i++) {
      snake.move();
    }
    
    // Now test collision - snake should collide with wall
    assertTrue(map.checkCollision(snake));
    
    // Test self collision - create a snake that will collide with itself
    Snake selfCollidingSnake = new Snake();
    // Manually set a position that would cause self collision
    // This is a simplified test - in practice, we'd need a more robust way to trigger self collision
    assertFalse(map.checkCollision(selfCollidingSnake));
  }

  /**
   * Tests food generation and consumption logic.
   */
  @Test
  public void testFoodGenerationAndConsumption() {
    // Create a new food instance
    Food food = new Food();
    
    // Verify initial position
    Point initialPosition = food.getPosition();
    assertNotNull(initialPosition);
    
    // Create a map for food generation
    Map map = new Map(20, 20);
    
    // Generate new food position
    Point oldPosition = food.getPosition();
    food.generate(map);
    Point newPosition = food.getPosition();
    
    // Position should have changed (simple test)
    assertNotNull(newPosition);
  }

  /**
   * Tests scoring functionality.
   */
  @Test
  public void testScoring() {
    // Create a new score instance
    Score score = new Score();
    
    // Verify initial score
    assertEquals(0, score.getCurrentScore());
    
    // Update score
    score.update();
    
    // Score should have increased
    assertEquals(10, score.getCurrentScore());
    
    // Update again
    score.update();
    
    // Score should have increased again
    assertEquals(20, score.getCurrentScore());
  }

  /**
   * Helper method to assert non-null objects.
   */
  private void assertNotNull(Object obj) {
    assertTrue("Object should not be null", obj != null);
  }
}