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
    // Verify that Game can be instantiated without throwing exceptions
    assertDoesNotThrow(() -> {
      Game game = new Game();
      assertNotNull(game);
    });

    // Verify that the game components are properly initialized
    Game game = new Game();
    assertNotNull(game);
    assertNotNull(game.getClass().getField("snake").get(game));
    assertNotNull(game.getClass().getField("food").get(game));
    assertNotNull(game.getClass().getField("map").get(game));
    assertNotNull(game.getClass().getField("score").get(game));
  }

  /**
   * Tests the basic functionality of the snake movement and growth.
   * This verifies one small core rule.
   */
  @Test
  public void testSnakeMovementAndGrowth() {
    // Create a snake at initial position
    Snake snake = new Snake();
    
    // Verify initial position
    assertEquals(10, snake.getHeadPosition().x);
    assertEquals(10, snake.getHeadPosition().y);
    
    // Move snake right
    snake.setDirection(Snake.Direction.RIGHT);
    snake.move();
    
    // Verify head moved right
    assertEquals(11, snake.getHeadPosition().x);
    assertEquals(10, snake.getHeadPosition().y);
    
    // Grow snake
    snake.grow();
    
    // Verify snake body exists
    assertFalse(snake.getBody().isEmpty());
    assertEquals(2, snake.getBody().size()); // Head + 1 body segment
    
    // Move again
    snake.move();
    
    // Verify new head position
    assertEquals(12, snake.getHeadPosition().x);
    assertEquals(10, snake.getHeadPosition().y);
  }
}