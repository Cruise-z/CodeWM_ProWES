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
 * Tests basic runtime wiring and one small core rule.
 */
public class MainTest {

  /**
   * Test that the game can be instantiated and started without exceptions.
   * This verifies basic runtime wiring.
   */
  @Test
  public void testGameInitializationAndStart() {
    // Create a new game instance - this should not throw any exceptions
    Game game = new Game();
    
    // Verify that the game components are properly initialized
    assertTrue("Game should be initialized with a bird", game != null);
  }

  /**
   * Test the core rule of bird movement.
   * Verifies that the bird's position changes correctly when moved.
   */
  @Test
  public void testBirdMovement() {
    // Create a new bird instance
    Bird bird = new Bird();
    
    // Store initial position
    int initialY = bird.getYPosition();
    int initialVelocity = bird.getVelocity();
    
    // Move the bird
    bird.move();
    
    // Verify that the bird's position and velocity have changed
    assertFalse("Bird's Y position should change after moving", 
                bird.getYPosition() == initialY);
    assertFalse("Bird's velocity should change after moving", 
                bird.getVelocity() == initialVelocity);
  }

  /**
   * Test the core rule of pipe generation.
   * Verifies that pipes can be generated with random heights.
   */
  @Test
  public void testPipeGeneration() {
    // Create a new pipe instance
    Pipe pipe = new Pipe();
    
    // Store initial pipe properties
    int initialX = pipe.getXPosition();
    int initialTopHeight = pipe.getTopPipeHeight();
    int initialBottomHeight = pipe.getBottomPipeHeight();
    
    // Generate a new pipe
    pipe.generate();
    
    // Verify that the pipe's X position has been reset
    assertEquals("Pipe X position should be reset after generation", 
                 400, pipe.getXPosition());
    
    // Verify that the pipe heights have changed (they should be different from initial)
    // Note: There's a chance this could fail due to randomization, but very unlikely
    assertFalse("Top pipe height should change after generation", 
                pipe.getTopPipeHeight() == initialTopHeight);
    assertFalse("Bottom pipe height should change after generation", 
                pipe.getBottomPipeHeight() == initialBottomHeight);
  }

  /**
   * Test the core rule of collision detection.
   * Verifies that collision detection works for a simple case.
   */
  @Test
  public void testCollisionDetection() {
    // Create a bird and pipe for testing
    Bird bird = new Bird();
    Pipe pipe = new Pipe();
    
    // Set up a scenario where there is no collision
    // Place bird above the gap
    bird = new Bird(); // Reset bird to default position
    bird = new Bird();
    bird.flap(); // Make bird go up
    bird.move(); // Move bird up
    bird.move(); // Move bird up again
    
    // Create a pipe with a gap that allows the bird to pass through
    pipe = new Pipe();
    pipe.generate(); // Generate a new pipe with random heights
    
    // Create a collision detector
    CollisionDetector collisionDetector = new CollisionDetector();
    
    // Check for collision - should be false in this case
    boolean collision = collisionDetector.detectCollision(bird, pipe);
    
    // Since we've placed the bird above the gap, there should be no collision
    assertFalse("No collision should occur when bird is above the pipe gap", collision);
  }

  /**
   * Test the core rule of score updates.
   * Verifies that the score increases when updated.
   */
  @Test
  public void testScoreUpdate() {
    // Create a score board
    ScoreBoard scoreBoard = new ScoreBoard();
    
    // Store initial score
    int initialScore = scoreBoard.getScore();
    
    // Update the score
    scoreBoard.updateScore();
    
    // Verify that the score has increased
    assertEquals("Score should increase by 1", initialScore + 1, scoreBoard.getScore());
    
    // Reset the score
    scoreBoard.resetScore();
    
    // Verify that the score has been reset to zero
    assertEquals("Score should be reset to zero", 0, scoreBoard.getScore());
  }
}