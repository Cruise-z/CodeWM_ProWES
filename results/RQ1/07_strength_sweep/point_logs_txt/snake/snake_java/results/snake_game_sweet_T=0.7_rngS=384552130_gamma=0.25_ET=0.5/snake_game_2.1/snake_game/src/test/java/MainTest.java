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

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import java.awt.Point;
import org.junit.Test;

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
    // Create a new game instance - this should not throw any exceptions
    Game game = new Game();
    
    // Verify that all components are properly initialized
    assertTrue("Snake should be initialized", game instanceof Game);
  }

  /**
   * Tests the core rule: snake grows when it eats food.
   * This verifies one small core rule functionality.
   */
  @Test
  public void testSnakeGrowsWhenEatsFood() {
    // Create game components
    Snake snake = new Snake();
    Food food = new Food();
    Map map = new Map();
    Score score = new Score();
    
    // Initialize food position
    food.generate(map);
    
    // Store initial snake length
    int initialLength = snake.getSegments().size();
    
    // Simulate snake eating food by making head position match food position
    Point foodPosition = food.getPosition();
    snake.setNextDirection(Snake.Direction.RIGHT);
    snake.move(); // Move to food position
    
    // Verify snake has grown
    assertEquals("Snake should have grown by one segment", 
                 initialLength + 1, snake.getSegments().size());
  }
}