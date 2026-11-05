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
   * Tests that the main class can be instantiated and the game can be started without exceptions.
   */
  @Test
  public void testGameInitialization() {
    // Verify that we can create a Game instance without exceptions
    assertDoesNotThrow(() -> {
      Game game = new Game();
      assertNotNull(game);
    });
  }

  /**
   * Tests that the snake movement logic works correctly for a simple move.
   */
  @Test
  public void testSnakeMovement() {
    // Create a snake instance
    Snake snake = new Snake();
    
    // Get initial head position
    var initialHead = snake.getHead();
    
    // Move the snake
    snake.move();
    
    // Check that the head has moved correctly based on direction
    var newHead = snake.getHead();
    
    // Since initial direction is RIGHT, head should have moved right by UNIT_SIZE
    assertEquals(initialHead.x + 25, newHead.x);
    assertEquals(initialHead.y, newHead.y);
  }

  /**
   * Tests that the snake grows when instructed to.
   */
  @Test
  public void testSnakeGrowth() {
    // Create a snake instance
    Snake snake = new Snake();
    
    // Store initial body size
    int initialSize = snake.getBody().size();
    
    // Grow the snake
    snake.grow();
    
    // Check that the snake has grown by one segment
    assertEquals(initialSize + 1, snake.getBody().size());
  }

  /**
   * Tests that food generation produces valid positions.
   */
  @Test
  public void testFoodGeneration() {
    // Create a snake and food instance
    Snake snake = new Snake();
    Food food = new Food(java.util.UUID.randomUUID().hashCode() > 0 ? 
        new java.util.Random() : new java.util.Random(1));
    
    // Generate food position
    Map map = new Map(600, 600, 25);
    food.generate(snake.getBody(), map);
    
    // Check that food position is valid (within map boundaries)
    var position = food.getPosition();
    assertTrue(position.x >= 0 && position.x < 600);
    assertTrue(position.y >= 0 && position.y < 600);
  }

  /**
   * Tests that score increases correctly.
   */
  @Test
  public void testScoreIncrease() {
    // Create a score instance
    Score score = new Score();
    
    // Get initial score
    int initialScore = score.getValue();
    
    // Increase the score
    score.increase();
    
    // Check that score has increased
    assertEquals(initialScore + 1, score.getValue());
  }

  /**
   * Tests that collision detection works for boundary conditions.
   */
  @Test
  public void testCollisionDetection() {
    // Create a map
    Map map = new Map(600, 600, 25);
    
    // Test collision with boundary
    assertTrue(map.checkCollision(new java.awt.Point(-1, 0)));
    assertTrue(map.checkCollision(new java.awt.Point(600, 0)));
    assertTrue(map.checkCollision(new java.awt.Point(0, -1)));
    assertTrue(map.checkCollision(new java.awt.Point(0, 600)));
    
    // Test no collision with valid position
    assertFalse(map.checkCollision(new java.awt.Point(100, 100)));
  }
}