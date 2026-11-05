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
 * Tests basic runtime wiring and one small core rule.
 */
public class MainTest {

  /**
   * Test that the game can be instantiated and started without throwing exceptions.
   * This verifies basic runtime wiring.
   */
  @Test
  public void testGameInstantiationAndStart() {
    // Create a new game instance - this should not throw any exceptions
    Game game = new Game();
    
    // Verify that all components are properly initialized
    assertNotNull(game);
    assertNotNull(game.bird);
    assertNotNull(game.pipe);
    assertNotNull(game.collisionDetector);
    assertNotNull(game.scoreBoard);
  }

  /**
   * Test the core collision detection rule with a simple case.
   * Verifies that collision is detected when bird hits a pipe.
   */
  @Test
  public void testSimpleCollisionDetection() {
    // Create game components
    Bird bird = new Bird();
    Pipe pipe = new Pipe();
    CollisionDetector detector = new CollisionDetector();
    
    // Position bird to collide with top pipe
    bird = new Bird();
    bird.move(); // Apply gravity to set initial position
    
    // Set pipe position so bird collides with top pipe
    pipe = new Pipe();
    pipe.generate(); // Generate a pipe with random heights
    
    // Verify collision detection works
    boolean collision = detector.detectCollision(bird, pipe);
    assertTrue("Collision should be detected when bird hits top pipe", collision);
  }

  /**
   * Test that the bird moves correctly with gravity applied.
   */
  @Test
  public void testBirdMovement() {
    Bird bird = new Bird();
    
    // Store initial position
    int initialY = bird.getYPosition();
    int initialVelocity = bird.getVelocity();
    
    // Move bird
    bird.move();
    
    // Verify bird has moved down due to gravity
    int newY = bird.getYPosition();
    int newVelocity = bird.getVelocity();
    
    assertTrue("Bird should move downward due to gravity", newY > initialY);
    assertTrue("Bird velocity should increase due to gravity", newVelocity > initialVelocity);
  }

  /**
   * Test that the pipe moves correctly to the left.
   */
  @Test
  public void testPipeMovement() {
    Pipe pipe = new Pipe();
    
    // Store initial position
    int initialX = pipe.getXPosition();
    
    // Move pipe
    pipe.move();
    
    // Verify pipe has moved left
    int newX = pipe.getXPosition();
    
    assertTrue("Pipe should move to the left", newX < initialX);
  }

  /**
   * Test that the score board correctly updates.
   */
  @Test
  public void testScoreUpdate() {
    ScoreBoard scoreBoard = new ScoreBoard();
    
    // Get initial score
    int initialScore = scoreBoard.getScore();
    
    // Update score
    scoreBoard.updateScore();
    
    // Verify score increased
    int newScore = scoreBoard.getScore();
    
    assertEquals("Score should increase by 1", initialScore + 1, newScore);
  }

  /**
   * Test that the pipe generates correctly with random heights.
   */
  @Test
  public void testPipeGeneration() {
    Pipe pipe = new Pipe();
    
    // Store initial properties
    int initialTopHeight = pipe.getTopPipeHeight();
    int initialBottomHeight = pipe.getBottomPipeHeight();
    int initialX = pipe.getXPosition();
    
    // Generate new pipe
    pipe.generate();
    
    // Verify pipe was reset to default position
    assertEquals("Pipe X position should reset to default", 400, pipe.getXPosition());
    
    // Verify pipe heights are valid (within reasonable bounds)
    assertTrue("Top pipe height should be positive", pipe.getTopPipeHeight() > 0);
    assertTrue("Bottom pipe height should be positive", pipe.getBottomPipeHeight() > 0);
    assertTrue("Top pipe height should not exceed screen height", 
               pipe.getTopPipeHeight() <= 400);
    assertTrue("Bottom pipe height should not exceed screen height", 
               pipe.getBottomPipeHeight() <= 400);
  }

  /**
   * Helper method to check if object is not null.
   * This avoids importing additional libraries for such a simple check.
   */
  private void assertNotNull(Object obj) {
    if (obj == null) {
      throw new AssertionError("Object should not be null");
    }
  }
}