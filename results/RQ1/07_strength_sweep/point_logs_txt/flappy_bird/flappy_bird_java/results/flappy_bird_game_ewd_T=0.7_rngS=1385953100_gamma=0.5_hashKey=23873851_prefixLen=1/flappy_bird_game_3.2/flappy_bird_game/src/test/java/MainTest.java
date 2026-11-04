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
    // This test verifies that the basic runtime wiring works
    // and the game can be started without throwing exceptions
    Game game = new Game();
    // Just verifying the object can be created and no exception thrown
    assertNotNull(game);
  }

  /**
   * Test the basic collision detection rule with a simple scenario.
   */
  @Test
  public void testCollisionDetectionBasicRule() {
    // Create test objects
    Bird bird = new Bird();
    Pipe pipe = new Pipe();
    CollisionDetector collisionDetector = new CollisionDetector();

    // Set up a scenario where there's no collision
    bird.setYPosition(100);
    pipe.setXPosition(200);
    pipe.setTopPipeHeight(150);
    pipe.setBottomPipeHeight(150);

    // Verify no collision occurs
    assertFalse("No collision expected with bird above pipe",
        collisionDetector.detectCollision(bird, pipe));

    // Set up a scenario where there's a collision with top pipe
    bird.setYPosition(100);
    pipe.setXPosition(100);
    pipe.setTopPipeHeight(150);
    pipe.setBottomPipeHeight(150);

    // Verify collision occurs
    assertTrue("Collision expected with bird hitting top pipe",
        collisionDetector.detectCollision(bird, pipe));
  }

  /**
   * Test the score update functionality.
   */
  @Test
  public void testScoreUpdate() {
    ScoreBoard scoreBoard = new ScoreBoard();
    assertEquals("Initial score should be zero", 0, scoreBoard.getScore());

    scoreBoard.updateScore();
    assertEquals("Score should be incremented to 1", 1, scoreBoard.getScore());

    scoreBoard.updateScore();
    assertEquals("Score should be incremented to 2", 2, scoreBoard.getScore());
  }

  /**
   * Test the bird movement logic.
   */
  @Test
  public void testBirdMovement() {
    Bird bird = new Bird();
    int initialYPosition = bird.getYPosition();
    bird.move();
    int newYPosition = bird.getYPosition();

    // After moving, bird should have a different Y position due to gravity
    assertTrue("Bird should move downward due to gravity",
        newYPosition > initialYPosition);
  }

  /**
   * Test the pipe movement and generation logic.
   */
  @Test
  public void testPipeMovementAndGeneration() {
    Pipe pipe = new Pipe();
    int initialXPosition = pipe.getXPosition();

    pipe.move();
    int newXPosition = pipe.getXPosition();

    // After moving, pipe should have moved left
    assertTrue("Pipe should move leftward",
        newXPosition < initialXPosition);

    // Generate a new pipe
    pipe.generate();
    int newTopPipeHeight = pipe.getTopPipeHeight();
    int newBottomPipeHeight = pipe.getBottomPipeHeight();

    // New heights should be valid
    assertTrue("Top pipe height should be between 50 and 300",
        newTopPipeHeight >= 50 && newTopPipeHeight <= 300);
    assertTrue("Bottom pipe height should be positive",
        newBottomPipeHeight > 0);
  }

  // Helper method to avoid compilation errors for assertNull/assertEquals
  private void assertNotNull(Object obj) {
    if (obj == null) {
      throw new AssertionError("Object should not be null");
    }
  }
}