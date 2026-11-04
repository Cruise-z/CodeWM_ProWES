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
   */
  @Test
  public void testGameInitializationAndStart() {
    // This test verifies that the game can be initialized and start without errors
    // It's a basic runtime wiring test
    Game game = new Game();
    // Just ensure no exception is thrown during initialization
    assertNotNull(game);
  }

  /**
   * Test the core collision detection rule with a simple scenario.
   */
  @Test
  public void testCollisionDetectionSimple() {
    // Create game components
    Bird bird = new Bird();
    Pipe pipe = new Pipe();
    CollisionDetector collisionDetector = new CollisionDetector();
    
    // Move bird to a position where it should not collide
    bird.move(); // Apply gravity
    
    // Check that no collision occurs initially
    assertFalse(collisionDetector.detectCollision(bird, pipe));
    
    // Move bird to ground level to test ground collision
    bird = new Bird(); // Reset bird to default position
    // Simulate bird hitting the ground
    for (int i = 0; i < 60; i++) { // Move bird down enough to hit ground
      bird.move();
    }
    
    // Verify ground collision
    assertTrue(collisionDetector.detectCollision(bird, pipe));
  }

  /**
   * Test that the score board correctly updates.
   */
  @Test
  public void testScoreBoardUpdate() {
    ScoreBoard scoreBoard = new ScoreBoard();
    
    // Initial score should be 0
    assertEquals(0, scoreBoard.getScore());
    
    // Update score
    scoreBoard.updateScore();
    
    // Score should now be 1
    assertEquals(1, scoreBoard.getScore());
    
    // Reset score
    scoreBoard.resetScore();
    
    // Score should be back to 0
    assertEquals(0, scoreBoard.getScore());
  }

  /**
   * Test that the pipe generates with valid heights.
   */
  @Test
  public void testPipeGeneration() {
    Pipe pipe = new Pipe();
    
    // Generate a new pipe
    pipe.generate();
    
    // Check that pipe heights are within valid range
    assertTrue(pipe.getTopPipeHeight() >= 50);
    assertTrue(pipe.getTopPipeHeight() <= 400);
    assertTrue(pipe.getBottomPipeHeight() >= 50);
    assertTrue(pipe.getBottomPipeHeight() <= 400);
    
    // Check that the sum of heights plus gap equals screen height
    assertEquals(600, 
        pipe.getTopPipeHeight() + pipe.getBottomPipeHeight() + pipe.getGap());
  }

  /**
   * Test that the bird moves correctly with gravity.
   */
  @Test
  public void testBirdMovement() {
    Bird bird = new Bird();
    
    // Store initial position
    int initialY = bird.getYPosition();
    int initialVelocity = bird.getVelocity();
    
    // Move bird once
    bird.move();
    
    // Velocity should have increased due to gravity
    assertTrue(bird.getVelocity() > initialVelocity);
    
    // Y position should have changed
    assertTrue(bird.getYPosition() > initialY);
  }

  /**
   * Helper method to check for null values.
   * This is a workaround since assertNonNull is not available in JUnit 4.
   */
  private void assertNotNull(Object obj) {
    if (obj == null) {
      throw new AssertionError("Object should not be null");
    }
  }
}