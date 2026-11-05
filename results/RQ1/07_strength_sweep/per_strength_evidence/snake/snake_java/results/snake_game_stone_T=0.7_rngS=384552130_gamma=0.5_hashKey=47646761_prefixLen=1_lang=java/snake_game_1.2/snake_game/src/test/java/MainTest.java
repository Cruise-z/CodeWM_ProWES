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
   * Tests that the game can be instantiated and started without exceptions.
   */
  @Test
  public void testGameInitializationAndStart() {
    assertDoesNotThrow(() -> {
      Game game = new Game();
      game.start();
    }, "Game should initialize and start without throwing exceptions");
  }

  /**
   * Tests the basic snake movement functionality.
   * Verifies that the snake moves correctly in the default right direction.
   */
  @Test
  public void testSnakeMovement() {
    // Create a snake at a known position
    Snake snake = new Snake();
    
    // Verify initial position
    Point initialHead = snake.getHead();
    assertNotNull(initialHead, "Snake head should not be null initially");
    assertEquals(10, initialHead.x, "Initial X position should be 10");
    assertEquals(10, initialHead.y, "Initial Y position should be 10");
    
    // Move the snake
    snake.move();
    
    // Verify new position after one move
    Point newHead = snake.getHead();
    assertNotNull(newHead, "Snake head should not be null after move");
    assertEquals(11, newHead.x, "After moving right, X position should be 11");
    assertEquals(10, newHead.y, "After moving right, Y position should remain 10");
  }

  /**
   * Tests the snake growth functionality when eating food.
   */
  @Test
  public void testSnakeGrowth() {
    Snake snake = new Snake();
    
    // Store initial body size
    int initialSize = snake.getBody().size();
    
    // Grow the snake
    snake.grow();
    
    // Verify size increased
    int newSize = snake.getBody().size();
    assertEquals(initialSize + 1, newSize, "Snake should grow by one segment");
  }

  /**
   * Tests basic food generation and position access.
   */
  @Test
  public void testFoodGeneration() {
    // Create a map and food
    Map map = new Map();
    Food food = new Food();
    
    // Generate food
    food.generate(map);
    
    // Verify food has a position
    Point position = food.getPosition();
    assertNotNull(position, "Food position should not be null after generation");
  }

  /**
   * Tests the basic map boundary checking.
   */
  @Test
  public void testMapBoundaryChecking() {
    Map map = new Map();
    
    // Test position inside bounds
    Point insidePoint = new Point(5, 5);
    assertTrue(map.isWithinBounds(insidePoint), "Point inside map should be within bounds");
    
    // Test position outside bounds
    Point outsidePoint = new Point(-1, 5);
    assertFalse(map.isWithinBounds(outsidePoint), "Point outside map should not be within bounds");
  }

  /**
   * Tests the basic score update functionality.
   */
  @Test
  public void testScoreUpdate() {
    Score score = new Score();
    
    // Verify initial score
    assertEquals(0, score.getCurrentScore(), "Initial score should be 0");
    
    // Update score
    score.update();
    
    // Verify score increased
    assertEquals(1, score.getCurrentScore(), "Score should increase by 1 after update");
  }
}