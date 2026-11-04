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

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Protocol-level test for the Snake game.
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

  /**
   * Test that the game can be instantiated and started without exceptions.
   */
  @Test
  public void testGameInstantiationAndStart() {
    // This test ensures that the basic runtime wiring works
    assertDoesNotThrow(() -> {
      Game game = new Game();
      // We cannot directly call start() here since it involves GUI components,
      // but we can verify the object is properly constructed
      assertNotNull(game);
    });
  }

  /**
   * Test the basic snake movement functionality.
   * This verifies one small core rule: snake moves in the correct direction.
   */
  @Test
  public void testSnakeMovement() {
    Snake snake = new Snake();
    
    // Verify initial state
    assertEquals(3, snake.getBody().size());
    assertEquals(Game.Direction.RIGHT, snake.getDirection());
    
    // Test moving up
    snake.setDirection(Game.Direction.UP);
    Point initialHead = snake.getHead();
    snake.move();
    Point newHead = snake.getHead();
    
    // Head should have moved up (y coordinate decreased)
    assertEquals(initialHead.x, newHead.x);
    assertEquals(initialHead.y - 1, newHead.y);
    
    // Test moving left
    snake.setDirection(Game.Direction.LEFT);
    initialHead = snake.getHead();
    snake.move();
    newHead = snake.getHead();
    
    // Head should have moved left (x coordinate decreased)
    assertEquals(initialHead.x - 1, newHead.x);
    assertEquals(initialHead.y, newHead.y);
  }

  /**
   * Test food generation does not overlap with snake or walls.
   */
  @Test
  public void testFoodGeneration() {
    Snake snake = new Snake();
    Map map = new Map();
    Food food = new Food();
    
    // Generate food and verify it's within bounds and not on snake
    food.generate(snake, map);
    Point foodPos = food.getPosition();
    
    // Food should be within map bounds
    assertTrue(map.isWithinBounds(foodPos));
    
    // Food should not be on snake body
    assertFalse(snake.getBody().contains(foodPos));
  }

  /**
   * Test collision detection works correctly.
   */
  @Test
  public void testCollisionDetection() {
    Snake snake = new Snake();
    Map map = new Map();
    
    // Test boundary collision - move head beyond left boundary
    snake.setDirection(Game.Direction.LEFT);
    // Manually set head to boundary position
    snake.getBody().set(0, new java.awt.Point(-1, 5));
    
    assertTrue(map.checkCollision(snake));
  }

  /**
   * Test score updates correctly when food is consumed.
   */
  @Test
  public void testScoreUpdate() {
    Score score = new Score();
    
    // Initial score should be 0
    assertEquals(0, score.getValue());
    
    // After updating score
    score.update();
    assertEquals(1, score.getValue());
    
    // After resetting score
    score.reset();
    assertEquals(0, score.getValue());
  }
}