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

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

/**
 * Protocol-level test for the Snake game.
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

  /**
   * Tests that the game can be instantiated and started without exceptions.
   */
  @Test
  public void testGameStartsSuccessfully() {
    // Arrange
    Game game = new Game();

    // Act
    // No explicit action needed as start() is called internally by the constructor
    // For this simple test, we're mainly checking that no exceptions occur during construction

    // Assert
    // If we reach here without exception, the test passes
    assertTrue(true, "Game should start successfully");
  }

  /**
   * Tests that the snake grows when it consumes food.
   */
  @Test
  public void testSnakeGrowsWhenEatingFood() {
    // Arrange
    Snake snake = new Snake();
    Food food = new Food();
    Map map = new Map();
    Score score = new Score();

    // Initialize food at a known position
    food.generate(map);
    
    // Get initial snake length
    int initialLength = snake.getBody().size();
    
    // Simulate snake eating food by making its head equal to food position
    // This bypasses the normal game loop for testing purposes
    snake.setDirection(Direction.RIGHT);
    snake.move(); // Move to food position
    
    // Act
    // Check if snake head equals food position (simulate eating)
    if (snake.getHead().equals(food.getPosition())) {
      snake.grow();
    }

    // Assert
    int finalLength = snake.getBody().size();
    assertEquals(initialLength + 1, finalLength, "Snake should grow by one segment when eating food");
  }

  /**
   * Tests that the score updates correctly when food is consumed.
   */
  @Test
  public void testScoreUpdatesWhenFoodConsumed() {
    // Arrange
    Score score = new Score();
    int initialScore = score.getScore();
    
    // Act
    score.update();
    
    // Assert
    assertEquals(initialScore + 10, score.getScore(), "Score should increase by 10 when food is consumed");
  }

  /**
   * Tests that collision detection works for boundary collisions.
   */
  @Test
  public void testBoundaryCollisionDetection() {
    // Arrange
    Map map = new Map();
    Snake snake = new Snake();
    
    // Move snake outside of map boundaries
    snake.setDirection(Direction.LEFT); // Move left from starting position (10,10)
    // Move enough times to go out of bounds
    for (int i = 0; i < 15; i++) {
      snake.move();
    }
    
    // Act
    boolean collisionDetected = map.checkCollision(snake);
    
    // Assert
    assertTrue(collisionDetected, "Should detect collision with map boundary");
  }

  /**
   * Tests that collision detection works for self-collision.
   */
  @Test
  public void testSelfCollisionDetection() {
    // Arrange
    Map map = new Map();
    Snake snake = new Snake();
    
    // Create a scenario where snake head collides with its own body
    // This requires manually manipulating the snake body for testing
    // We'll simulate this by moving the snake in a way that causes self-collision
    
    // First move right to establish some body segments
    snake.setDirection(Direction.RIGHT);
    snake.move();
    snake.move();
    
    // Then move up, then down to create a self-collision path
    snake.setDirection(Direction.UP);
    snake.move();
    snake.setDirection(Direction.DOWN);
    snake.move();
    
    // Now set direction to move into its own body
    snake.setDirection(Direction.RIGHT);
    
    // Act
    boolean collisionDetected = map.checkCollision(snake);
    
    // Assert
    assertTrue(collisionDetected, "Should detect collision with self");
  }
}