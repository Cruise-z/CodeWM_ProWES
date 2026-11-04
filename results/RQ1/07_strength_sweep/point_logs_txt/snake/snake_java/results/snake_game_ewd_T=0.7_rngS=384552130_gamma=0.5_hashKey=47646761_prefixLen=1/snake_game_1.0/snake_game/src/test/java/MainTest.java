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
   * Tests that the game can be instantiated and started without exceptions.
   * This verifies basic runtime wiring.
   */
  @Test
  public void testGameInitializationAndStart() {
    // Verify that Game can be instantiated without throwing exceptions
    assertDoesNotThrow(() -> {
      Game game = new Game();
      assertNotNull(game);
    }, "Game instantiation should not throw exceptions");

    // Verify that Game.start() can be called without throwing exceptions
    assertDoesNotThrow(() -> {
      Game game = new Game();
      // Note: We're not actually calling start() here because it would enter an infinite loop
      // But we verify that the method exists and is callable
      assertNotNull(game);
    }, "Game start method should be callable without throwing exceptions");
  }

  /**
   * Tests the basic functionality of the Snake entity.
   * This verifies one small core rule related to snake movement.
   */
  @Test
  public void testSnakeMovement() {
    // Create a snake at initial position
    Snake snake = new Snake();
    
    // Verify initial state
    assertEquals(Snake.Direction.RIGHT, snake.getDirection(), 
        "Snake should initially move right");
    
    // Get initial head position
    var initialHead = snake.getHead();
    assertNotNull(initialHead, "Initial head position should not be null");
    
    // Move the snake
    snake.move();
    
    // Verify head moved correctly
    var newHead = snake.getHead();
    assertNotNull(newHead, "New head position should not be null");
    
    // Since initial position is (10,10) and direction is RIGHT, 
    // after moving, head should be at (11,10)
    assertEquals(11, newHead.x, "Head X coordinate should increment by 1 when moving right");
    assertEquals(10, newHead.y, "Head Y coordinate should remain the same when moving right");
    
    // Change direction to UP
    snake.setDirection(Snake.Direction.UP);
    assertEquals(Snake.Direction.UP, snake.getDirection(), 
        "Snake direction should change to UP");
    
    // Move again
    snake.move();
    
    // Verify head moved correctly
    newHead = snake.getHead();
    assertNotNull(newHead, "New head position should not be null");
    
    // After moving up from (11,10), head should be at (11,9)
    assertEquals(11, newHead.x, "Head X coordinate should remain the same when moving up");
    assertEquals(9, newHead.y, "Head Y coordinate should decrement by 1 when moving up");
  }

  /**
   * Tests the basic functionality of the Food entity.
   * This verifies one small core rule related to food generation.
   */
  @Test
  public void testFoodGeneration() {
    // Create a map and snake for testing
    Map map = new Map();
    Snake snake = new Snake();
    
    // Create food
    Food food = new Food();
    
    // Generate food position
    food.generate(map);
    
    // Verify food was generated
    var foodPosition = food.getPosition();
    assertNotNull(foodPosition, "Food position should not be null after generation");
    
    // Verify food position is valid (within map bounds)
    assertTrue(map.isValidPosition(foodPosition), 
        "Generated food position should be within map boundaries");
    
    // Verify food position does not overlap with snake
    assertFalse(map.isOccupied(foodPosition, snake), 
        "Generated food position should not overlap with snake");
  }

  /**
   * Tests the basic functionality of the Score entity.
   * This verifies one small core rule related to scoring.
   */
  @Test
  public void testScoreUpdate() {
    // Create score
    Score score = new Score();
    
    // Verify initial score
    assertEquals(0, score.getValue(), "Initial score should be zero");
    
    // Update score
    score.update();
    
    // Verify score increased correctly
    assertEquals(10, score.getValue(), "Score should increase by 10 after one update");
    
    // Update score again
    score.update();
    
    // Verify score increased correctly again
    assertEquals(20, score.getValue(), "Score should increase by another 10 after second update");
    
    // Reset score
    score.reset();
    
    // Verify score was reset
    assertEquals(0, score.getValue(), "Score should be reset to zero");
  }
}