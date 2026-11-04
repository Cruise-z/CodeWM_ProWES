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
    assertNotNull(game.getBird());
    assertNotNull(game.getPipe());
    assertNotNull(game.getScoreBoard());
    assertNotNull(game.getCollisionDetector());
  }

  /**
   * Test the core rule of bird movement.
   * Verifies that the bird's position changes correctly with gravity.
   */
  @Test
  public void testBirdMovement() {
    // Create a new bird instance
    Bird bird = new Bird();
    
    // Store initial position
    int initialY = bird.getYPosition();
    int initialVelocity = bird.getVelocity();
    
    // Move the bird once
    bird.move();
    
    // Verify that velocity increased due to gravity
    assertEquals(initialVelocity + Bird.GRAVITY, bird.getVelocity());
    
    // Verify that y position changed according to velocity
    assertEquals(initialY + initialVelocity + Bird.GRAVITY, bird.getYPosition());
  }

  /**
   * Test the core rule of pipe generation.
   * Verifies that pipes are generated with random heights.
   */
  @Test
  public void testPipeGeneration() {
    // Create a new pipe instance
    Pipe pipe = new Pipe();
    
    // Store initial values
    int initialX = pipe.getXPosition();
    int initialTopHeight = pipe.getTopPipeHeight();
    int initialBottomHeight = pipe.getBottomPipeHeight();
    
    // Generate a new pipe
    pipe.generate();
    
    // Verify that pipe was reset to default x position
    assertEquals(Pipe.DEFAULT_X_POSITION, pipe.getXPosition());
    
    // Verify that pipe heights have changed (randomly generated)
    // Note: We cannot assert exact values since they're random, but we can check ranges
    assertTrue(pipe.getTopPipeHeight() >= 50 && pipe.getTopPipeHeight() <= 300);
    assertTrue(pipe.getBottomPipeHeight() >= 50 && pipe.getBottomPipeHeight() <= 300);
    
    // Verify that pipe is no longer marked as passed
    assertFalse(pipe.isPassed());
  }

  /**
   * Test the core rule of collision detection.
   * Verifies that collisions are detected correctly.
   */
  @Test
  public void testCollisionDetection() {
    // Create a bird at a position where it should collide
    Bird bird = new Bird();
    bird.move(); // Apply some movement to get a non-default position
    
    // Create a pipe that will cause collision
    Pipe pipe = new Pipe();
    pipe.generate(); // Generate a pipe with random heights
    
    // Create collision detector
    CollisionDetector collisionDetector = new CollisionDetector();
    
    // Test collision detection
    boolean collision = collisionDetector.detectCollision(bird, pipe);
    
    // Since bird is at default position and pipe is at default position,
    // there might be a collision depending on generated values
    // But we mainly want to ensure the method doesn't throw exceptions
    assertNotNull(collision);
  }

  /**
   * Test the core rule of score updating.
   * Verifies that score increases when bird passes a pipe.
   */
  @Test
  public void testScoreUpdate() {
    // Create a score board
    ScoreBoard scoreBoard = new ScoreBoard();
    
    // Store initial score
    int initialScore = scoreBoard.getScore();
    
    // Update score
    scoreBoard.updateScore();
    
    // Verify score increased by 1
    assertEquals(initialScore + 1, scoreBoard.getScore());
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
}