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

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import org.junit.Test;

/**
 * Protocol-level test for the Flappy Bird game.
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

  /**
   * Tests the basic runtime wiring by creating a game instance and calling startGame.
   * This ensures the core components can be instantiated and the game can be started.
   */
  @Test
  public void testGameInitializationAndStart() {
    // Create a new game instance
    Game game = new Game();
    
    // Verify that the game is initially not running
    assertFalse("Game should not be running initially", game.isRunning());
    
    // Start the game
    game.startGame();
    
    // Verify that the game is now running after starting
    assertTrue("Game should be running after startGame()", game.isRunning());
  }

  /**
   * Tests one small core rule: collision detection between bird and pipe.
   * This verifies that the collision detection logic works correctly for a simple case.
   */
  @Test
  public void testSimpleCollisionDetection() {
    // Create a game instance
    Game game = new Game();
    
    // Get the bird and pipe from the game
    Bird bird = game.getBird();
    Pipe pipe = game.getPipe();
    CollisionDetector collisionDetector = game.getCollisionDetector();
    
    // Move the bird to a position where it might collide with the pipe
    // Set bird position to be at the same x position as the pipe
    bird = new Bird(); // Reset bird to default position
    bird.move(); // Apply gravity once
    
    // Move pipe to a fixed position
    pipe = new Pipe(); // Reset pipe to default position
    pipe.move(); // Move pipe once
    
    // Check for collision - should not collide since bird is above the pipe gap
    boolean collision = collisionDetector.detectCollision(bird, pipe);
    
    // Verify no collision occurs in this scenario
    assertFalse("No collision expected in simple test case", collision);
  }

  /**
   * Tests score update functionality.
   * Verifies that the score board correctly updates when the bird passes a pipe.
   */
  @Test
  public void testScoreUpdate() {
    // Create a game instance
    Game game = new Game();
    
    // Get the score board from the game
    ScoreBoard scoreBoard = game.getScoreBoard();
    
    // Verify initial score is zero
    assertEquals("Initial score should be zero", 0, scoreBoard.getScore());
    
    // Update score
    scoreBoard.updateScore();
    
    // Verify score is incremented
    assertEquals("Score should be one after update", 1, scoreBoard.getScore());
  }
}