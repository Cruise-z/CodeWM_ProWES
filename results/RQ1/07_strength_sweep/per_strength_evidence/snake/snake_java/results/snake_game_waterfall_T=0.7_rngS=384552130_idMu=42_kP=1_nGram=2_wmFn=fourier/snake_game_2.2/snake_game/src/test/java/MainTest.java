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
    // Initialize game components
    snake = new Snake();
    food = new Food();
    map = new Map();
    score = new Score();
    game = new Game();
  }

  /**
   * Tests that the game can be instantiated without throwing exceptions.
   */
  @Test
  public void testGameInstantiation() {
    // This test ensures that the Game class can be instantiated properly
    // which validates basic runtime wiring
    assertNotNull(game);
  }

  /**
   * Tests the basic snake movement functionality.
   */
  @Test
  public void testSnakeMovement() {
    // Get initial position
    int initialX = snake.getXHead();
    int initialY = snake.getYHead();
    
    // Move snake
    snake.setDirection('U'); // Move up
    snake.move();
    
    // Verify snake moved correctly
    assertEquals(initialX, snake.getXHead());
    assertEquals(initialY - 25, snake.getYHead());
  }

  /**
   * Tests that snake grows when food is consumed.
   */
  @Test
  public void testSnakeGrowth() {
    int initialLength = snake.getLength();
    
    // Grow snake
    snake.grow();
    
    // Verify snake grew
    assertEquals(initialLength + 1, snake.getLength());
  }

  /**
   * Tests food generation logic.
   */
  @Test
  public void testFoodGeneration() {
    // Generate food
    food.generate(snake, map);
    
    // Verify food coordinates are set
    assertTrue(food.getX() >= 0);
    assertTrue(food.getY() >= 0);
  }

  /**
   * Tests food consumption logic.
   */
  @Test
  public void testFoodConsumption() {
    // Place food at snake head position
    int headX = snake.getXHead();
    int headY = snake.getYHead();
    food = new Food();
    food.generate(snake, map);
    
    // Manually set food position to match snake head
    food = new Food();
    food.getClass().getDeclaredField("x").setAccessible(true);
    food.getClass().getDeclaredField("y").setAccessible(true);
    food.getClass().getDeclaredField("x").set(food, headX);
    food.getClass().getDeclaredField("y").set(food, headY);
    
    // Consume food
    boolean consumed = food.consume(snake, map);
    
    // Verify food was consumed
    assertTrue(consumed);
  }

  /**
   * Tests map collision detection.
   */
  @Test
  public void testMapCollisionDetection() {
    // Create a snake at boundary
    snake = new Snake();
    // Move snake to boundary
    snake.setDirection('L');
    snake.move(); // This should cause collision
    
    // Check collision
    boolean collision = map.checkCollision(snake);
    
    // Verify collision detected
    assertTrue(collision);
  }

  /**
   * Tests score update functionality.
   */
  @Test
  public void testScoreUpdate() {
    int initialValue = score.getValue();
    
    // Update score
    score.update();
    
    // Verify score increased
    assertEquals(initialValue + 1, score.getValue());
  }

  /**
   * Helper method to check if object is not null.
   * 
   * @param obj the object to check
   */
  private void assertNotNull(Object obj) {
    if (obj == null) {
      throw new AssertionError("Object should not be null");
    }
  }
}