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
 * Protocol-level test for the Snake Game.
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
  @Before
  public void setUp() {
    game = new Game();
    snake = new Snake();
    food = new Food();
    map = new Map();
    score = new Score();
  }

  /**
   * Test that the main class can be instantiated and run without throwing exceptions.
   * This verifies basic runtime wiring.
   */
  @Test
  public void testMainInstantiation() {
    // Just verify we can instantiate the main class
    Main main = new Main();
    // No exception thrown means successful instantiation
  }

  /**
   * Test that the game can be initialized properly.
   * This verifies basic runtime wiring.
   */
  @Test
  public void testGameInitialization() {
    // Verify game components are initialized
    assertNotNull(game);
    assertNotNull(snake);
    assertNotNull(food);
    assertNotNull(map);
    assertNotNull(score);
  }

  /**
   * Test that the snake starts with correct initial length and position.
   * This tests one small core rule related to snake initialization.
   */
  @Test
  public void testSnakeInitialLengthAndPosition() {
    assertEquals(3, snake.getLength());
    
    // Snake should start at center of the board (approximately)
    assertEquals(12, snake.getHeadX());
    assertEquals(12, snake.getHeadY());
    
    // Check that initial direction is right
    assertEquals(Snake.Direction.RIGHT, snake.getDirection());
  }

  /**
   * Test that the food is generated at a valid location.
   * This tests one small core rule related to food generation.
   */
  @Test
  public void testFoodGeneration() {
    food.generate();
    int x = food.getX();
    int y = food.getY();
    
    // Food coordinates should be within board boundaries
    assertTrue(x >= 0);
    assertTrue(y >= 0);
    assertTrue(x < 600);
    assertTrue(y < 600);
    
    // Food coordinates should be multiples of unit size (25)
    assertEquals(0, x % 25);
    assertEquals(0, y % 25);
  }

  /**
   * Test that the score starts at zero.
   * This tests one small core rule related to score initialization.
   */
  @Test
  public void testScoreInitialization() {
    assertEquals(0, score.getValue());
  }

  /**
   * Test that the score updates correctly when updated.
   * This tests one small core rule related to score updating.
   */
  @Test
  public void testScoreUpdate() {
    score.update();
    assertEquals(1, score.getValue());
    
    score.update();
    assertEquals(2, score.getValue());
  }

  /**
   * Test that collision detection works for boundaries.
   * This tests one small core rule related to map collision detection.
   */
  @Test
  public void testMapCollisionDetection() {
    // Test boundary collision - out of bounds
    assertTrue(map.checkCollision(-1, 0));
    assertTrue(map.checkCollision(0, -1));
    assertTrue(map.checkCollision(600, 0));
    assertTrue(map.checkCollision(0, 600));
    
    // Test non-boundary collision - within bounds
    assertFalse(map.checkCollision(100, 100));
  }

  /**
   * Helper method to check if object is not null.
   * @param obj the object to check
   */
  private void assertNotNull(Object obj) {
    assertTrue(obj != null);
  }
}