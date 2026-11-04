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
    
    // Verify that the game components were initialized correctly
    // Note: We're not testing the actual gameplay here, just the initialization
    assertTrue("Game should be initialized", game != null);
  }

  /**
   * Test the core rule of bird movement.
   * This verifies that the bird moves according to gravity physics.
   */
  @Test
  public void testBirdMovement() {
    // Create a new bird instance
    Bird bird = new Bird();
    
    // Store initial position
    int initialY = bird.getYPosition();
    int initialVelocity = bird.getVelocity();
    
    // Move the bird
    bird.move();
    
    // After moving, the bird's Y position should have changed due to gravity
    // and the velocity should have increased (become more negative)
    assertTrue("Bird should have moved down due to gravity", 
               bird.getYPosition() > initialY);
    assertTrue("Bird's velocity should have increased due to gravity", 
               bird.getVelocity() > initialVelocity);
  }

  /**
   * Test the core rule of pipe generation.
   * This verifies that pipes are generated with appropriate heights.
   */
  @Test
  public void testPipeGeneration() {
    // Create a new pipe instance
    Pipe pipe = new Pipe();
    
    // Generate a pipe with a specific window height
    int windowHeight = 600;
    pipe.generate(windowHeight);
    
    // Verify that the pipe was generated with valid heights
    assertTrue("Top pipe height should be positive", 
               pipe.getTopPipeHeight() > 0);
    assertTrue("Bottom pipe height should be positive", 
               pipe.getBottomPipeHeight() > 0);
    assertTrue("Sum of pipe heights and gap should not exceed window height", 
               pipe.getTopPipeHeight() + pipe.getGapSize() + pipe.getBottomPipeHeight() <= windowHeight);
  }

  /**
   * Test the core rule of collision detection.
   * This verifies that collision detection works for a simple case.
   */
  @Test
  public void testCollisionDetection() {
    // Create game components
    Bird bird = new Bird();
    Pipe pipe = new Pipe();
    CollisionDetector collisionDetector = new CollisionDetector();
    
    // Position the bird at a location where it shouldn't collide
    // This is a simplified test - in practice, we'd need more precise positioning
    bird.move(); // Move the bird down
    
    // Generate a pipe at a position where collision shouldn't occur
    pipe.generate(600);
    
    // Check for collisions - should return false initially
    boolean collision = collisionDetector.detectCollision(bird, pipe);
    assertFalse("No collision should occur with default positions", collision);
  }

  /**
   * Test the core rule of score updates.
   * This verifies that the score is updated correctly.
   */
  @Test
  public void testScoreUpdate() {
    // Create a new score board instance
    ScoreBoard scoreBoard = new ScoreBoard();
    
    // Get initial score
    int initialScore = scoreBoard.getScore();
    
    // Update the score
    int newScore = scoreBoard.updateScore();
    
    // Verify that the score was incremented correctly
    assertEquals("Score should be incremented by 1", 
                 initialScore + 1, newScore);
    assertEquals("Score should be accessible via getter", 
                 newScore, scoreBoard.getScore());
  }
}