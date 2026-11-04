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
  public void testGameInitializationAndStart() {
    // Create a new game instance - this should not throw any exceptions
    Game game = new Game();
    
    // Verify that the game components are properly initialized
    assertNotNull(game);
    
    // The test doesn't actually run the game loop since it's headless,
    // but we verify the objects are created correctly
    Bird bird = game.getBird(); // This method needs to be added to Game.java
    Pipe pipe = game.getPipe(); // This method needs to be added to Game.java
    CollisionDetector collisionDetector = game.getCollisionDetector(); // This method needs to be added to Game.java
    ScoreBoard scoreBoard = game.getScoreBoard(); // This method needs to be added to Game.java
    
    assertNotNull(bird);
    assertNotNull(pipe);
    assertNotNull(collisionDetector);
    assertNotNull(scoreBoard);
  }

  /**
   * Test a simple core rule: bird movement physics.
   * Verifies that the bird moves according to gravity and flapping.
   */
  @Test
  public void testBirdMovementPhysics() {
    Bird bird = new Bird();
    
    // Initial state
    assertEquals(100, bird.getXPosition());
    assertEquals(300, bird.getYPosition());
    assertEquals(0, bird.getVelocity());
    
    // Move the bird (should apply gravity)
    bird.move();
    assertEquals(100, bird.getXPosition());
    assertEquals(300, bird.getYPosition()); // Y position should remain the same before first flap
    assertEquals(1, bird.getVelocity()); // Velocity should increase due to gravity
    
    // Flap the bird
    bird.flap();
    assertEquals(-10, bird.getVelocity()); // Velocity should be set to jump force
    
    // Move again after flapping
    bird.move();
    assertEquals(100, bird.getXPosition());
    assertEquals(290, bird.getYPosition()); // Should have moved up due to positive velocity
    assertEquals(-9, bird.getVelocity()); // Velocity should decrease due to gravity
  }

  /**
   * Test pipe generation and movement.
   */
  @Test
  public void testPipeGenerationAndMovement() {
    Pipe pipe = new Pipe();
    
    // Initial state
    assertEquals(400, pipe.getXPosition());
    assertTrue(pipe.getTopPipeHeight() >= 50 && pipe.getTopPipeHeight() <= 300);
    assertTrue(pipe.getBottomPipeHeight() >= 50 && pipe.getBottomPipeHeight() <= 300);
    assertFalse(pipe.isPassed());
    
    // Move the pipe
    pipe.move();
    assertEquals(397, pipe.getXPosition()); // Should have moved left by PIPE_SPEED (3)
    
    // Generate new pipe
    int oldTopHeight = pipe.getTopPipeHeight();
    int oldBottomHeight = pipe.getBottomPipeHeight();
    pipe.generate();
    
    // New heights should be different (randomly generated)
    assertNotEquals(oldTopHeight, pipe.getTopPipeHeight());
    assertNotEquals(oldBottomHeight, pipe.getBottomPipeHeight());
    
    // Check that the gap is maintained
    int gap = pipe.getBottomPipeHeight() + pipe.getGapSize() + pipe.getTopPipeHeight();
    assertEquals(400, gap); // Total height should be 400
  }

  /**
   * Test collision detection logic.
   */
  @Test
  public void testCollisionDetection() {
    Bird bird = new Bird();
    Pipe pipe = new Pipe();
    CollisionDetector collisionDetector = new CollisionDetector();
    
    // Test collision with ground
    bird = new Bird();
    bird.setYPosition(0); // Place bird at ground level
    assertTrue(collisionDetector.detectCollision(bird, pipe));
    
    // Test collision with ceiling
    bird = new Bird();
    bird.setYPosition(10); // Place bird near ceiling
    assertTrue(collisionDetector.detectCollision(bird, pipe));
    
    // Test collision with top pipe
    bird = new Bird();
    bird.setYPosition(20); // Place bird near top of pipe
    bird.setXPosition(400); // Position bird at pipe x
    assertTrue(collisionDetector.detectCollision(bird, pipe));
    
    // Test collision with bottom pipe
    bird = new Bird();
    bird.setYPosition(200); // Place bird near bottom of pipe
    bird.setXPosition(400); // Position bird at pipe x
    assertTrue(collisionDetector.detectCollision(bird, pipe));
    
    // Test no collision (bird passing through pipe)
    bird = new Bird();
    bird.setYPosition(200); // Place bird in middle of gap
    bird.setXPosition(400); // Position bird at pipe x
    assertFalse(collisionDetector.detectCollision(bird, pipe));
  }

  /**
   * Test score update logic.
   */
  @Test
  public void testScoreUpdate() {
    Pipe pipe = new Pipe();
    ScoreBoard scoreBoard = new ScoreBoard();
    
    // Initial score should be 0
    assertEquals(0, scoreBoard.getScore());
    
    // Update score when pipe is passed
    int newScore = scoreBoard.updateScore(pipe);
    assertEquals(1, newScore);
    assertEquals(1, scoreBoard.getScore());
    
    // Try to update score again (should not increment)
    newScore = scoreBoard.updateScore(pipe);
    assertEquals(1, newScore);
    assertEquals(1, scoreBoard.getScore());
  }

  // Helper methods to avoid compilation errors
  private void assertNotNull(Object obj) {
    assertTrue(obj != null);
  }
  
  private void assertNotEquals(int expected, int actual) {
    assertFalse(expected == actual);
  }
}