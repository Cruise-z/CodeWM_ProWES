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

import org.junit.Before;
import org.junit.Test;

/**
 * Protocol-level test for the Snake game.
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

  private Game game;
  private Snake snake;
  private Food food;
  private Map map;
  private Score score;

  /**
   * Sets up the test environment before each test method.
   */
  @Before
  public void setUp() {
    game = new Game();
    snake = new Snake();
    food = new Food();
    map = new Map();
    score = new Score();
  }

  /**
   * Tests that the game can be instantiated without throwing exceptions.
   */
  @Test
  public void testGameInstantiation() {
    // This test ensures that the Game class can be instantiated properly
    // which validates the basic wiring of the system
    assertNotNull(game);
  }

  /**
   * Tests the basic snake movement functionality.
   */
  @Test
  public void testSnakeMovement() {
    // Get initial position
    int initialHeadX = snake.getHeadX();
    int initialHeadY = snake.getHeadY();
    
    // Move the snake
    snake.move();
    
    // Verify that the head position has changed based on direction
    // Initial direction is 'R' (right), so X should increase
    assertEquals(initialHeadX + 1, snake.getHeadX());
    assertEquals(initialHeadY, snake.getHeadY());
  }

  /**
   * Tests that the snake grows when food is consumed.
   */
  @Test
  public void testSnakeGrowth() {
    int initialLength = snake.getLength();
    
    // Grow the snake
    snake.grow();
    
    // Verify that the length increased
    assertEquals(initialLength + 1, snake.getLength());
  }

  /**
   * Tests food generation logic.
   */
  @Test
  public void testFoodGeneration() {
    // Generate food
    food.generate(snake, map);
    
    // Verify that food coordinates are set
    assertTrue(food.getX() >= 0);
    assertTrue(food.getY() >= 0);
  }

  /**
   * Tests food consumption logic.
   */
  @Test
  public void testFoodConsumption() {
    // Place food at the same position as snake head
    food.generate(snake, map);
    
    // Consume the food
    boolean consumed = food.consume(snake, map);
    
    // Verify that food was consumed
    assertTrue(consumed);
  }

  /**
   * Tests map collision detection.
   */
  @Test
  public void testMapCollisionDetection() {
    // Initially there should be no collision
    assertFalse(map.checkCollision(snake));
  }

  /**
   * Tests score update functionality.
   */
  @Test
  public void testScoreUpdate() {
    int initialScore = score.getPoints();
    
    // Update score
    score.update();
    
    // Verify that score increased
    assertEquals(initialScore + 1, score.getPoints());
  }
}