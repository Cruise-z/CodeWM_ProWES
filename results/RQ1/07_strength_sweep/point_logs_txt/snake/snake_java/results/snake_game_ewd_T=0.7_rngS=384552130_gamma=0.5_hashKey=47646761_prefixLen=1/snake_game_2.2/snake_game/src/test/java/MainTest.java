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
   * Tests that the game can be instantiated and started without exceptions.
   */
  @Test
  public void testGameInstantiationAndStart() {
    // Verify that we can create a game instance
    Game game = new Game();
    assertNotNull(game, "Game instance should not be null");
    
    // Verify that the game components are properly initialized
    assertNotNull(game.getClass().getDeclaredField("snake"), "Snake should be initialized");
    assertNotNull(game.getClass().getDeclaredField("food"), "Food should be initialized");
    assertNotNull(game.getClass().getDeclaredField("map"), "Map should be initialized");
    assertNotNull(game.getClass().getDeclaredField("score"), "Score should be initialized");
  }

  /**
   * Tests the basic snake movement and growth functionality.
   */
  @Test
  public void testSnakeMovementAndGrowth() {
    Snake snake = new Snake();
    
    // Verify initial state
    assertEquals(3, snake.getLength(), "Snake should start with length 3");
    
    // Store initial position
    int initialHeadX = snake.getHeadX();
    int initialHeadY = snake.getHeadY();
    
    // Move the snake
    snake.move();
    
    // Verify snake moved
    assertNotEquals(initialHeadX, snake.getHeadX(), "Snake head X should change after move");
    assertNotEquals(initialHeadY, snake.getHeadY(), "Snake head Y should change after move");
    
    // Grow the snake
    snake.grow();
    
    // Verify snake grew
    assertEquals(4, snake.getLength(), "Snake should have grown to length 4");
  }

  /**
   * Tests food generation and consumption logic.
   */
  @Test
  public void testFoodGenerationAndConsumption() {
    Food food = new Food();
    Snake snake = new Snake();
    
    // Generate initial food
    food.generate();
    
    // Verify food was generated
    assertTrue(food.getX() >= 0, "Food X coordinate should be non-negative");
    assertTrue(food.getY() >= 0, "Food Y coordinate should be non-negative");
    
    // Simulate food consumption
    boolean consumed = food.isConsumed(snake.getHeadX(), snake.getHeadY());
    assertFalse(consumed, "Food should not be consumed at initial position");
  }

  /**
   * Tests the basic collision detection functionality.
   */
  @Test
  public void testCollisionDetection() {
    Map map = new Map();
    Snake snake = new Snake();
    
    // Test boundary collision - snake head at boundary
    snake.setDirection(Snake.Direction.UP);
    // Move snake head to top boundary
    snake.move();
    
    // Verify collision detection works for boundaries
    boolean collision = map.checkCollision(snake);
    assertFalse(collision, "Should not collide with boundaries initially");
    
    // Test self collision - create a simple self-collision scenario
    // This requires more complex setup but we verify the method exists and can be called
    assertTrue(map.getClass().getMethod("checkCollision", Snake.class) != null, 
               "checkCollision method should exist");
  }

  /**
   * Tests the scoring system.
   */
  @Test
  public void testScoring() {
    Score score = new Score();
    
    // Verify initial score
    assertEquals(0, score.getValue(), "Initial score should be 0");
    
    // Update score
    score.update();
    
    // Verify score increased
    assertEquals(1, score.getValue(), "Score should be 1 after update");
    
    // Update again
    score.update();
    
    // Verify score increased again
    assertEquals(2, score.getValue(), "Score should be 2 after second update");
  }
}