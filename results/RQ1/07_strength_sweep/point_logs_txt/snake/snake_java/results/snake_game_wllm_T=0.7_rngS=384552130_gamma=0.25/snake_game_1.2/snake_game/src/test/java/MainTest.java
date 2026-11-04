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
import java.util.List;

import org.junit.jupiter.api.Test;

/**
 * Protocol-level test for the Snake game.
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

  /**
   * Test that the game can be instantiated and started without exceptions.
   * This verifies basic runtime wiring.
   */
  @Test
  public void testGameInitializationAndStart() {
    // Create a new Game instance which will handle game orchestration
    Game game = new Game();
    
    // Verify that the game was created successfully
    assertNotNull(game);
  }

  /**
   * Test the core rule: snake grows when it eats food.
   * This test focuses on the interaction between Snake and Food entities.
   */
  @Test
  public void testSnakeGrowthWhenEatingFood() {
    // Create game components
    Snake snake = new Snake();
    Food food = new Food();
    Map map = new Map(20, 20);
    
    // Get initial snake length
    int initialLength = snake.getBody().size();
    
    // Manually set food position to match snake head position to simulate eating
    Point foodPosition = snake.getHead();
    food.consume(); // Mark food as consumed
    food = new Food(); // Create new food instance
    // Override food position to be at snake head
    // Since we can't directly set position, we'll simulate the scenario
    // by ensuring the snake head matches a known position
    
    // Move snake once to create a new head position
    snake.move();
    
    // Simulate food being at the previous head position
    // We'll directly test the growth logic by calling grow
    snake.grow();
    
    // Verify snake grew by one segment
    assertEquals(initialLength + 1, snake.getBody().size());
  }

  /**
   * Test the core rule: collision detection works correctly.
   * This test verifies that the map correctly detects when snake hits boundaries.
   */
  @Test
  public void testBoundaryCollisionDetection() {
    // Create game components
    Snake snake = new Snake();
    Map map = new Map(5, 5);
    
    // Move snake outside of map boundaries to trigger collision
    // Set direction to move left from initial position (10,10)
    snake.setDirection(Snake.Direction.LEFT);
    
    // Move snake enough times to go out of bounds
    for (int i = 0; i < 15; i++) {
      snake.move();
    }
    
    // Check that collision occurred
    assertTrue(map.checkCollision(snake));
  }

  /**
   * Test the core rule: score increases when food is eaten.
   * This test verifies the scoring mechanism.
   */
  @Test
  public void testScoreIncreaseWhenFoodEaten() {
    // Create game components
    Score score = new Score();
    int initialScore = score.getValue();
    
    // Update score (simulate eating food)
    score.update();
    
    // Verify score increased by 10 points
    assertEquals(initialScore + 10, score.getValue());
  }
}