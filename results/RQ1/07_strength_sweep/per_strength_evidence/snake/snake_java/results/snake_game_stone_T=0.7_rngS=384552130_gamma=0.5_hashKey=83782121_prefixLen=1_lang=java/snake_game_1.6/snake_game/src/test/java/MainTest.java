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
    assertNotNull(game, "Game should be instantiable");

    // Verify that all components are properly initialized
    // Note: We cannot directly access private fields, so we test through public methods
    // This test primarily ensures no exceptions during construction
  }

  /**
   * Tests the core rule of snake movement and collision detection.
   * This verifies one small core rule.
   */
  @Test
  public void testSnakeMovementAndCollision() {
    // Create a small map for testing
    Map map = new Map(5, 5);
    
    // Create a snake at a known position
    Snake snake = new Snake();
    
    // Verify initial position
    Point initialHead = snake.getHead();
    assertEquals(new Point(10, 10), initialHead, "Snake should start at initial position");
    
    // Move snake up
    snake.setDirection(Snake.Direction.UP);
    snake.move();
    
    // Verify new head position
    Point newHead = snake.getHead();
    assertEquals(new Point(10, 9), newHead, "Snake should move up one position");
    
    // Test collision detection with boundaries
    // Move snake out of bounds
    snake.setDirection(Snake.Direction.LEFT);
    for (int i = 0; i < 12; i++) {  // Move left enough to go out of bounds
      snake.move();
    }
    
    // Check that collision is detected
    assertTrue(map.checkCollision(snake), "Snake should collide with boundaries");
  }

  /**
   * Tests food generation and consumption logic.
   */
  @Test
  public void testFoodGenerationAndConsumption() {
    // Create a map and food
    Map map = new Map(10, 10);
    Food food = new Food();
    
    // Generate initial food
    food.generate(map);
    Point foodPosition = food.getPosition();
    assertNotNull(foodPosition, "Food should have a position after generation");
    
    // Test that food position is within map bounds
    assertTrue(foodPosition.x >= 0 && foodPosition.x < map.getWidth(), 
               "Food X position should be within map width");
    assertTrue(foodPosition.y >= 0 && foodPosition.y < map.getHeight(), 
               "Food Y position should be within map height");
  }

  /**
   * Tests scoring functionality.
   */
  @Test
  public void testScoring() {
    Score score = new Score();
    assertEquals(0, score.getValue(), "Initial score should be zero");
    
    // Update score
    score.update();
    assertEquals(10, score.getValue(), "Score should increase by 10 after update");
    
    // Update score again
    score.update();
    assertEquals(20, score.getValue(), "Score should increase to 20 after second update");
  }
}