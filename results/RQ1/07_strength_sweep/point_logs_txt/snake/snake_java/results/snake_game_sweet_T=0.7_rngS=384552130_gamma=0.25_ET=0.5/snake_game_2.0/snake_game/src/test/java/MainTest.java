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
   * This verifies that the core components are properly connected.
   */
  @Test
  public void testGameInstantiationAndStart() {
    // Create a new game instance - this should not throw any exceptions
    Game game = new Game();
    
    // Verify that the game components are properly initialized
    assertNotNull(game);
    assertNotNull(game.snake);
    assertNotNull(game.food);
    assertNotNull(game.map);
    assertNotNull(game.score);
  }

  /**
   * Tests one small core rule: snake movement direction change prevention.
   * Ensures that the snake cannot make 180-degree turns.
   */
  @Test
  public void testSnakeDirectionPrevents180Turn() {
    // Create a new snake instance
    Snake snake = new Snake();
    
    // Set initial direction to RIGHT
    snake.setDirection(Snake.Direction.RIGHT);
    
    // Try to set direction to LEFT (180-degree turn) - should be ignored
    snake.setDirection(Snake.Direction.LEFT);
    
    // Verify that the direction remains RIGHT
    assertEquals(Snake.Direction.RIGHT, snake.getDirection());
    
    // Try to set direction to UP - should be allowed
    snake.setDirection(Snake.Direction.UP);
    
    // Verify that the direction changed to UP
    assertEquals(Snake.Direction.UP, snake.getDirection());
    
    // Try to set direction to DOWN (180-degree turn from UP) - should be ignored
    snake.setDirection(Snake.Direction.DOWN);
    
    // Verify that the direction remains UP
    assertEquals(Snake.Direction.UP, snake.getDirection());
  }

  /**
   * Tests that the snake grows correctly when it eats food.
   */
  @Test
  public void testSnakeGrowth() {
    // Create a new snake instance
    Snake snake = new Snake();
    
    // Get initial size
    int initialSize = snake.getSegments().size();
    
    // Grow the snake
    snake.grow();
    
    // Verify that the snake grew by one segment
    assertEquals(initialSize + 1, snake.getSegments().size());
  }

  /**
   * Tests that the score updates correctly when food is consumed.
   */
  @Test
  public void testScoreUpdate() {
    // Create a new score instance
    Score score = new Score();
    
    // Get initial score
    int initialScore = score.getCurrentScore();
    
    // Update score (simulate eating food)
    score.update();
    
    // Verify that the score increased by the correct amount
    assertEquals(initialScore + 10, score.getCurrentScore());
  }

  /**
   * Tests that the map correctly detects collisions with boundaries.
   */
  @Test
  public void testMapBoundaryCollision() {
    // Create a new map instance
    Map map = new Map();
    
    // Create a snake and set its head position outside the map boundaries
    Snake snake = new Snake();
    Point headOutsideMap = new Point(-1, 10); // Outside left boundary
    
    // Replace snake head with out-of-bounds position for testing
    // Note: This is a workaround for direct access to snake internals for testing
    // In a real scenario, we'd need a way to modify the snake's head position directly
    // For this test, we'll rely on the existing checkCollision logic in Map class
    // which takes a snake parameter, so we'll create a simple test case
    assertTrue("A point outside the map should be considered out of bounds",
        !map.isInBounds(headOutsideMap));
  }

  /**
   * Helper method to check if an object is not null.
   * This avoids importing Assert.notNull which might not be available in all JUnit versions.
   */
  private void assertNotNull(Object obj) {
    assertTrue("Object should not be null", obj != null);
  }
}