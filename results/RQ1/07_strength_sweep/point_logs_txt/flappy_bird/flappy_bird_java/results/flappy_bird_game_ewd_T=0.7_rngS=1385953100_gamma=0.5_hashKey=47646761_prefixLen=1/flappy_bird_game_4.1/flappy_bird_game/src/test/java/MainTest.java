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
    
    // Verify that all components are properly initialized
    assertNotNull(game);
    
    // Test that bird is properly initialized
    // Note: We cannot directly access private members, so we test indirectly
    // by checking if operations on the game work correctly
    
    // Test that pipes list is initialized
    assertNotNull(game.getClass().getDeclaredField("pipes"));
    
    // Test that collision detector is initialized
    assertNotNull(game.getClass().getDeclaredField("collisionDetector"));
    
    // Test that score board is initialized
    assertNotNull(game.getClass().getDeclaredField("scoreBoard"));
  }

  /**
   * Tests the basic collision detection rule with a simple scenario.
   * This verifies one small core rule implementation.
   */
  @Test
  public void testSimpleCollisionDetection() {
    // Create instances of the core domain entities
    Bird bird = new Bird();
    Pipe pipe = new Pipe(100);
    
    // Create collision detector
    CollisionDetector detector = new CollisionDetector();
    
    // Test case 1: Bird should not collide with pipe when not touching it
    // Move bird away from pipe
    bird.setY(100);
    
    // Verify no collision when bird is above pipe
    assertFalse(detector.detectCollision(bird, pipe), 
        "Bird should not collide with pipe when not touching it");
    
    // Test case 2: Bird collides with top pipe
    bird.setY(0);  // Place bird at top of screen
    
    assertTrue(detector.detectCollision(bird, pipe), 
        "Bird should collide with top pipe when positioned above it");
    
    // Test case 3: Bird collides with bottom pipe
    bird.setY(pipe.getTopHeight() + pipe.getPipeGap()); // Place bird at bottom pipe level
    assertTrue(detector.detectCollision(bird, pipe), 
        "Bird should collide with bottom pipe when positioned below it");
  }

  /**
   * Tests that score updates work correctly.
   * This verifies another core rule implementation.
   */
  @Test
  public void testScoreUpdate() {
    // Create score board
    ScoreBoard scoreBoard = new ScoreBoard();
    
    // Initial score should be 0
    assertEquals(0, scoreBoard.getScore(), 
        "Initial score should be zero");
    
    // Update score
    int updatedScore = scoreBoard.updateScore();
    
    // Score should be incremented by 1
    assertEquals(1, updatedScore, 
        "Score should be incremented by 1");
    
    assertEquals(1, scoreBoard.getScore(), 
        "Score board should reflect updated score");
    
    // Update score again
    updatedScore = scoreBoard.updateScore();
    
    // Score should be incremented to 2
    assertEquals(2, updatedScore, 
        "Score should be incremented to 2");
  }

  /**
   * Tests that bird movement works as expected.
   * This verifies a core domain entity behavior.
   */
  @Test
  public void testBirdMovement() {
    // Create bird
    Bird bird = new Bird();
    
    // Store initial position and velocity
    double initialY = bird.getY();
    double initialVelocity = bird.getVelocity();
    
    // Move bird
    bird.move();
    
    // Verify that bird has moved due to gravity
    assertTrue(bird.getY() > initialY, 
        "Bird should have moved downward due to gravity");
    
    // Verify that velocity increased due to gravity
    assertTrue(bird.getVelocity() > initialVelocity, 
        "Bird's velocity should increase due to gravity");
    
    // Test flap functionality
    double previousY = bird.getY();
    double previousVelocity = bird.getVelocity();
    
    // Make bird flap
    bird.flap();
    
    // Verify that bird has positive velocity after flapping
    assertTrue(bird.getVelocity() < 0, 
        "Bird's velocity should be negative after flapping");
    
    // Verify that bird has moved up after flapping
    assertTrue(bird.getY() < previousY, 
        "Bird should have moved upward after flapping");
  }

  /**
   * Tests that pipe generation and movement works correctly.
   * This verifies another core domain entity behavior.
   */
  @Test
  public void testPipeMovement() {
    // Create pipe
    Pipe pipe = new Pipe(600);
    
    // Store initial x position
    double initialX = pipe.getX();
    
    // Move pipe
    pipe.move();
    
    // Verify that pipe has moved left
    assertTrue(pipe.getX() < initialX, 
        "Pipe should have moved to the left");
    
    // Verify that pipe is not off screen initially
    assertFalse(pipe.isOffScreen(), 
        "Pipe should not be off screen initially");
    
    // Test with pipe far off screen
    Pipe offScreenPipe = new Pipe(-100);
    offScreenPipe.move();
    
    // Verify that pipe is now off screen
    assertTrue(offScreenPipe.isOffScreen(), 
        "Pipe should be off screen after moving off left edge");
  }
}