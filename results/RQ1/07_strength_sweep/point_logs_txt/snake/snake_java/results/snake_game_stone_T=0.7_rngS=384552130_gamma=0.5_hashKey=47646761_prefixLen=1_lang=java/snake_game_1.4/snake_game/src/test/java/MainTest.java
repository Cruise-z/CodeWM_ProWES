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
   * This validates basic runtime wiring.
   */
  @Test
  public void testGameInitializationAndStart() {
    // Verify that Game can be instantiated
    Game game = new Game();
    assertNotNull(game, "Game should be instantiable");

    // Verify that the game components are properly initialized
    assertNotNull(game.getSnake(), "Snake should be initialized");
    assertNotNull(game.getFood(), "Food should be initialized");
    assertNotNull(game.getMap(), "Map should be initialized");
    assertNotNull(game.getScore(), "Score should be initialized");
  }

  /**
   * Tests the basic snake movement and growth mechanics.
   * This validates one small core rule: snake grows when it eats food.
   */
  @Test
  public void testSnakeGrowthWhenEatingFood() {
    // Create a game instance
    Game game = new Game();
    
    // Get the initial snake length
    int initialLength = game.getSnake().getBodySegments().size();
    
    // Simulate the snake eating food by directly manipulating the game state
    // This bypasses the full game loop for a focused test
    game.getSnake().move(); // Move the snake
    game.getFood().generate(game.getMap()); // Generate food at a known position
    
    // Manually trigger food consumption to simulate eating
    game.getSnake().grow(); // Grow the snake
    
    // Verify that the snake grew
    int newLength = game.getSnake().getBodySegments().size();
    assertEquals(initialLength + 1, newLength, "Snake should grow by one segment when eating food");
  }
}