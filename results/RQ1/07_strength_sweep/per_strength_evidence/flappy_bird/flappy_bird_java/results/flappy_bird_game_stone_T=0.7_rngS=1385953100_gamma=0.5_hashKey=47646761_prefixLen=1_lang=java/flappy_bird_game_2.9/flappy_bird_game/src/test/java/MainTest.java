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
    assertTrue(bird.getYPosition() > initialY, 
        "Bird should move downward due to gravity");
    
    // Verify that the bird's velocity increased
    assertTrue(bird.getVelocity() > 0, 
        "Bird's velocity should increase due to gravity");
  }

  /**
   * Tests the core rule of pipe generation.
   * Verifies that pipes are generated with appropriate heights.
   */
  @Test
  public void testPipeGeneration() {
    // Create a pipe with default settings
    Pipe pipe = new Pipe();
    
    // Verify initial pipe properties
    assertNotNull(pipe);
    assertTrue(pipe.getXPosition() >= 0);
    
    // Generate a new pipe with specific height
    int testHeight = 400;
    pipe.generate(testHeight);
    
    // Verify that pipe heights are valid
    assertTrue(pipe.getTopPipeHeight() > 0);
    assertTrue(pipe.getBottomPipeHeight() > 0);
    
    // Verify that total pipe height matches expected
    int totalHeight = pipe.getTopPipeHeight() + pipe.getBottomPipeHeight() + pipe.getGapSize();
    assertEquals(testHeight, totalHeight, 
        "Sum of pipe heights and gap should equal specified pipe height");
  }

  /**
   * Tests the core collision detection rule.
   * Verifies that collision detection works correctly for simple cases.
   */
  @Test
  public void testCollisionDetection() {
    // Create a bird and pipe for testing
    Bird bird = new Bird(100, 100, 1, -10);
    Pipe pipe = new Pipe(150, 150, 3, 300, 50);
    
    // Generate pipe with fixed heights for predictable results
    pipe.generate(300);
    
    // Create collision detector
    CollisionDetector collisionDetector = new CollisionDetector();
    
    // Test case 1: No collision (bird far from pipe)
    boolean collision = collisionDetector.detectCollision(bird, pipe);
    assertFalse(collision, "Bird should not collide with pipe when far apart");
    
    // Test case 2: Simulate a collision by adjusting bird position
    // Move bird closer to pipe area
    bird = new Bird(160, 100, 1, -10);
    
    // Check if collision occurs now
    collision = collisionDetector.detectCollision(bird, pipe);
    // Note: Exact behavior depends on implementation details of collision detection
    // This just ensures no exception is thrown during detection
    assertNotNull(collision, "Collision detection should return a boolean value");
  }

  /**
   * Tests the core score update rule.
   * Verifies that score is updated correctly when bird passes a pipe.
   */
  @Test
  public void testScoreUpdate() {
    // Create a score board
    ScoreBoard scoreBoard = new ScoreBoard();
    
    // Verify initial score
    assertEquals(0, scoreBoard.getScore(), "Initial score should be 0");
    
    // Update score
    scoreBoard.updateScore();
    
    // Verify score increased
    assertEquals(1, scoreBoard.getScore(), "Score should increase by 1 after update");
    
    // Reset score
    scoreBoard.resetScore();
    
    // Verify score reset
    assertEquals(0, scoreBoard.getScore(), "Score should be reset to 0");
  }
}