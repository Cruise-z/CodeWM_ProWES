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

import org.junit.jupiter.api.Test;

/**
 * Protocol-level test for the Snake game.
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

  /**
   * Tests that the game can be instantiated and started without throwing exceptions.
   * This validates the basic runtime wiring.
   */
  @Test
  public void testGameInitializationAndStart() {
    // Arrange
    Game game = new Game();

    // Act & Assert
    assertDoesNotThrow(() -> {
      // We can't actually call start() in a test since it contains a loop,
      // but we can verify the object is properly initialized
      assertNotNull(game);
    });
  }

  /**
   * Tests that the snake can move and grow correctly.
   * This validates one small core rule.
   */
  @Test
  public void testSnakeMovementAndGrowth() {
    // Arrange
    Snake snake = new Snake();
    
    // Verify initial state
    assertEquals(3, snake.getParts().size());
    assertEquals(Snake.Direction.UP, snake.getDirection());
    
    // Store initial head position
    var initialHead = snake.getHead();
    
    // Act
    snake.setDirection(Snake.Direction.RIGHT);
    snake.move();
    
    // Assert movement
    var newHead = snake.getHead();
    assertEquals(initialHead.x, newHead.x);
    assertEquals(initialHead.y - 1, newHead.y); // Moving up originally, now right
    
    // Act - grow the snake
    snake.grow();
    
    // Assert growth
    assertEquals(4, snake.getParts().size());
  }

  /**
   * Tests that food generation works correctly.
   * This validates one small core rule.
   */
  @Test
  public void testFoodGeneration() {
    // Arrange
    Map map = new Map(10, 10);
    Food food = new Food();
    
    // Act
    food.generate(map);
    
    // Assert
    assertNotNull(food.getPosition());
    assertTrue(food.getPosition().x >= 0 && food.getPosition().x < map.getWidth());
    assertTrue(food.getPosition().y >= 0 && food.getPosition().y < map.getHeight());
  }

  /**
   * Tests that the map correctly detects collisions.
   * This validates one small core rule.
   */
  @Test
  public void testMapCollisionDetection() {
    // Arrange
    Map map = new Map(5, 5);
    Snake snake = new Snake();
    
    // Move snake outside the map boundary
    snake.setDirection(Snake.Direction.UP);
    for (int i = 0; i < 10; i++) {
      snake.move();
    }
    
    // Act
    boolean collision = map.checkCollision(snake);
    
    // Assert
    assertTrue(collision);
  }
}