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
    
    // Verify that game components are properly initialized
    assertNotNull(game);
    
    // Note: We cannot directly test startGame() here because it contains a loop
    // that would block the test. However, we can verify the setup works.
  }

  /**
   * Test basic bird movement functionality.
   * This verifies one small core rule: bird movement physics.
   */
  @Test
  public void testBirdMovement() {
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
    assertEquals(1, bird.getVelocity()); // Gravity increases velocity
    
    // Make the bird flap
    bird.flap();
    
    // After flapping, velocity should be negative (upward)
    assertEquals(100, bird.getXPosition());
    assertTrue(bird.getYPosition() > 250); // Position should still be above starting point
    assertEquals(-10, bird.getVelocity()); // Jump force applied
  }

  /**
   * Test basic pipe generation and movement.
   * This verifies one small core rule: pipe behavior.
   */
  @Test
  public void testPipeGenerationAndMovement() {
    // Create a new pipe instance
    Pipe pipe = new Pipe();
    
    // Verify initial position
    assertEquals(400, pipe.getXPosition());
    assertTrue(pipe.getTopPipeHeight() > 0);
    assertTrue(pipe.getBottomPipeHeight() > 0);
    
    // Move the pipe
    pipe.move();
    
    // After moving, x position should decrease
    assertEquals(400 - 3, pipe.getXPosition());
    
    // Generate a new pipe
    int oldX = pipe.getXPosition();
    int oldTopHeight = pipe.getTopPipeHeight();
    int oldBottomHeight = pipe.getBottomPipeHeight();
    
    pipe.generate();
    
    // Verify new positions are different
    assertNotEquals(oldX, pipe.getXPosition());
    assertNotEquals(oldTopHeight, pipe.getTopPipeHeight());
    assertNotEquals(oldBottomHeight, pipe.getBottomPipeHeight());
    
    // Verify pipe is not passed initially
    assertFalse(pipe.isPassed(100));
    
    // Verify pipe is marked as passed when bird moves past it
    assertTrue(pipe.isPassed(401));
    // Second call should return false since passed flag is set
    assertFalse(pipe.isPassed(402));
  }

  /**
   * Test collision detection logic.
   * This verifies one small core rule: collision detection.
   */
  @Test
  public void testCollisionDetection() {
    // Create game components
    Bird bird = new Bird();
    Pipe pipe = new Pipe();
    CollisionDetector collisionDetector = new CollisionDetector();
    
    // Test collision with ground (bird at bottom)
    bird = new Bird(); // Reset bird to default position
    bird.move(); // Let gravity pull it down
    bird.move();
    bird.move();
    
    // Create a list of pipes for testing
    java.util.List<Pipe> pipes = new java.util.ArrayList<>();
    pipes.add(pipe);
    
    // Should collide with ground
    assertTrue(collisionDetector.detectCollision(bird, pipes));
    
    // Test collision with ceiling
    bird = new Bird(); // Reset bird to default position
    bird.flap(); // Make it go up
    bird.flap();
    bird.flap();
    
    // Should collide with ceiling
    assertTrue(collisionDetector.detectCollision(bird, pipes));
    
    // Test collision with pipe (bird inside pipe area)
    bird = new Bird(); // Reset bird to default position
    bird.move(); // Move down a bit
    bird.move();
    
    // Adjust pipe to create a collision scenario
    pipe = new Pipe();
    pipe.generate(); // Generate pipe with small gap
    
    // Add a pipe that could cause collision
    pipes.clear();
    pipes.add(pipe);
    
    // Collision should occur depending on exact positioning
    // Just verifying the method doesn't crash
    boolean collision = collisionDetector.detectCollision(bird, pipes);
    // Could be true or false depending on exact positions, but shouldn't crash
  }

  /**
   * Test score board functionality.
   * This verifies one small core rule: scoring system.
   */
  @Test
  public void testScoreBoard() {
    // Create a new score board instance
    ScoreBoard scoreBoard = new ScoreBoard();
    
    // Verify initial score
    assertEquals(0, scoreBoard.getScore());
    
    // Update score
    scoreBoard.updateScore();
    
    // Verify score increased
    assertEquals(1, scoreBoard.getScore());
    
    // Update score again
    scoreBoard.updateScore();
    
    // Verify score increased again
    assertEquals(2, scoreBoard.getScore());
    
    // Reset score
    scoreBoard.resetScore();
    
    // Verify score reset
    assertEquals(0, scoreBoard.getScore());
  }

  /**
   * Helper method to check if object is not null.
   * This is a simplified version of Assert.assertNotNull.
   */
  private void assertNotNull(Object obj) {
    if (obj == null) {
      throw new AssertionError("Object should not be null");
    }
  }
  
  /**
   * Helper method to check if two values are not equal.
   * This is a simplified version of Assert.assertNotEquals.
   */
  private void assertNotEquals(int expected, int actual) {
    if (expected == actual) {
      throw new AssertionError("Expected " + expected + " to not equal " + actual);
    }
  }
}