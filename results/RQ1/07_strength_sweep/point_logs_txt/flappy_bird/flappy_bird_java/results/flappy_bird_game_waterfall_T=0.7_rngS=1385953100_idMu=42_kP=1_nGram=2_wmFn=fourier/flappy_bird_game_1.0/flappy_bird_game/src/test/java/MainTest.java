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
 * Tests basic runtime wiring and one small core rule.
 */
public class MainTest {

  /**
   * Test that the game can be instantiated and started without throwing exceptions.
   * This verifies basic runtime wiring.
   */
  @Test
  public void testGameInstantiationAndStart() {
    // Create game instance - this should not throw any exceptions
    Game game = new Game();
    
    // Verify game components are properly initialized
    assertNotNull(game);
    assertNotNull(game.getBird());
    assertNotNull(game.getPipe());
    
    // Test that we can access the score (even if it's 0 initially)
    int initialScore = game.getScore();
    assertEquals(0, initialScore);
  }

  /**
   * Test a simple core rule: bird movement.
   * Verifies that the bird moves correctly when flap is called.
   */
  @Test
  public void testBirdMovement() {
    // Create a bird instance
    Bird bird = new Bird();
    
    // Record initial position
    int initialY = bird.getYPosition();
    int initialVelocity = bird.getVelocity();
    
    // Call flap to make bird move upward
    bird.flap();
    
    // Verify velocity changed
    assertEquals(-10, bird.getVelocity());
    
    // Move the bird to see position change
    bird.move();
    
    // Position should have changed due to velocity and gravity
    assertTrue(bird.getYPosition() < initialY);
  }

  /**
   * Test a simple core rule: pipe generation.
   * Verifies that pipes are generated with proper heights.
   */
  @Test
  public void testPipeGeneration() {
    // Create a pipe instance
    Pipe pipe = new Pipe();
    
    // Record initial state
    int initialX = pipe.getXPosition();
    int initialTopHeight = pipe.getTopPipeHeight();
    int initialBottomHeight = pipe.getBottomPipeHeight();
    
    // Generate a new pipe
    pipe.generate();
    
    // Verify pipe was regenerated at correct position
    assertEquals(400, pipe.getXPosition());
    
    // Verify heights are valid (top height should be between 50 and 300)
    assertTrue(pipe.getTopPipeHeight() >= 50);
    assertTrue(pipe.getTopPipeHeight() <= 300);
    
    // Verify gap is maintained
    assertEquals(150, pipe.getGap());
    
    // Verify bottom height calculation is correct
    assertEquals(400 - pipe.getTopPipeHeight() - pipe.getGap(), pipe.getBottomPipeHeight());
  }

  /**
   * Test a simple core rule: collision detection.
   * Verifies that collision detection works for a basic case.
   */
  @Test
  public void testCollisionDetection() {
    // Create game components
    Bird bird = new Bird();
    Pipe pipe = new Pipe();
    
    // Place bird at a position that should not collide
    bird = new Bird(); // Reset to default position
    bird.move(); // Move once to get some velocity
    
    // Generate a pipe with a large enough gap
    pipe.generate();
    
    // Test that no collision occurs with normal setup
    CollisionDetector detector = new CollisionDetector();
    assertFalse(detector.detectCollision(bird, pipe));
  }

  /**
   * Test a simple core rule: scoring.
   * Verifies that score updates correctly when bird passes a pipe.
   */
  @Test
  public void testScoreUpdate() {
    // Create game components
    ScoreBoard scoreBoard = new ScoreBoard();
    Pipe pipe = new Pipe();
    
    // Initial score should be 0
    assertEquals(0, scoreBoard.getScore());
    
    // Update score
    scoreBoard.updateScore();
    
    // Score should now be 1
    assertEquals(1, scoreBoard.getScore());
    
    // Reset score
    scoreBoard.resetScore();
    
    // Score should be back to 0
    assertEquals(0, scoreBoard.getScore());
  }

  /**
   * Helper method to check if object is not null.
   * This avoids using Assert.notNull which might not be available in all junit versions.
   */
  private void assertNotNull(Object obj) {
    assertTrue("Object should not be null", obj != null);
  }
}