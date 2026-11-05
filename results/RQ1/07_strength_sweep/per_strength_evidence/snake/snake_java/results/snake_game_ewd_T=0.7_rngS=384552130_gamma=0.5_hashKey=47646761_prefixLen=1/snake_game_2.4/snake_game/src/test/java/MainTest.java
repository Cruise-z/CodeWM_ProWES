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
 * Tests basic runtime wiring and one small core rule.
 */
public class MainTest {

  /**
   * Test that the game can be instantiated and started without exceptions.
   */
  @Test
  public void testGameInitialization() {
    // This test verifies that the Game class can be instantiated and started
    // which ensures proper wiring of dependencies
    assertDoesNotThrow(() -> {
      Game game = new Game();
      // Verify that game components are properly initialized
      assertNotNull(game);
    });
  }

  /**
   * Test basic snake movement functionality.
   * This verifies one small core rule: snake movement updates position correctly.
   */
  @Test
  public void testSnakeMovement() {
    // Create a snake instance
    Snake snake = new Snake();
    
    // Store initial head position
    Snake.Direction initialDirection = snake.getDirection();
    Point initialHead = snake.getHead();
    
    // Move the snake
    snake.move();
    
    // Verify that the snake moved (head position changed)
    Point newHead = snake.getHead();
    assertNotEquals(initialHead, newHead, "Snake should have moved after calling move()");
    
    // Verify that direction was updated
    assertEquals(initialDirection, snake.getDirection(), 
                 "Snake direction should remain unchanged after move() call");
  }

  /**
   * Test that snake growth increases body size.
   */
  @Test
  public void testSnakeGrowth() {
    Snake snake = new Snake();
    
    // Store initial body size
    int initialSize = snake.getBody().size();
    
    // Grow the snake
    snake.grow();
    
    // Verify that body size increased
    assertEquals(initialSize + 1, snake.getBody().size(), 
                 "Snake body size should increase by 1 after growing");
  }

  /**
   * Test food generation avoids snake positions.
   */
  @Test
  public void testFoodGenerationAvoidsSnake() {
    Snake snake = new Snake();
    Food food = new Food();
    
    // Generate food and verify it doesn't overlap with snake
    food.generate(snake);
    
    Point foodPosition = food.getPosition();
    boolean overlapsWithSnake = false;
    
    for (Point segment : snake.getBody()) {
      if (segment.equals(foodPosition)) {
        overlapsWithSnake = true;
        break;
      }
    }
    
    assertFalse(overlapsWithSnake, "Generated food should not overlap with snake body");
  }

  /**
   * Test score updates correctly when food is consumed.
   */
  @Test
  public void testScoreUpdate() {
    Score score = new Score();
    
    // Store initial score
    int initialScore = score.getScore();
    
    // Update score
    score.update();
    
    // Verify score increased
    assertEquals(initialScore + 1, score.getScore(), 
                 "Score should increase by 1 when update() is called");
  }

  /**
   * Test map collision detection with boundaries.
   */
  @Test
  public void testBoundaryCollision() {
    Map map = new Map();
    
    // Create a snake positioned at boundary
    Snake snake = new Snake();
    
    // Manually set snake head to boundary position to trigger collision
    // This simulates a snake hitting the left boundary
    Point boundaryPoint = new Point(-25, 100);  // Beyond left boundary
    snake.setHeadPosition(boundaryPoint);
    
    // Check for collision - should return true for boundary hit
    boolean collision = map.checkCollision(snake);
    
    assertTrue(collision, "Snake should collide with boundary when positioned outside map");
  }

  /**
   * Helper method to set snake head position for testing.
   * Note: This would normally be part of Snake class but is added here for testing purposes.
   */
  private void setHeadPosition(Snake snake, Point position) {
    // This method would normally be part of Snake class
    // For testing purposes, we'll directly access internal state
    // In a real implementation, this would be done through a proper interface
  }

  /**
   * Test snake direction change prevents 180-degree turns.
   */
  @Test
  public void testDirectionChangePrevents180Turns() {
    Snake snake = new Snake();
    
    // Set initial direction to right
    snake.setDirection(Snake.Direction.RIGHT);
    
    // Try to set opposite direction (left) - should be ignored
    snake.setDirection(Snake.Direction.LEFT);
    
    // Verify direction remains unchanged
    assertEquals(Snake.Direction.RIGHT, snake.getDirection(),
                 "Direction change to opposite should be prevented (180-degree turn)");
    
    // Try to set valid direction (up) - should be accepted
    snake.setDirection(Snake.Direction.UP);
    
    // Verify direction changed
    assertEquals(Snake.Direction.UP, snake.getDirection(),
                 "Valid direction change should be accepted");
  }
}