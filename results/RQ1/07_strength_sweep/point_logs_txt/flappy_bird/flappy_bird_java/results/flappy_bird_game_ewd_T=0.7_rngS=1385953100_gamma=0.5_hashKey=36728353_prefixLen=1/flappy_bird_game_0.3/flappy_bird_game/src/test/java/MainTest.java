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
    
    // Verify that the game components are properly initialized
    assertNotNull(game.getBird());
    assertNotNull(game.getPipes());
    assertNotNull(game);
  }

  /**
   * Test the core rule of bird movement.
   * Verifies that the bird moves correctly with gravity applied.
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
    
    // Verify that gravity was applied (velocity should increase)
    assertTrue("Bird velocity should increase due to gravity", 
        bird.getVelocity() > initialVelocity);
    
    // Verify that position changed accordingly
    assertTrue("Bird should move downward due to gravity", 
        bird.getYPosition() > initialY);
  }

  /**
   * Test the core rule of pipe generation and movement.
   * Verifies that pipes are generated and move correctly.
   */
  @Test
  public void testPipeGenerationAndMovement() {
    // Create a new pipe at x=400
    Pipe pipe = new Pipe(400);
    
    // Store initial position
    int initialX = pipe.getXPosition();
    
    // Move the pipe
    pipe.move();
    
    // Verify that pipe moved leftward
    assertTrue("Pipe should move leftward", pipe.getXPosition() < initialX);
    
    // Verify that pipe is not off screen yet
    assertFalse("Pipe should not be off screen after one move", pipe.isOffScreen());
  }

  /**
   * Test the core rule of collision detection.
   * Verifies that collision is detected correctly.
   */
  @Test
  public void testCollisionDetection() {
    // Create a game instance
    Game game = new Game();
    
    // Get the bird and pipes
    Bird bird = game.getBird();
    Pipe[] pipes = game.getPipes();
    
    // Create a pipe that will cause collision (place it at bird's position)
    Pipe collisionPipe = new Pipe(bird.getXPosition());
    
    // Place the pipe so that it will definitely collide with the bird
    collisionPipe = new Pipe(bird.getXPosition());
    collisionPipe.setPassedBird(false);
    
    // Add the collision pipe to the array
    pipes[0] = collisionPipe;
    
    // Test collision detection
    boolean collisionDetected = game.getCollisionDetector().detectCollision(bird, pipes);
    
    // Verify that collision was detected
    assertTrue("Collision should be detected when bird hits pipe", collisionDetected);
  }

  /**
   * Test the core rule of score updates.
   * Verifies that score is updated correctly when bird passes a pipe.
   */
  @Test
  public void testScoreUpdate() {
    // Create a new scoreboard
    ScoreBoard scoreBoard = new ScoreBoard();
    
    // Initial score should be zero
    assertEquals("Initial score should be zero", 0, scoreBoard.getScore());
    
    // Update score (bird passes a pipe)
    scoreBoard.updateScore(true);
    
    // Verify that score increased
    assertEquals("Score should be incremented after passing a pipe", 1, scoreBoard.getScore());
    
    // Reset score
    scoreBoard.resetScore();
    
    // Verify that score is back to zero
    assertEquals("Score should be reset to zero", 0, scoreBoard.getScore());
  }

  /**
   * Helper method to check if object is not null.
   * This avoids needing to import additional libraries for simple assertions.
   */
  private void assertNotNull(Object obj) {
    if (obj == null) {
      throw new AssertionError("Object should not be null");
    }
  }
}