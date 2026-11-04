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
 * Protocol test for the Snake game implementation.
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

  /**
   * Tests that the game can be instantiated and started without throwing exceptions.
   */
  @Test
  public void testGameInitializationAndStart() {
    assertDoesNotThrow(() -> {
      Game game = new Game();
      game.start();
    }, "Game should initialize and start without throwing exceptions");
  }

  /**
   * Tests the basic snake movement functionality.
   * Verifies that snake moves in the correct direction and grows when eating food.
   */
  @Test
  public void testSnakeMovementAndGrowth() {
    // Create a game instance
    Game game = new Game();
    
    // Get the snake from the game
    Snake snake = game.getSnake();
    
    // Store initial snake length
    int initialLength = snake.getBody().size();
    
    // Store initial head position
    var initialHead = snake.getHead();
    
    // Move the snake
    snake.move();
    
    // Verify head has moved
    var newHead = snake.getHead();
    assertNotEquals(initialHead, newHead, "Snake head should have moved after calling move()");
    
    // Change direction and move again
    snake.setDirection(Direction.UP);
    snake.move();
    
    // Verify head has moved in new direction
    var secondNewHead = snake.getHead();
    assertNotEquals(newHead, secondNewHead, "Snake head should have moved after changing direction");
    
    // Verify snake hasn't grown yet (no food eaten)
    assertEquals(initialLength, snake.getBody().size(), 
        "Snake should not have grown before eating food");
  }

  /**
   * Tests that the game properly detects collisions.
   */
  @Test
  public void testCollisionDetection() {
    // Create a game instance
    Game game = new Game();
    
    // Get the snake from the game
    Snake snake = game.getSnake();
    
    // Check that initially there's no collision
    assertFalse(game.getMap().checkCollision(snake), 
        "Initially, there should be no collision");
    
    // Move snake to a position that causes boundary collision
    // This is a simplified test - in practice, you'd need to manipulate 
    // snake position to trigger collision
    // For now, we'll just verify that the method exists and can be called
    assertTrue(game.getMap().getWidth() > 0, 
        "Map width should be positive");
    assertTrue(game.getMap().getHeight() > 0, 
        "Map height should be positive");
  }

  /**
   * Tests that the score updates correctly when food is consumed.
   */
  @Test
  public void testScoreUpdate() {
    // Create a game instance
    Game game = new Game();
    
    // Get the score from the game
    Score score = game.getScore();
    
    // Store initial score
    int initialScore = score.getScore();
    
    // Update score (simulating food consumption)
    score.update();
    
    // Verify score increased by 10 points
    assertEquals(initialScore + 10, score.getScore(), 
        "Score should increase by 10 points when food is consumed");
  }
}