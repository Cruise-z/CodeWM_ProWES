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
    // Verify that we can create a game instance
    Game game = new Game();
    assertNotNull(game, "Game should be instantiable");

    // Verify that start method can be called without throwing exceptions
    assertDoesNotThrow(() -> game.start(), "Game start should not throw exceptions");
  }

  /**
   * Tests the basic snake movement and growth mechanics.
   * This validates one small core rule.
   */
  @Test
  public void testSnakeMovementAndGrowth() {
    // Create a snake at initial position
    Snake snake = new Snake();
    
    // Verify initial state
    assertEquals(1, snake.getBody().size(), "Snake should start with one segment");
    assertArrayEquals(new int[]{10, 10}, snake.getHead(), "Snake should start at position (10, 10)");
    
    // Move the snake right
    snake.setDirection(Snake.Direction.RIGHT);
    snake.move();
    
    // Verify the head moved correctly
    assertArrayEquals(new int[]{11, 10}, snake.getHead(), "Snake head should move right by one unit");
    
    // Grow the snake
    snake.grow();
    
    // Verify the snake grew
    assertEquals(2, snake.getBody().size(), "Snake should have two segments after growing");
    
    // Move again
    snake.move();
    
    // Verify the head moved correctly
    assertArrayEquals(new int[]{12, 10}, snake.getHead(), "Snake head should move right again");
  }
}