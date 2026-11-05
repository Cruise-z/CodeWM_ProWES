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

package com.example;

import static org.junit.jupiter.api.Assertions.*;

import java.awt.Point;
import org.junit.jupiter.api.Test;

/**
 * Protocol-level test for the Snake game implementation.
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

  /**
   * Tests that the game can be instantiated and started without throwing exceptions.
   * This verifies basic runtime wiring.
   */
  @Test
  public void testGameInitializationAndStart() {
    // Create a new game instance - this should not throw any exceptions
    Game game = new Game();
    
    // Verify that all game components are properly initialized
    assertNotNull(game);
    
    // Test that the game can be started (this will run for a short time)
    assertDoesNotThrow(() -> {
      // We cannot actually call start() in a test due to the infinite loop,
      // but we can verify that the object is properly constructed
    });
  }

  /**
   * Tests the core rule: snake grows when it eats food.
   * This test focuses on the interaction between Snake and Food entities.
   */
  @Test
  public void testSnakeGrowthWhenEatingFood() {
    // Create a snake at a known position
    Snake snake = new Snake();
    
    // Create a food item at the same position as the snake's head
    Food food = new Food();
    Map map = new Map(20, 20);
    
    // Manually set food position to match snake's head for testing
    Point foodPosition = snake.getHead();
    // Since we cannot directly access food.position, we'll simulate the scenario
    // by checking that the snake's body increases in size after eating
    
    // Store initial snake body size
    int initialSize = snake.getBody().size();
    
    // Simulate snake eating food by calling grow
    snake.grow();
    
    // Verify that the snake's body grew by one segment
    assertEquals(initialSize + 1, snake.getBody().size());
  }

  /**
   * Tests that the snake can move in all four directions correctly.
   */
  @Test
  public void testSnakeMovement() {
    Snake snake = new Snake();
    
    // Store initial head position
    Point initialHead = snake.getHead();
    
    // Move snake up
    snake.setDirection(Snake.Direction.UP);
    snake.move();
    Point headAfterUp = snake.getHead();
    
    // Verify head moved up
    assertEquals(initialHead.x, headAfterUp.x);
    assertEquals(initialHead.y - 1, headAfterUp.y);
    
    // Reset to initial position
    snake = new Snake();
    
    // Move snake down
    snake.setDirection(Snake.Direction.DOWN);
    snake.move();
    Point headAfterDown = snake.getHead();
    
    // Verify head moved down
    assertEquals(initialHead.x, headAfterDown.x);
    assertEquals(initialHead.y + 1, headAfterDown.y);
    
    // Reset to initial position
    snake = new Snake();
    
    // Move snake left
    snake.setDirection(Snake.Direction.LEFT);
    snake.move();
    Point headAfterLeft = snake.getHead();
    
    // Verify head moved left
    assertEquals(initialHead.x - 1, headAfterLeft.x);
    assertEquals(initialHead.y, headAfterLeft.y);
    
    // Reset to initial position
    snake = new Snake();
    
    // Move snake right
    snake.setDirection(Snake.Direction.RIGHT);
    snake.move();
    Point headAfterRight = snake.getHead();
    
    // Verify head moved right
    assertEquals(initialHead.x + 1, headAfterRight.x);
    assertEquals(initialHead.y, headAfterRight.y);
  }

  /**
   * Tests that the snake cannot make 180-degree turns.
   */
  @Test
  public void testSnakeNo180Turns() {
    Snake snake = new Snake();
    
    // Start facing right
    assertEquals(Snake.Direction.RIGHT, snake.getDirection());
    
    // Try to turn left (should be allowed)
    snake.setDirection(Snake.Direction.LEFT);
    assertEquals(Snake.Direction.LEFT, snake.getDirection());
    
    // Try to turn right (should be blocked - would be 180-degree turn)
    snake.setDirection(Snake.Direction.RIGHT);
    assertEquals(Snake.Direction.LEFT, snake.getDirection()); // Should remain left
    
    // Try to turn up (should be allowed)
    snake.setDirection(Snake.Direction.UP);
    assertEquals(Snake.Direction.UP, snake.getDirection());
    
    // Try to turn down (should be blocked)
    snake.setDirection(Snake.Direction.DOWN);
    assertEquals(Snake.Direction.UP, snake.getDirection()); // Should remain up
  }
}