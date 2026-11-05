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
 * Protocol test for the Snake game implementation.
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

  /**
   * Tests that the game can be instantiated and started without throwing exceptions.
   * This validates the basic runtime wiring.
   */
  @Test
  public void testGameInitializationAndStart() {
    // Verify that Game can be instantiated without exception
    assertDoesNotThrow(() -> new Game(), "Game instantiation should not throw exception");

    // Verify that Game.start() can be called without exception
    Game game = new Game();
    assertDoesNotThrow(() -> game.start(), "Game start should not throw exception");
  }

  /**
   * Tests the basic snake movement logic.
   * This validates one small core rule: snake moves in the correct direction.
   */
  @Test
  public void testSnakeMovement() {
    // Create a snake at a known position
    Snake snake = new Snake();
    
    // Store initial head position
    var initialHead = snake.getHeadPosition();
    
    // Move the snake
    snake.move();
    
    // Verify the snake moved correctly based on its initial direction (RIGHT)
    var newHead = snake.getHeadPosition();
    assertEquals(initialHead.x + 1, newHead.x, "Snake should move right when direction is RIGHT");
    assertEquals(initialHead.y, newHead.y, "Snake y-coordinate should remain unchanged when moving right");
  }

  /**
   * Tests that the snake grows when it consumes food.
   * This validates another core rule: snake growth upon food consumption.
   */
  @Test
  public void testSnakeGrowth() {
    // Create a snake
    Snake snake = new Snake();
    
    // Store initial body size
    int initialSize = snake.getBody().size();
    
    // Grow the snake
    snake.grow();
    
    // Verify the snake grew by one segment
    assertEquals(initialSize + 1, snake.getBody().size(), "Snake should grow by one segment");
  }

  /**
   * Tests the food generation logic.
   * Validates that food can be generated on the map.
   */
  @Test
  public void testFoodGeneration() {
    // Create a map and food
    Map map = new Map();
    Food food = new Food();
    
    // Generate food
    food.generate(map);
    
    // Verify food has a valid position
    var position = food.getPosition();
    assertNotNull(position, "Food position should not be null");
    assertTrue(position.x >= 0 && position.x < map.getWidth(), 
        "Food x position should be within map width");
    assertTrue(position.y >= 0 && position.y < map.getHeight(), 
        "Food y position should be within map height");
  }

  /**
   * Tests the score update functionality.
   * Validates that score increases when updated.
   */
  @Test
  public void testScoreUpdate() {
    // Create a score
    Score score = new Score();
    
    // Store initial score
    int initialScore = score.getScore();
    
    // Update score
    score.update();
    
    // Verify score increased
    assertEquals(initialScore + 10, score.getScore(), "Score should increase by 10 points");
  }

  /**
   * Tests the map collision detection.
   * Validates that boundary collisions are detected correctly.
   */
  @Test
  public void testMapCollisionDetection() {
    // Create a map
    Map map = new Map();
    
    // Test collision with boundary (outside map)
    Position outsidePosition = new Position(-1, 10);
    assertTrue(map.checkCollision(outsidePosition), "Position outside map should collide");
    
    outsidePosition = new Position(10, -1);
    assertTrue(map.checkCollision(outsidePosition), "Position outside map should collide");
    
    outsidePosition = new Position(map.getWidth(), 10);
    assertTrue(map.checkCollision(outsidePosition), "Position outside map should collide");
    
    outsidePosition = new Position(10, map.getHeight());
    assertTrue(map.checkCollision(outsidePosition), "Position outside map should collide");
    
    // Test non-collision with valid position
    Position insidePosition = new Position(5, 5);
    assertFalse(map.checkCollision(insidePosition), "Position inside map should not collide");
  }
}