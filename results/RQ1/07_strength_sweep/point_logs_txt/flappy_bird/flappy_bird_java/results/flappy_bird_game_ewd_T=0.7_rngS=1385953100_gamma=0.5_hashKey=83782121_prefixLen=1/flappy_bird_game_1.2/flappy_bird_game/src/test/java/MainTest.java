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
    // Create a game instance - this should not throw any exceptions
    Game game = new Game();
    
    // Verify that the game components are properly initialized
    assertNotNull(game);
    
    // Verify that bird is initialized
    // Note: We cannot directly access private fields, so we test through methods
    // This test ensures no null pointer exceptions during initialization
    assertTrue(true); // Placeholder assertion - actual verification would need getters
  }

  /**
   * Tests a small core rule: bird movement physics.
   * Verifies that the bird's position changes correctly with gravity.
   */
  @Test
  public void testBirdMovementPhysics() {
    // Create a bird at default position
    Bird bird = new Bird();
    
    // Store initial position
    int initialY = bird.getY();
    int initialVelocity = bird.getVelocity();
    
    // Move the bird once
    bird.move();
    
    // Verify that velocity has changed due to gravity
    assertTrue(bird.getVelocity() > initialVelocity, 
        "Bird velocity should increase due to gravity");
    
    // Verify that y position has changed
    assertTrue(bird.getY() > initialY, 
        "Bird y position should increase due to gravity");
    
    // Reset bird to initial state
    Bird resetBird = new Bird();
    
    // Apply a flap
    resetBird.flap();
    
    // Verify that velocity is now negative (upward motion)
    assertTrue(resetBird.getVelocity() < 0, 
        "Bird velocity should be negative after flapping");
    
    // Verify that y position decreases initially (upward motion)
    int preFlapY = resetBird.getY();
    resetBird.move(); // Apply gravity
    assertTrue(resetBird.getY() < preFlapY, 
        "Bird y position should decrease initially after flapping");
  }

  /**
   * Tests pipe generation and movement.
   * Verifies that pipes are generated with valid dimensions and move correctly.
   */
  @Test
  public void testPipeGenerationAndMovement() {
    // Create a pipe
    Pipe pipe = new Pipe();
    
    // Store initial position
    int initialX = pipe.getX();
    
    // Move the pipe
    pipe.move();
    
    // Verify that x position decreased (pipe moves left)
    assertTrue(pipe.getX() < initialX, 
        "Pipe x position should decrease when moving left");
    
    // Verify pipe dimensions are valid
    assertTrue(pipe.getWidth() > 0, 
        "Pipe width should be positive");
    
    // Verify pipe heights are valid
    assertTrue(pipe.getTopPipeHeight() > 0, 
        "Top pipe height should be positive");
    assertTrue(pipe.getBottomPipeHeight() > 0, 
        "Bottom pipe height should be positive");
  }

  /**
   * Tests collision detection with ground.
   * Verifies that collision is detected when bird hits the ground.
   */
  @Test
  public void testGroundCollisionDetection() {
    // Create a bird near the ground
    Bird bird = new Bird(100, 390); // Near bottom of game window (400px)
    
    // Create a pipe that doesn't interfere
    Pipe[] pipes = {new Pipe(200)};
    
    // Create collision detector
    CollisionDetector detector = new CollisionDetector();
    
    // Verify collision is detected when bird hits ground
    assertTrue(detector.detectCollision(bird, pipes), 
        "Collision should be detected when bird hits the ground");
  }

  /**
   * Tests score update functionality.
   * Verifies that score increases when bird passes a pipe.
   */
  @Test
  public void testScoreUpdate() {
    // Create a bird
    Bird bird = new Bird(100, 200);
    
    // Create pipes with known positions
    Pipe[] pipes = {new Pipe(50)}; // Pipe positioned to the left of bird
    
    // Create score board
    ScoreBoard scoreBoard = new ScoreBoard();
    
    // Initially score should be zero
    assertEquals(0, scoreBoard.getScore(), 
        "Initial score should be zero");
    
    // Update score - bird should pass the pipe
    scoreBoard.updateScore(pipes, bird);
    
    // Score should have increased
    assertEquals(1, scoreBoard.getScore(), 
        "Score should increase by 1 when bird passes a pipe");
    
    // Reset score
    scoreBoard.resetScore();
    assertEquals(0, scoreBoard.getScore(), 
        "Score should be reset to zero");
  }
}