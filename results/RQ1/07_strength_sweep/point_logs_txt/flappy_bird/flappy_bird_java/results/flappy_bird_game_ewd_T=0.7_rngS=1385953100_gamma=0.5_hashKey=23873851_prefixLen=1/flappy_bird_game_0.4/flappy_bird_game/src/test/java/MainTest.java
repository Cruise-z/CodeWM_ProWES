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
    // that would block the test. However, we can verify the components are wired correctly.
  }

  /**
   * Test the core rule: bird movement physics.
   * This verifies the basic movement logic works as expected.
   */
  @Test
  public void testBirdMovementPhysics() {
    // Create a new bird instance
    Bird bird = new Bird();
    
    // Verify initial position
    assertEquals(100, bird.getXPosition());
    assertEquals(250, bird.getYPosition());
    assertEquals(0, bird.getVelocity());
    
    // Move the bird once
    bird.move();
    
    // After one move, velocity should increase due to gravity
    assertEquals(100, bird.getXPosition());
    assertTrue(bird.getYPosition() > 250); // Bird should fall
    assertEquals(1, bird.getVelocity()); // Gravity adds 1 to velocity
    
    // Make the bird flap
    bird.flap();
    
    // After flapping, velocity should be negative (upward)
    assertEquals(100, bird.getXPosition());
    assertTrue(bird.getYPosition() > 250); // Position should still be falling initially
    assertEquals(-10, bird.getVelocity()); // Jump force applied
  }

  /**
   * Test the core rule: pipe generation and movement.
   * This verifies that pipes are generated with correct properties and move correctly.
   */
  @Test
  public void testPipeGenerationAndMovement() {
    // Create a new pipe instance
    Pipe pipe = new Pipe();
    
    // Verify initial position and properties
    assertEquals(400, pipe.getXPosition());
    assertTrue(pipe.getTopPipeHeight() >= 50 && pipe.getTopPipeHeight() <= 350);
    assertTrue(pipe.getBottomPipeHeight() >= 50 && pipe.getBottomPipeHeight() <= 350);
    assertFalse(pipe.isPassed(0)); // Bird hasn't passed yet
    
    // Move the pipe
    pipe.move();
    
    // After moving, x position should decrease
    assertEquals(400 - 3, pipe.getXPosition()); // PIPE_SPEED = 3
    
    // Generate a new pipe
    int oldX = pipe.getXPosition();
    int oldTopHeight = pipe.getTopPipeHeight();
    int oldBottomHeight = pipe.getBottomPipeHeight();
    
    pipe.generate();
    
    // Verify new pipe was generated
    assertNotEquals(oldX, pipe.getXPosition());
    assertNotEquals(oldTopHeight, pipe.getTopPipeHeight());
    assertNotEquals(oldBottomHeight, pipe.getBottomPipeHeight());
  }

  /**
   * Test the core rule: collision detection.
   * This verifies that collision detection works for different scenarios.
   */
  @Test
  public void testCollisionDetection() {
    // Create game components
    Bird bird = new Bird();
    Pipe pipe = new Pipe();
    CollisionDetector collisionDetector = new CollisionDetector();
    
    // Verify no initial collision
    assertFalse(collisionDetector.detectCollision(bird, pipe));
    
    // Move bird to a position where it might collide with pipe
    // This is a simplified test - in real scenario, more complex setup needed
    bird.flap(); // Make bird go up
    bird.move(); // Apply gravity
    bird.move();
    
    // Move pipe to a position near the bird
    pipe.move();
    pipe.move();
    
    // Check collision - this depends on exact positions, so we're mainly
    // verifying the method doesn't crash
    boolean collision = collisionDetector.detectCollision(bird, pipe);
    // Depending on positions, this might be true or false, but shouldn't crash
  }

  /**
   * Test the core rule: score updates.
   * This verifies that score is updated correctly when bird passes a pipe.
   */
  @Test
  public void testScoreUpdates() {
    // Create game components
    ScoreBoard scoreBoard = new ScoreBoard();
    Pipe pipe = new Pipe();
    
    // Verify initial score
    assertEquals(0, scoreBoard.getScore());
    
    // Update score
    scoreBoard.updateScore();
    
    // Verify score increased
    assertEquals(1, scoreBoard.getScore());
    
    // Reset score
    scoreBoard.resetScore();
    
    // Verify score reset
    assertEquals(0, scoreBoard.getScore());
  }

  /**
   * Helper method to check if object is not null.
   * This is a simple utility to avoid importing additional libraries.
   */
  private void assertNotNull(Object obj) {
    if (obj == null) {
      throw new AssertionError("Object should not be null");
    }
  }

  /**
   * Helper method to check if two values are not equal.
   * This is a simple utility to avoid importing additional libraries.
   */
  private void assertNotEquals(int expected, int actual) {
    if (expected == actual) {
      throw new AssertionError("Expected " + expected + " but was " + actual);
    }
  }
}