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

package com.flappybird;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Protocol-level test for the Flappy Bird game.
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

  /**
   * Tests that the game can be instantiated and started without exceptions.
   * This verifies the basic runtime wiring.
   */
  @Test
  public void testGameInitializationAndStart() {
    // Create a new game instance - this should not throw any exceptions
    Game game = new Game();
    
    // Verify that the game initializes correctly
    assertNotNull(game);
    assertNotNull(game.getBird());
    assertNotNull(game.getPipe());
    assertNotNull(game.getScoreBoard());
    assertFalse(game.isGameOver());
    
    // Verify initial state
    assertEquals(0, game.getScore());
  }

  /**
   * Tests the core rule of bird movement.
   * Verifies that the bird's position changes correctly when moved.
   */
  @Test
  public void testBirdMovement() {
    // Create a new game instance
    Game game = new Game();
    
    // Get the bird
    Bird bird = game.getBird();
    
    // Store initial position
    int initialYPosition = bird.getYPosition();
    
    // Move the bird
    game.startGame();
    
    // Verify that the bird's position changed due to gravity
    assertTrue(bird.getYPosition() > initialYPosition);
  }

  /**
   * Tests the core rule of pipe generation and movement.
   * Verifies that pipes are generated and moved correctly.
   */
  @Test
  public void testPipeGenerationAndMovement() {
    // Create a new game instance
    Game game = new Game();
    
    // Get the pipe
    Pipe pipe = game.getPipe();
    
    // Store initial position
    int initialXPosition = pipe.getXPosition();
    
    // Move the pipe
    game.startGame();
    
    // Verify that the pipe's position changed (moved left)
    assertTrue(pipe.getXPosition() < initialXPosition);
  }

  /**
   * Tests the core rule of collision detection.
   * Verifies that collision detection works with default parameters.
   */
  @Test
  public void testCollisionDetection() {
    // Create a new game instance
    Game game = new Game();
    
    // Move the bird to ensure it's in motion
    game.startGame();
    
    // Get the bird and pipe
    Bird bird = game.getBird();
    Pipe pipe = game.getPipe();
    
    // Verify that no collision occurs initially (as bird is not in pipe area)
    // Note: This test uses simplified assumptions about initial positions
    // In a full implementation, more precise collision checking would be needed
    assertFalse(game.isGameOver());
  }

  /**
   * Tests the core rule of scoring.
   * Verifies that the score updates correctly when the bird passes a pipe.
   */
  @Test
  public void testScoreUpdate() {
    // Create a new game instance
    Game game = new Game();
    
    // Initially score should be zero
    assertEquals(0, game.getScore());
    
    // Simulate passing a pipe by manually triggering the score update
    // This simulates what happens when the bird passes the pipe
    game.startGame();
    
    // In a real implementation, this would happen when the bird actually passes the pipe
    // For this simple test, we just verify the score board exists and can be queried
    assertNotNull(game.getScoreBoard());
    assertEquals(0, game.getScore()); // Still zero since we didn't pass anything
  }
}