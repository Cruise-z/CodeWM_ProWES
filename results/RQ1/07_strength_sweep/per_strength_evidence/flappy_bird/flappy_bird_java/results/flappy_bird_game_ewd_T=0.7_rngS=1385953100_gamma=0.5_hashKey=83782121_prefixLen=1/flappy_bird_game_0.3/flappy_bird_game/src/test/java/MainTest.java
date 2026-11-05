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
    assertNotNull(game.getPipes());
    assertNotNull(game.getBirdYPosition());
    assertEquals(0, game.getScore());
  }

  /**
   * Tests the core rule of pipe generation and movement.
   * This verifies one small core rule functionality.
   */
  @Test
  public void testPipeGenerationAndMovement() {
    // Create a new pipe at initial position
    Pipe pipe = new Pipe(400.0);
    
    // Verify initial pipe properties
    assertEquals(400.0, pipe.getXPosition(), 0.01);
    assertTrue(pipe.getTopPipeHeight() >= 50 && pipe.getTopPipeHeight() <= 300);
    assertTrue(pipe.getBottomPipeHeight() >= 50 && pipe.getBottomPipeHeight() <= 300);
    
    // Move the pipe
    pipe.move();
    
    // Verify pipe moved correctly
    assertEquals(400.0 - 3.0, pipe.getXPosition(), 0.01);
    
    // Generate a new pipe with different heights
    pipe.generate();
    
    // Verify new pipe heights are within valid range
    assertTrue(pipe.getTopPipeHeight() >= 50 && pipe.getTopPipeHeight() <= 300);
    assertTrue(pipe.getBottomPipeHeight() >= 50 && pipe.getBottomPipeHeight() <= 300);
  }

  /**
   * Tests the core rule of bird movement and physics.
   * This verifies one small core rule functionality.
   */
  @Test
  public void testBirdMovement() {
    // Create a new bird
    Bird bird = new Bird();
    
    // Verify initial bird position and velocity
    assertEquals(250.0, bird.getYPosition(), 0.01);
    assertEquals(0.0, bird.getYVelocity(), 0.01);
    
    // Make the bird flap
    bird.flap();
    
    // Verify bird velocity after flap
    assertEquals(-8.0, bird.getYVelocity(), 0.01);
    
    // Move the bird
    bird.move();
    
    // Verify bird position after one movement step
    assertEquals(250.0 + (-8.0), bird.getYPosition(), 0.01);
    assertEquals(-8.0 + 0.5, bird.getYVelocity(), 0.01);
  }

  /**
   * Tests the core rule of collision detection.
   * This verifies one small core rule functionality.
   */
  @Test
  public void testCollisionDetection() {
    // Create a game instance
    Game game = new Game();
    
    // Create a bird and a pipe
    Bird bird = new Bird();
    Pipe pipe = new Pipe(50.0);
    
    // Create a collision detector
    CollisionDetector collisionDetector = new CollisionDetector();
    
    // Verify no collision initially
    assertFalse(collisionDetector.detectGroundOrCeilingCollision(bird));
    assertFalse(collisionDetector.detectPipeCollision(bird, pipe));
    
    // Move bird to ground level to trigger ground collision
    bird.setYPosition(380.0); // Close to ground level
    assertTrue(collisionDetector.detectGroundOrCeilingCollision(bird));
    
    // Reset bird position
    bird.setYPosition(250.0);
    
    // Move bird to ceiling level to trigger ceiling collision
    bird.setYPosition(5.0); // Close to ceiling level
    assertTrue(collisionDetector.detectGroundOrCeilingCollision(bird));
  }

  /**
   * Tests the core rule of score updates.
   * This verifies one small core rule functionality.
   */
  @Test
  public void testScoreUpdate() {
    // Create a scoreboard
    ScoreBoard scoreBoard = new ScoreBoard();
    
    // Create a pipe
    Pipe pipe = new Pipe(50.0);
    
    // Verify initial score
    assertEquals(0, scoreBoard.getScore());
    
    // Update score for passing a pipe
    scoreBoard.updateScore(pipe);
    
    // Verify score increased
    assertEquals(1, scoreBoard.getScore());
    
    // Try to update score again (should not increase)
    scoreBoard.updateScore(pipe);
    assertEquals(1, scoreBoard.getScore());
    
    // Reset score
    scoreBoard.resetScore();
    assertEquals(0, scoreBoard.getScore());
  }
}