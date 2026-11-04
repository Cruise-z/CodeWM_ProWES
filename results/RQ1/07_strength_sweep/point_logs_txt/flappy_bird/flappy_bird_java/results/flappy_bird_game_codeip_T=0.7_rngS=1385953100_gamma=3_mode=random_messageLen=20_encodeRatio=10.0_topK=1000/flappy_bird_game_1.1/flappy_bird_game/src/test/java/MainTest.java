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
    assertNotNull(game.bird);
    assertNotNull(game.pipe);
    assertNotNull(game.collisionDetector);
    assertNotNull(game.scoreBoard);
    
    // Verify initial game state
    assertFalse(game.isGameOver());
    assertFalse(game.gameStarted);
  }

  /**
   * Test the core rule of bird movement and gravity.
   * This verifies the basic physics behavior of the bird.
   */
  @Test
  public void testBirdMovementPhysics() {
    // Create a new bird instance
    Bird bird = new Bird();
    
    // Verify initial state
    assertEquals(Bird.class.getDeclaredFields().length, 3); // yPosition, velocity, and constants
    
    // Get initial position and velocity
    double initialY = bird.getYPosition();
    double initialVelocity = bird.getVelocity();
    
    // Move the bird once
    bird.move();
    
    // Verify that velocity changed due to gravity
    assertTrue("Velocity should increase due to gravity", bird.getVelocity() > initialVelocity);
    
    // Verify that position changed based on velocity
    assertTrue("Y position should change after moving", bird.getYPosition() > initialY);
    
    // Make the bird flap
    bird.flap();
    
    // Verify that velocity is now negative (upward motion)
    assertTrue("After flap, velocity should be negative", bird.getVelocity() < 0);
  }

  /**
   * Test the core rule of pipe generation and movement.
   * This verifies that pipes are generated with proper constraints.
   */
  @Test
  public void testPipeGenerationAndMovement() {
    // Create a new pipe instance
    Pipe pipe = new Pipe();
    
    // Verify initial state
    assertEquals(Pipe.class.getDeclaredFields().length, 7); // xPosition, topPipeHeight, bottomPipeHeight, and constants
    
    // Get initial position
    double initialX = pipe.getXPosition();
    
    // Move the pipe once
    pipe.move();
    
    // Verify that the pipe moved to the left
    assertTrue("Pipe should move to the left", pipe.getXPosition() < initialX);
    
    // Generate a new pipe
    pipe.generate();
    
    // Verify that the pipe was reset to the initial x position
    assertEquals("Pipe should be reset to initial x position", Pipe.class.getDeclaredField("INITIAL_X_POSITION").getDouble(null), pipe.getXPosition(), 0.01);
  }

  /**
   * Test the core rule of collision detection.
   * This verifies the basic collision detection logic.
   */
  @Test
  public void testCollisionDetectionBasic() {
    // Create game components
    Bird bird = new Bird();
    Pipe pipe = new Pipe();
    CollisionDetector collisionDetector = new CollisionDetector();
    
    // Verify that no collision occurs initially
    assertFalse("No collision should occur initially", collisionDetector.detectCollision(bird, pipe));
  }

  /**
   * Test the core rule of score updating.
   * This verifies that the score increments correctly.
   */
  @Test
  public void testScoreUpdate() {
    // Create a score board
    ScoreBoard scoreBoard = new ScoreBoard();
    
    // Verify initial score
    assertEquals("Initial score should be zero", 0, scoreBoard.getScore());
    
    // Update the score
    int newScore = scoreBoard.updateScore();
    
    // Verify that score increased correctly
    assertEquals("Score should increment by 1", 1, newScore);
    assertEquals("Score should be 1 after one update", 1, scoreBoard.getScore());
  }

  /**
   * Helper method to verify non-null objects.
   * This is needed because JUnit 4 doesn't have assertNotNull by default.
   */
  private void assertNotNull(Object obj) {
    assertTrue("Object should not be null", obj != null);
  }
}