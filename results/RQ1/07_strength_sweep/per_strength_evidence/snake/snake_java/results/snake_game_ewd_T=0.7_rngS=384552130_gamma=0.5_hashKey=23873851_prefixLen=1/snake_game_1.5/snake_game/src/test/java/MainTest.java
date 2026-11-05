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
 * Protocol test for the Snake game implementation.
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

  /**
   * Tests that the game can be instantiated and started without throwing exceptions.
   */
  @Test
  public void testGameInitializationAndStart() {
    assertDoesNotThrow(() -> {
      Game game = new Game();
      game.start();
    });
  }

  /**
   * Tests that the snake moves correctly in the default direction.
   */
  @Test
  public void testSnakeMovement() {
    Snake snake = new Snake();
    Point initialHead = snake.getHead();
    
    // Move the snake
    snake.move();
    
    Point newHead = snake.getHead();
    
    // Verify the snake moved one step to the right (default direction)
    assertEquals(initialHead.x + 1, newHead.x);
    assertEquals(initialHead.y, newHead.y);
  }

  /**
   * Tests that the snake grows when it consumes food.
   */
  @Test
  public void testSnakeGrowth() {
    Snake snake = new Snake();
    int initialLength = snake.getSegments().size();
    
    // Grow the snake
    snake.grow();
    
    int newLength = snake.getSegments().size();
    
    // Verify the snake grew by one segment
    assertEquals(initialLength + 1, newLength);
  }

  /**
   * Tests that the score updates correctly when food is consumed.
   */
  @Test
  public void testScoreUpdate() {
    Score score = new Score();
    int initialScore = score.getScore();
    
    // Update the score
    score.update();
    
    int newScore = score.getScore();
    
    // Verify the score increased by 10
    assertEquals(initialScore + 10, newScore);
  }

  /**
   * Tests that the food generates at a valid position.
   */
  @Test
  public void testFoodGeneration() {
    Map map = new Map();
    Food food = new Food();
    
    // Generate food
    food.generate(map);
    
    Point position = food.getPosition();
    
    // Verify the food has a valid position
    assertNotNull(position);
  }

  /**
   * Tests that the map correctly detects boundary collisions.
   */
  @Test
  public void testBoundaryCollisionDetection() {
    Map map = new Map();
    Snake snake = new Snake();
    
    // Move snake outside the boundary
    snake.setDirection(Snake.Direction.LEFT);
    for (int i = 0; i < 15; i++) {
      snake.move();
    }
    
    // Check for boundary collision
    boolean collision = map.checkBoundaryCollision(snake);
    
    // Verify collision occurred
    assertTrue(collision);
  }

  /**
   * Tests that the map correctly detects self-collisions.
   */
  @Test
  public void testSelfCollisionDetection() {
    Snake snake = new Snake();
    
    // Create a self-collision scenario
    snake.setDirection(Snake.Direction.UP);
    snake.move(); // Move up
    snake.setDirection(Snake.Direction.LEFT);
    snake.move(); // Move left
    snake.setDirection(Snake.Direction.DOWN);
    snake.move(); // Move down
    
    // Check for self collision
    boolean collision = snake.collidesWithSelf();
    
    // Verify collision occurred
    assertTrue(collision);
  }
}