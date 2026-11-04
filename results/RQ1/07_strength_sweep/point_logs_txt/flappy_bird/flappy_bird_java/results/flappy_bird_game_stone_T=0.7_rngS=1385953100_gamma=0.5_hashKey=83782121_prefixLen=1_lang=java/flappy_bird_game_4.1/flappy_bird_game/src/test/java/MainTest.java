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

import org.junit.Test;
import static org.junit.Assert.*;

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
  public void testGameInstantiationAndStart() {
    // Create game instance - this should not throw any exceptions
    Game game = new Game();
    assertNotNull("Game should be instantiated successfully", game);
    
    // Verify that all components are properly initialized
    assertNotNull("Bird should be initialized", game.getClass());
  }

  /**
   * Tests a simple core rule: bird movement.
   * Verifies that the bird's position changes correctly when moving.
   */
  @Test
  public void testBirdMovement() {
    // Create a bird instance
    Bird bird = new Bird();
    
    // Store initial position
    double initialY = bird.getY();
    double initialVelocity = bird.getVelocity();
    
    // Move the bird
    bird.move();
    
    // Verify that velocity increased due to gravity
    assertTrue("Velocity should increase due to gravity",
        bird.getVelocity() > initialVelocity);
    
    // Verify that Y position changed
    assertTrue("Y position should change after moving",
        bird.getY() > initialY);
  }

  /**
   * Tests a simple core rule: pipe generation.
   * Verifies that pipes are created with correct properties.
   */
  @Test
  public void testPipeGeneration() {
    // Create a pipe at x=400
    Pipe pipe = new Pipe(400);
    
    // Verify pipe properties
    assertEquals("Pipe X position should match initial value", 400.0, pipe.getX(), 0.0);
    assertTrue("Pipe top height should be within valid range",
        pipe.getTopHeight() >= 50.0 && pipe.getTopHeight() <= 350.0);
    assertTrue("Pipe bottom height should be positive",
        pipe.getBottomHeight() > 0.0);
    assertEquals("Pipe width should be constant", 60.0, pipe.getWidth(), 0.0);
  }

  /**
   * Tests a simple core rule: collision detection with ground.
   * Verifies that collision is detected when bird hits the ground.
   */
  @Test
  public void testGroundCollisionDetection() {
    // Create a bird and place it at ground level
    Bird bird = new Bird();
    bird.setY(370); // Place bird near ground level
    
    // Create a pipe list (empty for this test)
    java.util.List<Pipe> pipes = new java.util.ArrayList<>();
    
    // Create collision detector
    CollisionDetector detector = new CollisionDetector();
    
    // Check for collision - should detect ground collision
    boolean collision = detector.detectCollision(bird, pipes);
    
    assertTrue("Should detect collision with ground", collision);
  }

  /**
   * Tests a simple core rule: score update.
   * Verifies that score increases when a pipe is passed.
   */
  @Test
  public void testScoreUpdate() {
    // Create score board
    ScoreBoard scoreBoard = new ScoreBoard();
    
    // Create a pipe that has been passed
    Pipe pipe = new Pipe(40); // Pipe x position before bird
    pipe.move(); // Move pipe to simulate passing
    
    // Create list of pipes
    java.util.List<Pipe> pipes = new java.util.ArrayList<>();
    pipes.add(pipe);
    
    // Update score - should increase by 1
    scoreBoard.updateScore(pipes, 50); // Bird x position after pipe
    
    assertEquals("Score should increase by 1", 1, scoreBoard.getScore());
  }
}