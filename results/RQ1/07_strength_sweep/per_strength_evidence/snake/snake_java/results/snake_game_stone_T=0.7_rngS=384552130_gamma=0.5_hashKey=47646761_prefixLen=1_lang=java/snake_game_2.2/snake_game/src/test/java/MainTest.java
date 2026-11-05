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
   * This verifies basic runtime wiring.
   */
  @Test
  public void testGameInitializationAndStart() {
    // Test that we can create a game instance
    Game game = new Game();
    
    // Test that we can call start without exceptions
    assertDoesNotThrow(() -> game.start(), "Game should start without throwing exceptions");
  }

  /**
   * Tests the basic functionality of the snake movement and growth logic.
   * This verifies one small core rule.
   */
  @Test
  public void testSnakeMovementAndGrowth() {
    // Create a snake instance
    Snake snake = new Snake();
    
    // Verify initial state
    assertEquals(3, snake.getBody().size(), "Snake should have initial length of 3");
    
    // Store initial head position
    var initialHead = snake.getHead();
    
    // Move the snake
    snake.move();
    
    // Verify head moved in the correct direction (default is right)
    var newHead = snake.getHead();
    assertEquals(initialHead.x + 25, newHead.x, "Head should move right by 25 units");
    assertEquals(initialHead.y, newHead.y, "Head should not move vertically");
    
    // Grow the snake
    snake.grow();
    
    // Verify snake grew
    assertEquals(4, snake.getBody().size(), "Snake should have grown to length 4");
  }

  /**
   * Tests that the food generation produces valid positions.
   */
  @Test
  public void testFoodGeneration() {
    // Create food instance
    Food food = new Food();
    
    // Generate food position
    Point initialPosition = food.getPosition();
    
    // Verify position is valid (within bounds)
    assertNotNull(initialPosition, "Food position should not be null");
    
    // Verify it's a multiple of UNIT_SIZE (25)
    assertTrue(initialPosition.x % 25 == 0, "Food x position should be multiple of 25");
    assertTrue(initialPosition.y % 25 == 0, "Food y position should be multiple of 25");
  }

  /**
   * Tests the score tracking functionality.
   */
  @Test
  public void testScoreTracking() {
    // Create score instance
    Score score = new Score();
    
    // Verify initial score
    assertEquals(0, score.getValue(), "Initial score should be 0");
    
    // Update score
    score.update();
    
    // Verify score increased
    assertEquals(1, score.getValue(), "Score should be 1 after update");
    
    // Reset score
    score.reset();
    
    // Verify score reset
    assertEquals(0, score.getValue(), "Score should be 0 after reset");
  }

  /**
   * Tests that the map collision detection works correctly.
   */
  @Test
  public void testMapCollisionDetection() {
    // Create map instance
    Map map = new Map();
    
    // Test point inside bounds
    Point insidePoint = new Point(100, 100);
    assertFalse(map.checkCollision(insidePoint, 600, 600), "Point inside bounds should not collide");
    
    // Test point outside left boundary
    Point leftBoundaryPoint = new Point(-10, 100);
    assertTrue(map.checkCollision(leftBoundaryPoint, 600, 600), "Point outside left boundary should collide");
    
    // Test point outside top boundary
    Point topBoundaryPoint = new Point(100, -10);
    assertTrue(map.checkCollision(topBoundaryPoint, 600, 600), "Point outside top boundary should collide");
    
    // Test point outside right boundary
    Point rightBoundaryPoint = new Point(610, 100);
    assertTrue(map.checkCollision(rightBoundaryPoint, 600, 600), "Point outside right boundary should collide");
    
    // Test point outside bottom boundary
    Point bottomBoundaryPoint = new Point(100, 610);
    assertTrue(map.checkCollision(bottomBoundaryPoint, 600, 600), "Point outside bottom boundary should collide");
  }
}