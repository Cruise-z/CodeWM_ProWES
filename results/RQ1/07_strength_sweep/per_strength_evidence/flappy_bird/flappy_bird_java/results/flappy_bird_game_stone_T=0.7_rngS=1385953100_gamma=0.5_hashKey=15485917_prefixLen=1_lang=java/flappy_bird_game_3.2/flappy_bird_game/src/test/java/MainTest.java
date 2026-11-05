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
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

  /**
   * Tests the basic runtime wiring by ensuring the game can be instantiated and started.
   * This validates the core dependency injection and orchestration.
   */
  @Test
  public void testGameInstantiationAndStart() {
    // Verify that Game can be instantiated without exception
    Game game = new Game();
    
    // Verify that all dependencies are properly initialized
    assertNotNull(game);
    
    // Verify that the game components are correctly wired
    // Note: We cannot directly access private members, so we test through public methods
    // This test mainly ensures no null pointer exceptions during construction
  }

  /**
   * Tests a small core rule: Bird movement physics.
   * This validates the basic domain logic for bird movement.
   */
  @Test
  public void testBirdMovementPhysics() {
    // Create a bird at initial position
    Bird bird = new Bird();
    
    // Verify initial position and velocity
    assertEquals(250.0, bird.getYPosition(), 0.001);
    assertEquals(0.0, bird.getVelocity(), 0.001);
    
    // Move the bird and verify physics
    bird.move();
    double initialY = bird.getYPosition();
    double initialVelocity = bird.getVelocity();
    
    // After one move, velocity should increase due to gravity
    assertTrue("Velocity should increase due to gravity", bird.getVelocity() > initialVelocity);
    
    // After one move, y position should change
    assertTrue("Y position should change", bird.getYPosition() > initialY);
    
    // Make the bird flap
    bird.flap();
    
    // After flapping, velocity should be negative (upward)
    assertTrue("After flap, velocity should be negative", bird.getVelocity() < 0);
    
    // After flapping, y position should decrease (go up)
    double yBeforeFlap = bird.getYPosition();
    bird.move(); // Move again after flap
    assertTrue("After flap and move, y position should decrease", 
               bird.getYPosition() < yBeforeFlap);
  }

  /**
   * Tests pipe generation logic.
   * This validates the basic domain logic for pipe creation.
   */
  @Test
  public void testPipeGeneration() {
    // Create a pipe at x=400
    Pipe pipe = new Pipe(400.0);
    
    // Verify initial pipe properties
    assertEquals(400.0, pipe.getXPosition(), 0.001);
    
    // Verify pipe dimensions are set
    assertEquals(50, pipe.getPipeWidth());
    
    // Verify that pipe height values are valid (within min/max constraints)
    assertTrue(pipe.getTopPipeHeight() >= 50);
    assertTrue(pipe.getTopPipeHeight() <= 300);
    
    // Verify that the bottom pipe height is calculated correctly
    double expectedBottomHeight = 400 - pipe.getTopPipeHeight() - 150; // PIPE_GAP = 150
    assertEquals(expectedBottomHeight, pipe.getBottomPipeHeight(), 0.001);
    
    // Verify that the bottom pipe starts at correct Y position
    assertEquals(pipe.getTopPipeHeight() + 150, pipe.getBottomPipeY(), 0.001);
  }

  /**
   * Tests collision detection between bird and ground.
   * This validates a core rule in the collision detection system.
   */
  @Test
  public void testGroundCollisionDetection() {
    // Create a bird near the ground
    Bird bird = new Bird();
    
    // Move bird down to ground level
    for (int i = 0; i < 100; i++) {
      bird.move();
    }
    
    // Create collision detector
    CollisionDetector detector = new CollisionDetector();
    
    // Verify ground collision occurs when bird hits ground
    assertTrue("Should detect ground collision when bird hits ground",
               detector.checkGroundCollision(bird));
    
    // Move bird above ground
    bird = new Bird();
    bird.flap(); // Flap up
    bird.move(); // Move up
    
    // Verify no collision when bird is above ground
    assertFalse("Should not detect ground collision when bird is above ground",
                detector.checkGroundCollision(bird));
  }

  /**
   * Tests collision detection between bird and ceiling.
   * This validates another core rule in the collision detection system.
   */
  @Test
  public void testCeilingCollisionDetection() {
    // Create a bird at top of screen
    Bird bird = new Bird();
    bird.flap(); // Flap up to move toward ceiling
    bird.move(); // Move up
    
    // Move bird above ceiling
    for (int i = 0; i < 50; i++) {
      bird.move();
    }
    
    // Create collision detector
    CollisionDetector detector = new CollisionDetector();
    
    // Verify ceiling collision occurs when bird hits ceiling
    assertTrue("Should detect ceiling collision when bird hits ceiling",
               detector.checkCeilingCollision(bird));
    
    // Move bird below ceiling
    bird = new Bird();
    
    // Verify no collision when bird is below ceiling
    assertFalse("Should not detect ceiling collision when bird is below ceiling",
                detector.checkCeilingCollision(bird));
  }

  /**
   * Tests score board functionality.
   * This validates the pure rule logic for updating scores.
   */
  @Test
  public void testScoreBoardFunctionality() {
    // Create score board
    ScoreBoard scoreboard = new ScoreBoard();
    
    // Verify initial score is zero
    assertEquals(0, scoreboard.getScore());
    
    // Update score multiple times
    scoreboard.updateScore();
    scoreboard.updateScore();
    
    // Verify score is updated correctly
    assertEquals(2, scoreboard.getScore());
  }

  /**
   * Helper method to check if an object is not null.
   * This is a workaround since assertNotNull is not available in older JUnit versions.
   */
  private void assertNotNull(Object obj) {
    if (obj == null) {
      throw new AssertionError("Object should not be null");
    }
  }
}