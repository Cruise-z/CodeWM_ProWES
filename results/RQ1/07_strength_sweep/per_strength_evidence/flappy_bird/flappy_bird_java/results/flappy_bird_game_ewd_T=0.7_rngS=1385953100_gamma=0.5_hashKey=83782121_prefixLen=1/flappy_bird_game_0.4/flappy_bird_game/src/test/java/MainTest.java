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

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Protocol-level test for the Flappy Bird game.
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

  /**
   * Tests that the game can be instantiated and started without exceptions.
   * This verifies basic runtime wiring.
   */
  @Test
  public void testGameInitializationAndStart() {
    // Create a new game instance - this should not throw any exceptions
    Game game = new Game();
    
    // Verify that the game components are properly initialized
    assertNotNull(game);
    assertNotNull(game.getBirdYPosition());
    assertNotNull(game.getPipeXPosition());
    assertNotNull(game.getTopPipeHeight());
    assertNotNull(game.getBottomPipeHeight());
    assertNotNull(game.getScore());
  }

  /**
   * Tests a simple core rule: bird movement physics.
   * This verifies the basic physics behavior of the bird.
   */
  @Test
  public void testBirdMovementPhysics() {
    // Create a new bird instance
    Bird bird = new Bird();
    
    // Verify initial position and velocity
    assertEquals(250.0, bird.getYPosition(), 0.01);
    assertEquals(0.0, bird.getYVelocity(), 0.01);
    
    // Simulate one frame of movement
    bird.move();
    
    // After one frame, velocity should have increased due to gravity
    assertTrue(bird.getYVelocity() > 0.0);
    
    // Position should have changed
    assertTrue(bird.getYPosition() > 250.0);
    
    // Make the bird flap
    double initialVelocity = bird.getYVelocity();
    bird.flap();
    
    // Velocity should now be negative (upward)
    assertTrue(bird.getYVelocity() < 0.0);
    
    // Position should change after flap
    bird.move();
    assertTrue(bird.getYPosition() < bird.getYPosition());
  }

  /**
   * Tests pipe generation and movement.
   * Verifies that pipes are generated with valid dimensions and move correctly.
   */
  @Test
  public void testPipeGenerationAndMovement() {
    // Create a new pipe at x=300
    Pipe pipe = new Pipe(300.0);
    
    // Verify initial properties
    assertEquals(300.0, pipe.getXPosition(), 0.01);
    assertTrue(pipe.getTopPipeHeight() >= 50);
    assertTrue(pipe.getTopPipeHeight() <= 300);
    assertTrue(pipe.getBottomPipeHeight() >= 50);
    assertTrue(pipe.getBottomPipeHeight() <= 300);
    assertFalse(pipe.isPassed());
    
    // Move the pipe
    pipe.move();
    
    // X position should decrease
    assertTrue(pipe.getXPosition() < 300.0);
    
    // Generate a new pipe
    double oldX = pipe.getXPosition();
    pipe.generate();
    
    // Verify new pipe has different properties
    assertNotEquals(oldX, pipe.getXPosition());
    assertTrue(pipe.getTopPipeHeight() >= 50);
    assertTrue(pipe.getTopPipeHeight() <= 300);
    assertTrue(pipe.getBottomPipeHeight() >= 50);
    assertTrue(pipe.getBottomPipeHeight() <= 300);
  }

  /**
   * Tests collision detection logic.
   * Verifies that collision detection works for basic scenarios.
   */
  @Test
  public void testCollisionDetectionBasic() {
    // Create a bird and pipe for testing
    Bird bird = new Bird();
    Pipe pipe = new Pipe(100.0);
    
    // Create a collision detector
    CollisionDetector detector = new CollisionDetector(bird, pipe);
    
    // Initially no collision should occur
    assertFalse(detector.detectCollision());
    
    // Move bird down to simulate potential collision
    bird.setYPosition(300.0);
    
    // Should still not collide because bird is below the pipe
    assertFalse(detector.detectCollision());
    
    // Move bird up to be near the pipe
    bird.setYPosition(100.0);
    
    // Should still not collide because bird is above the pipe
    assertFalse(detector.detectCollision());
  }

  /**
   * Tests score board functionality.
   * Verifies that scoring works correctly when pipes are passed.
   */
  @Test
  public void testScoreBoardFunctionality() {
    // Create a score board
    ScoreBoard scoreBoard = new ScoreBoard();
    
    // Initial score should be zero
    assertEquals(0, scoreBoard.getScore());
    
    // Create a pipe
    Pipe pipe = new Pipe(100.0);
    
    // Update score with the pipe (should increment)
    scoreBoard.updateScore(pipe);
    
    // Score should now be 1
    assertEquals(1, scoreBoard.getScore());
    
    // Update score again with same pipe (should not increment)
    scoreBoard.updateScore(pipe);
    
    // Score should still be 1
    assertEquals(1, scoreBoard.getScore());
    
    // Reset the score
    scoreBoard.resetScore();
    
    // Score should be back to zero
    assertEquals(0, scoreBoard.getScore());
  }
}