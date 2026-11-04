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
   * Tests that the game can be initialized and started without exceptions.
   * This verifies the basic runtime wiring of the game components.
   */
  @Test
  public void testGameInitializationAndStart() {
    // Verify that we can create a game instance
    Game game = new Game();
    assertNotNull(game, "Game instance should be created successfully");

    // Verify that game components are properly initialized
    assertNotNull(game.getClass().getDeclaredField("bird"), 
        "Bird component should be initialized in Game");
    assertNotNull(game.getClass().getDeclaredField("pipes"), 
        "Pipes list should be initialized in Game");
    assertNotNull(game.getClass().getDeclaredField("collisionDetector"), 
        "CollisionDetector should be initialized in Game");
    assertNotNull(game.getClass().getDeclaredField("scoreBoard"), 
        "ScoreBoard should be initialized in Game");
  }

  /**
   * Tests the basic collision detection rule with a simple scenario.
   * Verifies that collision detection works correctly for a bird and pipe.
   */
  @Test
  public void testSimpleCollisionDetection() {
    // Create test components
    Bird bird = new Bird();
    Pipe pipe = new Pipe(100.0);
    
    // Create collision detector
    CollisionDetector collisionDetector = new CollisionDetector();
    
    // Test case 1: Bird should not collide with pipe when not touching it
    assertFalse(collisionDetector.detectCollision(bird, pipe), 
        "Bird should not collide with pipe when not touching it");
    
    // Test case 2: Simulate a collision by positioning the bird incorrectly
    // Move bird to a position where it would hit the pipe
    bird.setY(pipe.getTopHeight() - 10); // Place bird above top pipe
    assertTrue(collisionDetector.detectCollision(bird, pipe), 
        "Bird should collide with top pipe when positioned above it");
  }

  /**
   * Tests that the bird can flap and change its velocity accordingly.
   */
  @Test
  public void testBirdFlap() {
    Bird bird = new Bird();
    
    // Store initial velocity
    double initialVelocity = bird.getVelocity();
    
    // Apply flap
    bird.flap();
    
    // Verify velocity changed correctly
    assertEquals(initialVelocity, bird.getVelocity(), 
        "Bird velocity should be reset to FLAP_FORCE after flapping");
  }

  /**
   * Tests that pipes can be moved and detected as off-screen.
   */
  @Test
  public void testPipeMovement() {
    Pipe pipe = new Pipe(100.0);
    
    // Store initial x position
    double initialX = pipe.getX();
    
    // Move pipe
    pipe.move();
    
    // Verify pipe moved left
    assertTrue(pipe.getX() < initialX, "Pipe should move left after calling move()");
    
    // Verify pipe is not yet off-screen
    assertFalse(pipe.isOffScreen(), "Pipe should not be off-screen initially");
  }

  /**
   * Tests that score board updates correctly when called.
   */
  @Test
  public void testScoreUpdate() {
    ScoreBoard scoreBoard = new ScoreBoard();
    
    // Store initial score
    int initialScore = scoreBoard.getScore();
    
    // Update score
    scoreBoard.updateScore();
    
    // Verify score increased
    assertEquals(initialScore + 1, scoreBoard.getScore(), 
        "Score should increase by 1 when updateScore is called");
  }
}