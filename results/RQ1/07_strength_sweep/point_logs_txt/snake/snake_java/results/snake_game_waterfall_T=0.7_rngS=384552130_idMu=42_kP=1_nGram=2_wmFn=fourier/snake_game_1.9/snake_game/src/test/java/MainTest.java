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

import org.junit.Before;
import org.junit.Test;

import static org.junit.Assert.*;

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
   * Sets up test fixtures before each test method.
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
   * Tests that the main game can be instantiated without throwing exceptions.
   */
  @Test
  public void testGameInstantiation() {
    assertNotNull("Game should be instantiated successfully", game);
  }

  /**
   * Tests that the snake is properly initialized with correct default values.
   */
  @Test
  public void testSnakeInitialization() {
    assertEquals("Snake should start with length 3", 3, snake.getLength());
    assertEquals("Snake should start moving right", 'R', snake.getDirection());
  }

  /**
   * Tests that the food is generated at a valid position.
   */
  @Test
  public void testFoodGeneration() {
    // Generate food for the test
    food.generate(snake, map);
    
    // Food should have valid coordinates within the map
    assertTrue("Food x coordinate should be non-negative", food.getX() >= 0);
    assertTrue("Food y coordinate should be non-negative", food.getY() >= 0);
    assertTrue("Food x coordinate should be within board width", food.getX() < 600);
    assertTrue("Food y coordinate should be within board height", food.getY() < 600);
  }

  /**
   * Tests that the map correctly detects collisions with boundaries.
   */
  @Test
  public void testBoundaryCollisionDetection() {
    // Create a snake positioned at the boundary
    Snake boundarySnake = new Snake();
    // Move snake head to the left boundary
    boundarySnake.setDirection('L');
    boundarySnake.move(); // This should put snake head at x = 0
    
    // Check if collision is detected
    assertTrue("Should detect collision with left boundary", map.checkCollision(boundarySnake));
  }

  /**
   * Tests that the score updates correctly when food is consumed.
   */
  @Test
  public void testScoreUpdate() {
    assertEquals("Initial score should be 0", 0, score.getValue());
    
    score.update();
    assertEquals("Score should increment after update", 1, score.getValue());
    
    score.update();
    assertEquals("Score should increment again", 2, score.getValue());
  }
}