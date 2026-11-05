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
   * This verifies the basic runtime wiring.
   */
  @Test
  public void testGameInitializationAndStart() {
    // Create a new game instance - this should not throw any exceptions
    Game game = new Game();
    
    // Verify that the game components were properly initialized
    assertNotNull(game);
    
    // Verify that we can call methods without exceptions
    // This tests the basic wiring of the system
    assertDoesNotThrow(() -> {
      // Try to access some properties to ensure they're properly set up
      int score = game.getScore();
      assertEquals(0, score, "Initial score should be 0");
    });
  }

  /**
   * Tests the core rule of bird movement.
   * Verifies that the bird's position changes correctly when moving.
   */
  @Test
  public void testBirdMovement() {
    // Create a bird at default position
    Bird bird = new Bird();
    
    // Store initial position
    int initialY = bird.getYPosition();
    
    // Move the bird
    bird.move();
    
    // Verify that the bird's position changed due to gravity
    assertTrue(bird.getYPosition() > initialY, "Bird should move downward due to gravity");
    
    // Store position after first move
    int firstMoveY = bird.getYPosition();
    
    // Make the bird flap
    bird.flap();
    
    // Verify that the bird's position changed due to the flap
    assertTrue(bird.getVelocity() < 0, "Bird's velocity should be negative after flapping");
    
    // Move again to see effect of flap
    bird.move();
    
    // The bird should now be moving upward (or at least not falling as fast)
    assertTrue(bird.getYPosition() < firstMoveY, "Bird should move upward after flapping");
  }

  /**
   * Tests the core rule of pipe generation and movement.
   * Verifies that pipes are generated with proper heights and move correctly.
   */
  @Test
  public void testPipeGenerationAndMovement() {
    // Create a pipe
    Pipe pipe = new Pipe();
    
    // Store initial position
    int initialX = pipe.getXPosition();
    
    // Move the pipe
    pipe.move();
    
    // Verify that the pipe moved to the left
    assertTrue(pipe.getXPosition() < initialX, "Pipe should move to the left");
    
    // Generate a new pipe with different height
    int newHeight = 400;
    pipe.generate(newHeight);
    
    // Verify that pipe heights were set correctly
    assertTrue(pipe.getTopPipeHeight() > 0, "Top pipe height should be positive");
    assertTrue(pipe.getBottomPipeHeight() > 0, "Bottom pipe height should be positive");
    
    // Verify that the sum of pipe heights and gap equals the total height
    int totalPipeHeight = pipe.getTopPipeHeight() + pipe.getBottomPipeHeight() + pipe.getGapSize();
    assertEquals(newHeight, totalPipeHeight, "Sum of pipe heights and gap should equal total height");
  }

  /**
   * Tests the core collision detection rule.
   * Verifies that collision detection works for both pipe and boundary collisions.
   */
  @Test
  public void testCollisionDetection() {
    // Create a bird and pipe for testing
    Bird bird = new Bird(100, 300, 1, -10);
    Pipe pipe = new Pipe(200, 150, 3, 300, 50);
    
    // Create collision detector
    CollisionDetector collisionDetector = new CollisionDetector();
    
    // Test boundary collision (bird hitting ground)
    boolean boundaryCollision = collisionDetector.detectBoundaryCollision(bird, 500, 0);
    assertFalse(boundaryCollision, "Bird should not collide with ground initially");
    
    // Move bird down to hit ground
    bird.move();
    bird.move();
    bird.move();
    
    // Now bird should collide with ground
    boundaryCollision = collisionDetector.detectBoundaryCollision(bird, 500, 0);
    assertTrue(boundaryCollision, "Bird should collide with ground after falling");
    
    // Test pipe collision (reset bird)
    bird = new Bird(100, 100, 1, -10);
    
    // Test collision when bird is in pipe gap
    boolean pipeCollision = collisionDetector.detectCollision(bird, pipe);
    assertFalse(pipeCollision, "Bird should not collide with pipe initially");
    
    // Move pipe closer to bird
    pipe.move();
    pipe.move();
    
    // Bird should still not collide since it's above the gap
    pipeCollision = collisionDetector.detectCollision(bird, pipe);
    assertFalse(pipeCollision, "Bird should not collide with pipe when above gap");
    
    // Move bird down to enter pipe gap
    bird.move();
    bird.move();
    bird.move();
    
    // Now bird should collide with top pipe
    pipeCollision = collisionDetector.detectCollision(bird, pipe);
    assertTrue(pipeCollision, "Bird should collide with top pipe when entering gap");
  }

  /**
   * Tests the core score update rule.
   * Verifies that score is updated correctly when bird passes a pipe.
   */
  @Test
  public void testScoreUpdate() {
    // Create score board
    ScoreBoard scoreBoard = new ScoreBoard();
    
    // Verify initial score
    assertEquals(0, scoreBoard.getScore(), "Initial score should be 0");
    
    // Update score
    scoreBoard.updateScore();
    
    // Verify score increased
    assertEquals(1, scoreBoard.getScore(), "Score should be 1 after one update");
    
    // Update score again
    scoreBoard.updateScore();
    
    // Verify score increased again
    assertEquals(2, scoreBoard.getScore(), "Score should be 2 after two updates");
    
    // Reset score
    scoreBoard.resetScore();
    
    // Verify score was reset
    assertEquals(0, scoreBoard.getScore(), "Score should be 0 after reset");
  }
}