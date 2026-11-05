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
    Game game = new Game();
    // Just ensuring no exceptions during construction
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
    CollisionDetector detector = new CollisionDetector();

    // Set up a scenario where there's no collision
    bird.setYPosition(100);
    pipe.setXPosition(200);
    pipe.setTopPipeHeight(150);
    pipe.setBottomPipeHeight(150);

    // Verify no collision occurs
    assertFalse(detector.detectCollision(bird, pipe));

    // Set up a scenario where there's a collision with top pipe
    bird.setYPosition(100);
    pipe.setXPosition(100);
    pipe.setTopPipeHeight(150);
    pipe.setBottomPipeHeight(150);

    // Verify collision occurs
    assertTrue(detector.detectCollision(bird, pipe));
  }

  /**
   * Test the score update functionality.
   */
  @Test
  public void testScoreUpdate() {
    ScoreBoard scoreBoard = new ScoreBoard();
    assertEquals(0, scoreBoard.getScore());

    scoreBoard.updateScore();
    assertEquals(1, scoreBoard.getScore());

    scoreBoard.updateScore();
    assertEquals(2, scoreBoard.getScore());
  }

  /**
   * Test the bird movement logic.
   */
  @Test
  public void testBirdMovement() {
    Bird bird = new Bird();
    int initialY = bird.getYPosition();
    bird.move();
    int newY = bird.getYPosition();
    assertTrue(newY > initialY);
  }

  /**
   * Test the pipe movement and generation logic.
   */
  @Test
  public void testPipeMovementAndGeneration() {
    Pipe pipe = new Pipe();
    int initialX = pipe.getXPosition();
    pipe.move();
    int newX = pipe.getXPosition();
    assertTrue(newX < initialX);

    // Test pipe generation
    pipe.generate();
    assertTrue(pipe.getTopPipeHeight() >= 50 && pipe.getTopPipeHeight() <= 300);
  }

  // Helper method to avoid dependency on external libraries
  private void assertNotNull(Object obj) {
    if (obj == null) {
      throw new AssertionError("Object should not be null");
    }
  }
}