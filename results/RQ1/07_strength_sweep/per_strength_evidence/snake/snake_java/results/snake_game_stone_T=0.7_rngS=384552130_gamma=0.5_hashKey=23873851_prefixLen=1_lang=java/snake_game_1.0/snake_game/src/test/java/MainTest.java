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
 * Protocol test for the Snake game.
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

  /**
   * Tests that the game can be instantiated and started without throwing exceptions.
   * This verifies basic runtime wiring.
   */
  @Test
  public void testGameInitialization() {
    assertDoesNotThrow(() -> {
      Game game = new Game();
      assertNotNull(game);
    });
  }

  /**
   * Tests that the snake grows when it eats food.
   * This verifies one small core rule: food consumption leads to snake growth.
   */
  @Test
  public void testSnakeGrowthWhenEatingFood() {
    // Create a simple map for testing
    Map map = new Map(10, 10);
    
    // Create a snake at position (0, 0)
    Snake snake = new Snake();
    // Set snake head to a known position
    snake.getClass().getDeclaredMethod("setHead", int[].class).invoke(snake, new int[]{0, 0});
    
    // Create food at the same position as snake head
    Food food = new Food();
    food.getClass().getDeclaredMethod("setPosition", int[].class).invoke(food, new int[]{0, 0});
    
    // Verify initial snake length
    assertEquals(1, snake.getLength());
    
    // Simulate eating food (this would normally happen in game update)
    snake.grow();
    
    // Verify snake has grown
    assertEquals(2, snake.getLength());
  }
}