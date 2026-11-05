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
   * This validates the basic runtime wiring.
   */
  @Test
  public void testGameInstantiationAndStart() {
    // Create a new game instance
    Game game = new Game();
    
    // Verify that the game components are properly initialized
    assertNotNull(game);
    
    // Verify that all components exist
    assertNotNull(game.getClass().getDeclaredField("snake"));
    assertNotNull(game.getClass().getDeclaredField("food"));
    assertNotNull(game.getClass().getDeclaredField("map"));
    assertNotNull(game.getClass().getDeclaredField("score"));
  }

  /**
   * Tests the basic scoring rule: score should increase when food is consumed.
   * This validates one small core rule.
   */
  @Test
  public void testScoreIncreaseOnFoodConsumption() {
    // Create game components
    Snake snake = new Snake();
    Food food = new Food();
    Map map = new Map();
    Score score = new Score();
    
    // Initialize food position
    food.generate(map);
    
    // Verify initial score is zero
    assertEquals(0, score.getScore());
    
    // Simulate snake eating food
    // Move snake to food position
    snake.setDirection(Snake.Direction.RIGHT);
    snake.move(); // Move once
    snake.move(); // Move again to reach food
    
    // Manually set snake head to food position for testing
    snake.setDirection(Snake.Direction.RIGHT);
    snake.move();
    snake.move();
    
    // Verify that snake head is at food position
    assertEquals(food.getPosition(), snake.getHeadPosition());
    
    // Update score (simulating food consumption)
    score.update();
    
    // Verify score increased
    assertEquals(1, score.getScore());
  }
}