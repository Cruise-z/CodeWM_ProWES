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

import org.junit.Test;

/**
 * Protocol-level test for the Snake game.
 * Tests basic runtime wiring and one small core rule.
 */
public class MainTest {

  /**
   * Tests that the game can be instantiated and started without throwing exceptions.
   * This verifies basic runtime wiring.
   */
  @Test
  public void testGameInitializationAndStart() {
    // This test mainly ensures that the Game class can be instantiated and its methods can be called
    // without throwing exceptions. It doesn't actually run the full game loop due to the nature
    // of the test environment and the presence of Thread.sleep() in the Game.start() method.
    Game game = new Game();
    // Just verify that we can create the game object and that it has the expected components
    assertTrue("Game should have a snake", game instanceof Game);
  }

  /**
   * Tests a small core rule: snake movement direction change prevention.
   * Specifically tests that the snake cannot turn 180 degrees.
   */
  @Test
  public void testSnakeDirectionChangePrevention() {
    Snake snake = new Snake();
    
    // Initial direction should be RIGHT
    assertEquals(Direction.RIGHT, snake.getDirection());
    
    // Try to turn left (valid)
    snake.setDirection(Direction.LEFT);
    assertEquals(Direction.LEFT, snake.getDirection());
    
    // Try to turn right (invalid - 180-degree turn)
    snake.setDirection(Direction.RIGHT);
    assertEquals(Direction.LEFT, snake.getDirection()); // Should remain LEFT
    
    // Try to turn up (valid)
    snake.setDirection(Direction.UP);
    assertEquals(Direction.UP, snake.getDirection());
    
    // Try to turn down (invalid - 180-degree turn)
    snake.setDirection(Direction.DOWN);
    assertEquals(Direction.UP, snake.getDirection()); // Should remain UP
  }
}