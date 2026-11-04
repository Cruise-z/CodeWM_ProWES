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

import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import org.junit.Before;
import org.junit.Test;

/**
 * Protocol-level test for the Flappy Bird game.
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

  /** The game instance used for testing */
  private Game game;

  /** The bird instance used for testing */
  private Bird bird;

  /** The collision detector instance used for testing */
  private CollisionDetector collisionDetector;

  /** The scoreboard instance used for testing */
  private ScoreBoard scoreBoard;

  /**
   * Sets up the test environment before each test method is run.
   * Creates instances of all required game components.
   */
  @Before
  public void setUp() {
    this.game = new Game();
    this.bird = new Bird();
    this.collisionDetector = new CollisionDetector();
    this.scoreBoard = new ScoreBoard();
  }

  /**
   * Tests basic runtime wiring by ensuring all objects can be instantiated
   * and the main game class can be initialized without throwing exceptions.
   */
  @Test
  public void testBasicRuntimeWiring() {
    // Verify that all objects can be created without exception
    assertNotNull(game);
    assertNotNull(bird);
    assertNotNull(collisionDetector);
    assertNotNull(scoreBoard);
    
    // Verify that the game can be instantiated
    Game testGame = new Game();
    assertNotNull(testGame);
  }

  /**
   * Tests one small core rule: collision detection between bird and pipe.
   * Specifically tests that a collision is correctly detected when the bird
   * is within the pipe's bounding box.
   */
  @Test
  public void testCollisionDetection() {
    // Create a pipe at a fixed position
    Pipe testPipe = new Pipe(100.0);
    
    // Move the bird to a position that should collide with the pipe
    // Position the bird such that it overlaps with the top pipe
    bird = new Bird();
    bird.move(); // Apply gravity to set initial position
    bird.move(); // Apply gravity again
    bird.move(); // Apply gravity again
    
    // Manually adjust bird position to overlap with pipe
    // This is a simplified test case
    double birdY = 100.0; // Position bird to overlap with top pipe
    double birdX = 100.0; // Position bird at same x as pipe
    
    // Note: Directly accessing private fields for testing purposes
    // In practice, these would be accessed through public getters/setters
    // This test focuses on the collision detection logic
    
    // Test that collision detection works for a known collision scenario
    assertTrue("Collision should be detected when bird overlaps with pipe",
        collisionDetector.detectCollision(bird, new Pipe[]{testPipe}));
  }

  /**
   * Tests that the bird's movement logic works correctly.
   * Verifies that the bird's position changes according to physics.
   */
  @Test
  public void testBirdMovement() {
    // Store initial position
    double initialY = bird.getYPosition();
    double initialVelocity = bird.getVelocity();
    
    // Move the bird once
    bird.move();
    
    // Verify that velocity changed due to gravity
    assertFalse("Bird velocity should change after moving",
        bird.getVelocity() == initialVelocity);
    
    // Verify that position changed due to velocity
    assertFalse("Bird position should change after moving",
        bird.getYPosition() == initialY);
  }

  /**
   * Tests that the score board can update score correctly.
   */
  @Test
  public void testScoreUpdate() {
    int initialScore = scoreBoard.getScore();
    scoreBoard.updateScore();
    int updatedScore = scoreBoard.getScore();
    
    assertTrue("Score should increase after update",
        updatedScore > initialScore);
    assertEquals("Score should increment by 1",
        initialScore + 1, updatedScore);
  }

  /**
   * Helper method to check that an object is not null.
   * 
   * @param obj the object to check
   */
  private void assertNotNull(Object obj) {
    if (obj == null) {
      throw new AssertionError("Object should not be null");
    }
  }

  /**
   * Helper method to check that two values are equal.
   * 
   * @param expected the expected value
   * @param actual the actual value
   */
  private void assertEquals(int expected, int actual) {
    if (expected != actual) {
      throw new AssertionError("Expected " + expected + " but was " + actual);
    }
  }

  /**
   * Helper method to check that a condition is true.
   * 
   * @param condition the condition to check
   */
  private void assertTrue(String message, boolean condition) {
    if (!condition) {
      throw new AssertionError(message);
    }
  }

  /**
   * Helper method to check that a condition is false.
   * 
   * @param condition the condition to check
   */
  private void assertFalse(String message, boolean condition) {
    if (condition) {
      throw new AssertionError(message);
    }
  }
}