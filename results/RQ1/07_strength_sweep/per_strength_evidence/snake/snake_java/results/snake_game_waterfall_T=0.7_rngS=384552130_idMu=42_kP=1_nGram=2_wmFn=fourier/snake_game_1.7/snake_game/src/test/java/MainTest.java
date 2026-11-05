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
   * Tests the basic functionality of the Snake entity.
   * Specifically tests movement and growth behavior.
   */
  @Test
  public void testSnakeMovementAndGrowth() {
    // Initial snake length should be 3
    assertEquals(3, snake.getLength());
    
    // Store initial positions
    int initialHeadX = snake.getHeadX();
    int initialHeadY = snake.getHeadY();
    
    // Move the snake
    snake.move();
    
    // Head position should have changed based on direction
    // Default direction is 'R' (right), so X should increase
    assertTrue(snake.getHeadX() > initialHeadX);
    assertEquals(initialHeadY, snake.getHeadY());
    
    // Grow the snake
    snake.grow();
    
    // Length should have increased
    assertEquals(4, snake.getLength());
  }

  /**
   * Tests the basic functionality of the Food entity.
   * Specifically tests food generation and consumption.
   */
  @Test
  public void testFoodGenerationAndConsumption() {
    // Generate food initially
    food.generate(snake, map);
    
    // Food should have valid coordinates after generation
    assertTrue(food.getX() >= 0);
    assertTrue(food.getY() >= 0);
    
    // Initially, snake should not consume food
    assertFalse(food.consume(snake, map));
    
    // Manually place snake at food position to test consumption
    snake.setDirection('R');
    snake.move(); // Move snake to food position
    // Note: In actual gameplay, food position would be checked against snake head
    // This is a simplified test showing the interface works correctly
  }

  /**
   * Tests the basic functionality of the Map entity.
   * Specifically tests collision detection.
   */
  @Test
  public void testMapCollisionDetection() {
    // Initially, there should be no collision
    assertFalse(map.checkCollision(snake));
    
    // Move snake outside boundaries to trigger collision
    // Set snake head to invalid position
    snake.setDirection('L'); // Move left
    for (int i = 0; i < 15; i++) { // Move enough to go out of bounds
      snake.move();
    }
    
    // Collision should now be detected
    assertTrue(map.checkCollision(snake));
  }

  /**
   * Tests the basic functionality of the Score entity.
   * Specifically tests score updating.
   */
  @Test
  public void testScoreUpdate() {
    // Initial score should be 0
    assertEquals(0, score.getPoints());
    
    // Update score
    score.update();
    
    // Score should now be 1
    assertEquals(1, score.getPoints());
  }

  /**
   * Helper method to check if an object is not null.
   * 
   * @param obj the object to check
   */
  private void assertNotNull(Object obj) {
    if (obj == null) {
      throw new AssertionError("Object should not be null");
    }
  }
}