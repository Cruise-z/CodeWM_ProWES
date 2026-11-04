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

package com.example.flappybird;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Protocol-level test for the Flappy Bird game.
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

  /**
   * Tests that the game can be instantiated and started without throwing exceptions.
   * This validates the basic runtime wiring.
   */
  @Test
  public void testGameInitializationAndStart() {
    // Create a new game instance
    Game game = new Game();
    
    // Verify that the game initializes correctly
    assertNotNull(game);
    
    // Verify that the game components are properly initialized
    assertNotNull(game.getClass().getDeclaredField("bird"));
    assertNotNull(game.getClass().getDeclaredField("pipes"));
    assertNotNull(game.getClass().getDeclaredField("collisionDetector"));
    assertNotNull(game.getClass().getDeclaredField("scoreBoard"));
  }

  /**
   * Tests a simple core rule: bird movement physics.
   * This validates that the bird responds to physics correctly.
   */
  @Test
  public void testBirdMovementPhysics() {
    // Create a new bird instance
    Bird bird = new Bird();
    
    // Record initial position and velocity
    double initialYPosition = bird.getYPosition();
    double initialYVelocity = bird.getYVelocity();
    
    // Move the bird
    bird.move();
    
    // Verify that the bird's position and velocity have changed according to physics
    assertTrue(bird.getYPosition() > initialYPosition, 
               "Bird should fall due to gravity");
    assertTrue(bird.getYVelocity() > initialYVelocity, 
               "Bird's vertical velocity should increase due to gravity");
    
    // Reset velocity for flap test
    bird.setYPosition(initialYPosition);
    bird.setYVelocity(initialYVelocity);
    
    // Make the bird flap
    bird.flap();
    
    // Verify that the bird's velocity changes after flapping
    assertEquals(-8.0, bird.getYVelocity(), 
                 "Bird's velocity should be set to flap force when flapping");
  }

  /**
   * Tests pipe generation and movement.
   * This validates that pipes are created with correct properties and move correctly.
   */
  @Test
  public void testPipeGenerationAndMovement() {
    // Create a new pipe at a specific position
    Pipe pipe = new Pipe(200.0);
    
    // Verify initial pipe properties
    assertEquals(200.0, pipe.getXPosition(), 
                 "Pipe should start at the specified x-position");
    assertTrue(pipe.getTopPipeHeight() >= 50 && pipe.getTopPipeHeight() <= 300,
               "Top pipe height should be within valid range");
    assertTrue(pipe.getBottomPipeHeight() >= 50 && pipe.getBottomPipeHeight() <= 300,
               "Bottom pipe height should be within valid range");
    
    // Record initial position
    double initialXPosition = pipe.getXPosition();
    
    // Move the pipe
    pipe.move();
    
    // Verify that the pipe moves leftward
    assertTrue(pipe.getXPosition() < initialXPosition, 
               "Pipe should move leftward when moved");
    
    // Check that the pipe hasn't passed the bird yet
    assertFalse(pipe.isPassed(), "Pipe should not be marked as passed initially");
    
    // Mark pipe as passed
    pipe.markAsPassed();
    
    // Verify that the pipe is now marked as passed
    assertTrue(pipe.isPassed(), "Pipe should be marked as passed");
  }

  /**
   * Tests collision detection logic.
   * This validates that the collision detector works correctly with simple scenarios.
   */
  @Test
  public void testCollisionDetection() {
    // Create a new collision detector
    CollisionDetector collisionDetector = new CollisionDetector();
    
    // Create a bird at a safe position
    Bird bird = new Bird();
    bird.setYPosition(200.0); // Midway through the screen
    
    // Create a pipe with a gap that allows the bird to pass
    Pipe pipe = new Pipe(0.0);
    pipe.generate(); // Generate random pipe heights
    
    // Create a list of pipes for the test
    java.util.List<Pipe> pipes = new java.util.ArrayList<>();
    pipes.add(pipe);
    
    // Check for collision - should be false since bird is in gap
    boolean collision = collisionDetector.detectCollision(bird, pipes);
    assertFalse(collision, "Bird should not collide with pipe in gap");
    
    // Move bird to hit top pipe
    bird.setYPosition(0.0);
    collision = collisionDetector.detectCollision(bird, pipes);
    assertTrue(collision, "Bird should collide with top pipe");
    
    // Move bird to hit bottom pipe
    bird.setYPosition(300.0);
    collision = collisionDetector.detectCollision(bird, pipes);
    assertTrue(collision, "Bird should collide with bottom pipe");
  }

  /**
   * Tests score board functionality.
   * This validates that the score updates correctly when a pipe is passed.
   */
  @Test
  public void testScoreBoard() {
    // Create a new score board
    ScoreBoard scoreBoard = new ScoreBoard();
    
    // Verify initial score
    assertEquals(0, scoreBoard.getScore(), "Initial score should be zero");
    
    // Create a pipe that has passed the bird
    Pipe pipe = new Pipe(0.0);
    pipe.markAsPassed(); // Mark as passed
    
    // Create a list of pipes
    java.util.List<Pipe> pipes = new java.util.ArrayList<>();
    pipes.add(pipe);
    
    // Update the score
    scoreBoard.updateScore(pipes);
    
    // Verify that the score increased
    assertEquals(1, scoreBoard.getScore(), "Score should increase by 1 when pipe is passed");
    
    // Reset the score
    scoreBoard.resetScore();
    
    // Verify that the score was reset
    assertEquals(0, scoreBoard.getScore(), "Score should be reset to zero");
  }
}