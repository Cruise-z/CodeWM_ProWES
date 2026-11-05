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
   * Test the core rule: bird movement physics.
   * Verifies that the bird moves correctly under gravity.
   */
  @Test
  public void testBirdMovementPhysics() {
    // Create a new bird instance
    Bird bird = new Bird();
    
    // Store initial position
    int initialY = bird.getYPosition();
    int initialVelocity = bird.getVelocity();
    
    // Move the bird once
    bird.move();
    
    // Verify that velocity increased due to gravity
    assertTrue("Bird velocity should increase due to gravity", 
               bird.getVelocity() > initialVelocity);
    
    // Verify that Y position changed
    assertTrue("Bird Y position should change after moving", 
               bird.getYPosition() > initialY);
  }

  /**
   * Test the core rule: pipe generation with valid heights.
   * Verifies that generated pipes have valid dimensions.
   */
  @Test
  public void testPipeGenerationValidHeights() {
    // Create a new pipe instance
    Pipe pipe = new Pipe();
    
    // Store original values
    int originalTopHeight = pipe.getTopPipeHeight();
    int originalBottomHeight = pipe.getBottomPipeHeight();
    
    // Generate new pipe heights
    pipe.generate();
    
    // Verify that both heights are positive
    assertTrue("Top pipe height should be positive", 
               pipe.getTopPipeHeight() > 0);
    assertTrue("Bottom pipe height should be positive", 
               pipe.getBottomPipeHeight() > 0);
    
    // Verify that the sum of heights plus gap equals screen height (assumed 400)
    assertEquals("Sum of pipe heights and gap should equal screen height",
                 400, 
                 pipe.getTopPipeHeight() + pipe.getBottomPipeHeight() + 150);
  }

  /**
   * Test the core rule: collision detection between bird and pipe.
   * Verifies that collision detection works correctly for a simple case.
   */
  @Test
  public void testCollisionDetectionBasic() {
    // Create a bird at a known position
    Bird bird = new Bird();
    // Position bird at a location where it might collide with a pipe
    // We'll manually set positions for this test
    bird = new Bird() {
      @Override
      public int getXPosition() { return 100; }
      @Override
      public int getYPosition() { return 200; }
    };
    
    // Create a pipe at a known position
    Pipe pipe = new Pipe() {
      @Override
      public int getXPosition() { return 100; }
      @Override
      public int getTopPipeHeight() { return 150; }
      @Override
      public int getBottomPipeHeight() { return 150; }
    };
    
    // Create collision detector
    CollisionDetector detector = new CollisionDetector();
    
    // Check for collision - should be true since bird and pipe overlap
    boolean collision = detector.detectCollision(bird, pipe);
    
    // For this specific setup, we expect a collision
    assertTrue("Collision should occur with these positions", collision);
  }

  /**
   * Test the core rule: score updates when bird passes a pipe.
   * Verifies that the score increases correctly.
   */
  @Test
  public void testScoreUpdateOnPassingPipe() {
    // Create a new score board
    ScoreBoard scoreBoard = new ScoreBoard();
    
    // Store initial score
    int initialScore = scoreBoard.getScore();
    
    // Update score
    scoreBoard.updateScore();
    
    // Verify that score increased by 1
    assertEquals("Score should increase by 1", initialScore + 1, scoreBoard.getScore());
    
    // Reset score
    scoreBoard.resetScore();
    
    // Verify that score is back to zero
    assertEquals("Score should be reset to zero", 0, scoreBoard.getScore());
  }

  /**
   * Helper method to check if an object is not null.
   * This avoids importing Assert.notNull which might not be available.
   */
  private void assertNotNull(Object obj) {
    assertTrue("Object should not be null", obj != null);
  }
}