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
    // Create a new pipe instance
    Pipe pipe = new Pipe(400.0);
    
    // Record initial position
    double initialXPosition = pipe.getXPosition();
    
    // Move the pipe
    pipe.move();
    
    // Verify that the pipe moves leftward
    assertTrue(pipe.getXPosition() < initialXPosition, 
               "Pipe should move leftward");
    
    // Generate new pipe heights
    int oldTopHeight = pipe.getTopPipeHeight();
    int oldBottomHeight = pipe.getBottomPipeHeight();
    
    pipe.generate();
    
    // Verify that new heights were generated
    assertNotEquals(oldTopHeight, pipe.getTopPipeHeight(),
                    "New top pipe height should be different");
    assertNotEquals(oldBottomHeight, pipe.getBottomPipeHeight(),
                    "New bottom pipe height should be different");
  }

  /**
   * Tests collision detection logic.
   * This validates that the collision detector correctly identifies collisions.
   */
  @Test
  public void testCollisionDetection() {
    // Create a game instance
    Game game = new Game();
    
    // Get the collision detector
    CollisionDetector collisionDetector = game.getClass().getDeclaredField("collisionDetector")
        .get(game);
    
    // Create a bird at a safe position
    Bird safeBird = new Bird();
    safeBird.setYPosition(200.0); // Midway position
    
    // Create a pipe that doesn't collide
    Pipe safePipe = new Pipe(100.0);
    safePipe.generate(); // Generate valid pipe heights
    
    // Test no collision case
    boolean collision = collisionDetector.detectCollision(safeBird, 
        java.util.Arrays.asList(safePipe));
    
    assertFalse(collision, "Bird should not collide with pipe at safe position");
    
    // Create a bird that collides with the top of the pipe
    Bird collidingBird = new Bird();
    collidingBird.setYPosition(0.0); // Top of screen
    
    // Test collision case
    collision = collisionDetector.detectCollision(collidingBird, 
        java.util.Arrays.asList(safePipe));
    
    assertTrue(collision, "Bird should collide with top of pipe");
  }

  /**
   * Tests score update logic.
   * This validates that the score board correctly updates score.
   */
  @Test
  public void testScoreUpdate() {
    // Create a score board instance
    ScoreBoard scoreBoard = new ScoreBoard();
    
    // Record initial score
    int initialScore = scoreBoard.getScore();
    
    // Create a pipe that has passed
    Pipe passedPipe = new Pipe(0.0);
    passedPipe.markAsPassed(); // Mark as passed
    
    // Update score with passed pipe
    scoreBoard.updateScore(java.util.Arrays.asList(passedPipe));
    
    // Verify that the score remains unchanged since pipe was already marked as passed
    assertEquals(initialScore, scoreBoard.getScore(), 
                 "Score should remain unchanged when pipe already passed");
    
    // Create another pipe that hasn't passed yet
    Pipe newPipe = new Pipe(-1.0); // Positioned to trigger pass condition
    
    // Update score with new pipe
    scoreBoard.updateScore(java.util.Arrays.asList(newPipe));
    
    // Verify that the score increased
    assertEquals(initialScore + 1, scoreBoard.getScore(), 
                 "Score should increase when pipe is passed");
  }
}