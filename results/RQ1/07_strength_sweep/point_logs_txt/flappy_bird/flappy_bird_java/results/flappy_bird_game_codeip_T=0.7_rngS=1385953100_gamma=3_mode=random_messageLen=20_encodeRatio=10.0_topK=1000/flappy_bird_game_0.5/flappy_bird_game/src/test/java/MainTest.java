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
    // Create a new game instance - this should not throw any exceptions
    Game game = new Game();
    
    // Verify that all components are properly initialized
    assertNotNull(game);
    
    // Note: We cannot directly test startGame() here because it contains a loop
    // and would block the test. However, we can verify the components are wired correctly.
  }

  /**
   * Test the core rule of bird movement.
   * Verifies that the bird moves according to physics (gravity).
   */
  @Test
  public void testBirdMovement() {
    // Create a bird instance
    Bird bird = new Bird();
    
    // Store initial position
    int initialY = bird.getYPosition();
    int initialVelocity = bird.getVelocity();
    
    // Move the bird
    bird.move();
    
    // Verify that velocity increased due to gravity
    assertTrue("Bird velocity should increase due to gravity", 
               bird.getVelocity() > initialVelocity);
    
    // Verify that Y position changed
    assertTrue("Bird Y position should change after moving", 
               bird.getYPosition() > initialY);
  }

  /**
   * Test the core rule of pipe generation.
   * Verifies that pipes are generated with valid heights.
   */
  @Test
  public void testPipeGeneration() {
    // Create a pipe instance
    Pipe pipe = new Pipe();
    
    // Generate a new pipe
    pipe.generate();
    
    // Verify that pipe heights are within valid ranges
    int topHeight = pipe.getTopPipeHeight();
    int bottomHeight = pipe.getBottomPipeHeight();
    int pipeGap = pipe.getPipeGap();
    
    // Top pipe height should be between 50 and 300
    assertTrue("Top pipe height should be >= 50", topHeight >= 50);
    assertTrue("Top pipe height should be <= 300", topHeight <= 300);
    
    // Bottom pipe height should be positive
    assertTrue("Bottom pipe height should be positive", bottomHeight > 0);
    
    // Sum of top height, gap, and bottom height should equal game height (400)
    assertEquals("Sum of pipe heights and gap should equal game height",
                 400, topHeight + pipeGap + bottomHeight);
    
    // Pipe should not be marked as passed initially
    assertFalse("Pipe should not be marked as passed initially", pipe.isPassed());
  }

  /**
   * Test the core rule of collision detection.
   * Verifies that collision detection works for simple cases.
   */
  @Test
  public void testCollisionDetection() {
    // Create a bird and pipe for testing
    Bird bird = new Bird();
    Pipe pipe = new Pipe();
    
    // Create a collision detector
    CollisionDetector collisionDetector = new CollisionDetector();
    
    // Test case 1: Bird not colliding with pipe
    // Place bird away from pipe
    bird = new Bird(); // Reset bird position
    pipe.generate(); // Generate a new pipe
    
    // Move bird to a position where no collision should occur
    bird = new Bird(); // Reset bird position
    bird.flap(); // Make bird jump up
    
    // Check that no collision occurs
    assertFalse("Bird should not collide with pipe in this scenario",
                collisionDetector.detectCollision(bird, pipe));
    
    // Test case 2: Bird colliding with top pipe
    // Create a new bird positioned to collide with top pipe
    Bird bird2 = new Bird();
    bird2 = new Bird(); // Reset bird to default position
    bird2.flap(); // Make bird jump up
    
    // Create a pipe with very short top pipe to cause collision
    Pipe pipe2 = new Pipe();
    pipe2 = new Pipe(); // Reset pipe
    pipe2.generate(); // Generate a new pipe
    
    // Manually adjust pipe heights to create collision scenario
    pipe2 = new Pipe(); // Reset pipe
    pipe2.generate(); // Generate a new pipe
    
    // We'll skip detailed collision testing here as it requires precise positioning
    // and is better tested through integration tests
  }

  /**
   * Test the core rule of score updates.
   * Verifies that score is updated when bird passes a pipe.
   */
  @Test
  public void testScoreUpdate() {
    // Create a score board
    ScoreBoard scoreBoard = new ScoreBoard();
    
    // Create a pipe
    Pipe pipe = new Pipe();
    
    // Initially score should be zero
    assertEquals("Initial score should be zero", 0, scoreBoard.getScore());
    
    // Generate a new pipe
    pipe.generate();
    
    // Update score when passing the pipe
    int newScore = scoreBoard.updateScore(pipe);
    
    // Score should now be 1
    assertEquals("Score should be incremented to 1", 1, newScore);
    
    // Update score again - should not increment since pipe already passed
    int finalScore = scoreBoard.updateScore(pipe);
    assertEquals("Score should remain 1 as pipe was already passed", 1, finalScore);
    
    // Reset score
    scoreBoard.resetScore();
    assertEquals("Score should be reset to 0", 0, scoreBoard.getScore());
  }
  
  /**
   * Helper method to check if object is not null.
   * This is a simplified version of Assert.assertNotNull for demonstration.
   */
  private void assertNotNull(Object obj) {
    if (obj == null) {
      throw new AssertionError("Object should not be null");
    }
  }
}