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

import main.java.Game;
import main.java.Snake;
import main.java.Food;
import main.java.Map;
import main.java.Score;
import main.java.Direction;
import main.java.Point;

import org.junit.Test;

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

    // Verify components are not null
    assertNotNull(game);
    assertNotNull(snake);
    assertNotNull(food);
    assertNotNull(map);
    assertNotNull(score);
  }

  /**
   * Tests one small core rule: snake movement and collision detection.
   */
  @Test
  public void testSnakeMovementAndCollision() {
    // Create a simple game scenario
    Game game = new Game();
    Snake snake = new Snake();
    Map map = new Map();
    
    // Test initial snake position
    Point initialHead = snake.getHead();
    assertEquals(10, initialHead.x);
    assertEquals(10, initialHead.y);
    
    // Test snake movement
    snake.setDirection(Direction.UP);
    snake.move();
    Point newHead = snake.getHead();
    assertEquals(10, newHead.x);
    assertEquals(9, newHead.y);
    
    // Test collision detection with boundaries
    // Move snake outside boundaries
    snake.setDirection(Direction.LEFT);
    for (int i = 0; i < 15; i++) {
      snake.move();
    }
    
    // Check that snake is now at left boundary
    Point leftBoundaryHead = snake.getHead();
    assertEquals(0, leftBoundaryHead.x);
    
    // Test self collision (simple case)
    Snake selfCollisionSnake = new Snake();
    // Manually create a self-collision situation
    // Move snake to create a self-intersection
    selfCollisionSnake.setDirection(Direction.UP);
    selfCollisionSnake.move();
    selfCollisionSnake.setDirection(Direction.RIGHT);
    selfCollisionSnake.move();
    selfCollisionSnake.setDirection(Direction.DOWN);
    selfCollisionSnake.move();
    selfCollisionSnake.setDirection(Direction.LEFT);
    selfCollisionSnake.move();
    
    // Now snake should have self collision
    assertTrue(selfCollisionSnake.checkSelfCollision());
  }

  /**
   * Tests food generation and consumption.
   */
  @Test
  public void testFoodGenerationAndConsumption() {
    Map map = new Map();
    Food food = new Food();
    
    // Generate food
    food.generate(map);
    Point foodPosition = food.getPosition();
    
    // Verify food position is within map bounds
    assertTrue(foodPosition.x >= 0 && foodPosition.x < map.getWidth());
    assertTrue(foodPosition.y >= 0 && foodPosition.y < map.getHeight());
    
    // Test food consumption (placeholder)
    food.consume();
    // No assertion needed as consume currently does nothing
  }

  /**
   * Tests scoring functionality.
   */
  @Test
  public void testScoring() {
    Score score = new Score();
    
    // Initial score should be 0
    assertEquals(0, score.getValue());
    
    // Update score
    score.update();
    assertEquals(1, score.getValue());
    
    score.update();
    assertEquals(2, score.getValue());
  }

  /**
   * Helper method to assert non-null objects.
   * This is a simplified version of JUnit's assertNotNull for demonstration.
   */
  private void assertNotNull(Object obj) {
    assertTrue("Object should not be null", obj != null);
  }
}