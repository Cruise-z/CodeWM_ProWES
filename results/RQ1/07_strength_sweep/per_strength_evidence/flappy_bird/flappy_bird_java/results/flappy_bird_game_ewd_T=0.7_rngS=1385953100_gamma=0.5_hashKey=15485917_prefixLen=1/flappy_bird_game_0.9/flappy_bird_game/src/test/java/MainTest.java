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
   * Tests that the game can be instantiated and started without throwing exceptions.
   * This validates the basic runtime wiring of the system.
   */
  @Test
  public void testGameInitializationAndStart() {
    // Create a game instance - this should not throw any exceptions
    Game game = new Game();
    
    // Verify that the game components are properly initialized
    // Note: We cannot directly access private members, so we test through public methods
    assertEquals(0, game.getScore());
  }

  /**
   * Tests the core rule of bird flapping.
   * This validates that the bird responds correctly to flap commands.
   */
  @Test
  public void testBirdFlap() {
    // Create a bird instance
    Bird bird = new Bird();
    
    // Store initial velocity
    double initialVelocity = bird.getYVelocity();
    
    // Perform flap action
    bird.flap();
    
    // Verify that the velocity has changed (should be negative due to FLAP_FORCE)
    assertTrue("Bird velocity should change after flapping", 
               bird.getYVelocity() != initialVelocity);
    assertTrue("Bird velocity should be negative after flapping", 
               bird.getYVelocity() < 0);
  }

  /**
   * Tests the core rule of pipe generation.
   * This validates that pipes are generated with appropriate dimensions.
   */
  @Test
  public void testPipeGeneration() {
    // Create a pipe instance at a specific x-position
    Pipe pipe = new Pipe(100.0);
    
    // Verify pipe properties
    assertEquals(100.0, pipe.getXPosition(), 0.0);
    assertTrue("Top pipe height should be within valid range", 
               pipe.getTopPipeHeight() >= 50 && pipe.getTopPipeHeight() <= 300);
    assertEquals(52, pipe.getWidth());
  }

  /**
   * Tests the core rule of collision detection.
   * This validates that collision detection works with simple cases.
   */
  @Test
  public void testCollisionDetection() {
    // Create a bird and pipe for testing
    Bird bird = new Bird();
    Pipe pipe = new Pipe(0.0); // Position the pipe at x=0
    
    // Create collision detector
    CollisionDetector collisionDetector = new CollisionDetector(bird, pipe);
    
    // Initially, there should be no collision
    assertFalse("No collision expected initially", collisionDetector.detectCollision());
  }

  /**
   * Tests the core rule of score updating.
   * This validates that scores are updated correctly when a pipe is passed.
   */
  @Test
  public void testScoreUpdate() {
    // Create game components
    Bird bird = new Bird();
    Pipe pipe = new Pipe(0.0);
    ScoreBoard scoreBoard = new ScoreBoard();
    
    // Initially score should be 0
    assertEquals(0, scoreBoard.getScore());
    
    // Update score with the pipe
    scoreBoard.updateScore(pipe);
    
    // Score should now be 1
    assertEquals(1, scoreBoard.getScore());
    
    // Update again - score should remain 1 since pipe is marked as passed
    scoreBoard.updateScore(pipe);
    assertEquals(1, scoreBoard.getScore());
  }
}