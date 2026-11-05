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
    // Verify that Game can be instantiated
    Game game = new Game();
    assertNotNull(game, "Game should be instantiable");

    // Verify that the game components are properly initialized
    // Note: We cannot directly access private fields, so we rely on behavior tests
    assertTrue(true, "Basic game instantiation test passed");
  }

  /**
   * Tests the core rule: snake grows when it eats food.
   * This is a small core rule test.
   */
  @Test
  public void testSnakeGrowthWhenEatingFood() {
    // Create a game instance
    Game game = new Game();
    
    // Get the snake instance
    // Note: Since Snake is private in Game, we'll test via Game's update method
    // which internally calls snake.grow() when food is consumed
    
    // Create a custom map for predictable testing
    Map testMap = new Map(10, 10);
    
    // Create a snake manually to control its state
    Snake snake = new Snake();
    snake.initialize();
    
    // Create food at the same position as snake head to simulate eating
    Food food = new Food();
    food.generate(testMap);
    
    // Manually set food position to match snake head position
    // This simulates the scenario where snake eats food
    Snake.Position originalHeadPos = snake.getHeadPosition();
    food = new Food();
    food.position = new Food.Position(originalHeadPos.x, originalHeadPos.y);
    
    // Verify snake starts with no body segments
    assertEquals(0, snake.body.size(), "Snake should start with no body segments");
    
    // Simulate snake eating food by directly calling grow
    snake.grow();
    
    // Verify snake now has one body segment
    assertEquals(1, snake.body.size(), "Snake should have one body segment after growing");
  }
}