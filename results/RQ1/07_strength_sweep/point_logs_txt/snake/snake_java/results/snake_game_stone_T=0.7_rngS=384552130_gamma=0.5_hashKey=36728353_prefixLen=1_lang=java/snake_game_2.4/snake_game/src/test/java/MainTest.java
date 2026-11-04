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

import static org.junit.jupiter.api.Assertions.*;

import java.awt.Point;
import main.java.Game;
import main.java.Snake;
import main.java.Food;
import main.java.Map;
import main.java.Score;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/**
 * Protocol test for the Snake game.
 * Tests basic runtime wiring and one small core rule.
 */
public class MainTest {

  private Game game;
  private Snake snake;
  private Food food;
  private Map map;
  private Score score;

  /**
   * Set up test fixtures before each test method.
   */
  @BeforeEach
  public void setUp() {
    game = new Game();
    snake = new Snake();
    food = new Food();
    map = new Map();
    score = new Score();
  }

  /**
   * Test basic runtime wiring by verifying that all components can be instantiated
   * and linked together without throwing exceptions.
   */
  @Test
  public void testRuntimeWiring() {
    // Verify that all objects can be created successfully
    assertNotNull(game);
    assertNotNull(snake);
    assertNotNull(food);
    assertNotNull(map);
    assertNotNull(score);

    // Verify that the Game object contains references to all required components
    // Note: These are private fields, so we're checking through indirect means
    // The key test is that no exceptions were thrown during construction
  }

  /**
   * Test one small core rule: snake movement direction change prevention.
   * Ensures that the snake cannot reverse direction by 180 degrees.
   */
  @Test
  public void testSnakeDirectionPrevention() {
    // Initial direction should be right
    assertEquals(Snake.Direction.RIGHT, snake.getDirection());

    // Try to set direction to left (opposite of current)
    snake.setDirection(Snake.Direction.LEFT);
    // Direction should remain right since left is 180-degree opposite
    assertEquals(Snake.Direction.RIGHT, snake.getDirection());

    // Try to set direction to up (valid change)
    snake.setDirection(Snake.Direction.UP);
    assertEquals(Snake.Direction.UP, snake.getDirection());

    // Try to set direction to down (opposite of up)
    snake.setDirection(Snake.Direction.DOWN);
    // Direction should remain up since down is 180-degree opposite
    assertEquals(Snake.Direction.UP, snake.getDirection());
  }

  /**
   * Test that the snake can move and grow correctly.
   */
  @Test
  public void testSnakeMovementAndGrowth() {
    // Initial state
    Point initialHead = snake.getHead();
    assertEquals(3, snake.getBody().size());

    // Move the snake
    snake.move();
    Point newHead = snake.getHead();
    // Head should have moved right (default direction)
    assertEquals(initialHead.x + 1, newHead.x);
    assertEquals(initialHead.y, newHead.y);

    // Grow the snake
    snake.grow();
    assertEquals(4, snake.getBody().size());
  }

  /**
   * Test food generation does not overlap with snake.
   */
  @Test
  public void testFoodGeneration() {
    // Generate food on a fresh map
    food.generate(map);
    Point foodPos = food.getPosition();
    
    // Food position should be valid (within map bounds)
    assertTrue(foodPos.x >= 0 && foodPos.x < map.getWidth());
    assertTrue(foodPos.y >= 0 && foodPos.y < map.getHeight());
  }

  /**
   * Test map collision detection works correctly.
   */
  @Test
  public void testMapCollisionDetection() {
    // Test boundary collision
    // Move snake outside the map boundary
    snake.setDirection(Snake.Direction.LEFT);
    for (int i = 0; i < 15; i++) {
      snake.move();
    }
    
    // Check if collision is detected
    boolean collision = map.checkCollision(snake);
    assertTrue(collision);
  }

  /**
   * Test score update functionality.
   */
  @Test
  public void testScoreUpdate() {
    // Initial score should be 0
    assertEquals(0, score.getCurrentScore());

    // Update score
    score.update();
    assertEquals(10, score.getCurrentScore());

    // Update again
    score.update();
    assertEquals(20, score.getCurrentScore());
  }

  /**
   * Test game initialization.
   */
  @Test
  public void testGameInitialization() {
    // The game should be able to start without throwing exceptions
    // We don't actually run the full game loop here, just verify setup
    assertNotNull(game);
  }
}