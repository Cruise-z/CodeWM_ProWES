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
   * Tests the basic runtime wiring by ensuring the game can be instantiated and started.
   * This is a smoke test to verify the core components are properly connected.
   */
  @Test
  public void testGameInstantiationAndStart() {
    // Verify that we can instantiate the game without exceptions
    Game game = new Game();
    assertNotNull(game);
    
    // Verify that the game components are properly initialized
    Bird bird = game.getBird(); // This method needs to be added to Game class
    Pipe pipe = game.getPipe(); // This method needs to be added to Game class
    ScoreBoard scoreBoard = game.getScoreBoard(); // This method needs to be added to Game class
    
    assertNotNull(bird);
    assertNotNull(pipe);
    assertNotNull(scoreBoard);
  }

  /**
   * Tests a small core rule: collision detection between bird and pipe.
   * This ensures the collision detection logic works correctly.
   */
  @Test
  public void testCollisionDetectionRule() {
    // Create a bird and pipe for testing
    Bird bird = new Bird();
    Pipe pipe = new Pipe(100.0); // Place pipe at x=100
    
    // Move bird to a position where it would collide with the pipe
    bird.move(); // Apply gravity
    bird.move(); // Apply gravity again
    
    // Create collision detector
    CollisionDetector collisionDetector = new CollisionDetector(bird, pipe);
    
    // Verify collision detection works
    boolean collision = collisionDetector.detectCollision();
    assertTrue("Collision should be detected when bird hits pipe", collision);
  }

  /**
   * Tests score update rule when bird passes a pipe.
   * Ensures scoring logic works correctly.
   */
  @Test
  public void testScoreUpdateRule() {
    // Create components
    Bird bird = new Bird();
    Pipe pipe = new Pipe(100.0);
    ScoreBoard scoreBoard = new ScoreBoard();
    
    // Simulate bird passing the pipe
    pipe.setPassedBird(); // Mark pipe as passed
    
    // Update score
    scoreBoard.updateScore(pipe);
    
    // Verify score is updated correctly
    int score = scoreBoard.getScore();
    assertEquals("Score should be incremented by 1", 1, score);
  }
  
  /**
   * Helper method to check if an object is not null.
   * This is a simple utility to avoid direct null checks in tests.
   */
  private void assertNotNull(Object obj) {
    assertTrue("Object should not be null", obj != null);
  }
}