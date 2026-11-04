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
   * This verifies basic runtime wiring.
   */
  @Test
  public void testGameInitializationAndStart() {
    // Create a new game instance - this should not throw any exceptions
    Game game = new Game();
    
    // Verify that the game components are properly initialized
    assertNotNull(game);
    
    // Test that we can access the game components
    // Note: We cannot directly test the full game loop here due to the blocking nature
    // of the game loop, but we can verify the objects are created correctly
    Bird bird = new Bird();
    Pipe pipe = new Pipe(100.0);
    CollisionDetector collisionDetector = new CollisionDetector();
    ScoreBoard scoreBoard = new ScoreBoard();
    
    assertNotNull(bird);
    assertNotNull(pipe);
    assertNotNull(collisionDetector);
    assertNotNull(scoreBoard);
  }

  /**
   * Tests a small core rule: collision detection with ground.
   * This verifies that collision detection works for the most basic case.
   */
  @Test
  public void testGroundCollisionDetection() {
    // Create a bird that is at ground level
    Bird bird = new Bird();
    // Set bird position to just above ground level
    bird.setYPosition(380.0); // Ground level is 380 (400 - 20)
    
    // Create a pipe that doesn't interfere
    Pipe pipe = new Pipe(100.0);
    
    // Create collision detector
    CollisionDetector collisionDetector = new CollisionDetector();
    
    // Create a list of pipes for the detector
    java.util.List<Pipe> pipes = new java.util.ArrayList<>();
    pipes.add(pipe);
    
    // Check that no collision occurs when bird is above ground
    assertFalse(collisionDetector.detectCollision(bird, pipes));
    
    // Now set bird to ground level to trigger collision
    bird.setYPosition(380.0); // Bird touches ground
    assertTrue(collisionDetector.detectCollision(bird, pipes));
    
    // Set bird below ground to ensure collision is detected
    bird.setYPosition(390.0); // Bird is below ground
    assertTrue(collisionDetector.detectCollision(bird, pipes));
  }

  /**
   * Tests that the score board correctly increments when a pipe is passed.
   */
  @Test
  public void testScoreUpdate() {
    // Create a score board
    ScoreBoard scoreBoard = new ScoreBoard();
    
    // Create a pipe that has not been passed
    Pipe pipe = new Pipe(100.0);
    
    // Create a list of pipes
    java.util.List<Pipe> pipes = new java.util.ArrayList<>();
    pipes.add(pipe);
    
    // Initially score should be zero
    assertEquals(0, scoreBoard.getScore());
    
    // Simulate passing the pipe by moving it to the left of the bird
    pipe.setXPosition(40.0); // Bird is at x=50, so pipe is now to the left
    
    // Update score - should increment because pipe is passed
    int newScore = scoreBoard.updateScore(pipes);
    
    // Score should now be 1
    assertEquals(1, newScore);
    assertEquals(1, scoreBoard.getScore());
    
    // Update score again - should not increment since pipe is already marked as passed
    int finalScore = scoreBoard.updateScore(pipes);
    assertEquals(1, finalScore);
    assertEquals(1, scoreBoard.getScore());
  }
}