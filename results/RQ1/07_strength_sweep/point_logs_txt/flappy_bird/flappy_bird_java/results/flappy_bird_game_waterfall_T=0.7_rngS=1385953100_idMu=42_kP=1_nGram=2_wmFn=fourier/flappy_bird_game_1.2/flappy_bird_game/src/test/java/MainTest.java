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

import org.junit.Before;
import org.junit.Test;

/**
 * Protocol-level test for the Flappy Bird game.
 * Tests basic runtime wiring and one small core rule.
 */
public class MainTest {

  /** The game instance to test. */
  private Game game;

  /** The bird instance to test. */
  private Bird bird;

  /** The pipe instance to test. */
  private Pipe pipe;

  /** The collision detector instance to test. */
  private CollisionDetector collisionDetector;

  /** The score board instance to test. */
  private ScoreBoard scoreBoard;

  /**
   * Sets up the test fixtures before each test method.
   */
  @Before
  public void setUp() {
    game = new Game();
    bird = new Bird();
    pipe = new Pipe();
    collisionDetector = new CollisionDetector();
    scoreBoard = new ScoreBoard();
  }

  /**
   * Tests the basic runtime wiring by ensuring all objects can be instantiated
   * and the main game can be started without throwing exceptions.
   */
  @Test
  public void testRuntimeWiring() {
    // Verify that all core components can be instantiated
    assertNotNull(bird);
    assertNotNull(pipe);
    assertNotNull(collisionDetector);
    assertNotNull(scoreBoard);
    assertNotNull(game);

    // Verify that the game can be started without exception
    // This test ensures the basic wiring works as expected
    try {
      // We don't actually run the game loop here, just verify setup
      game.getBird();
      game.getPipes();
      game.getScore();
    } catch (Exception e) {
      fail("Game setup should not throw exceptions: " + e.getMessage());
    }
  }

  /**
   * Tests one small core rule: collision detection with ground.
   * This verifies that the collision detection logic works correctly
   * for a simple boundary condition.
   */
  @Test
  public void testCollisionDetectionWithGround() {
    // Create a bird that is at ground level
    Bird groundBird = new Bird();
    // Manually set the bird's position to be at ground level
    // Ground level is SCREEN_HEIGHT - 20 = 600 - 20 = 580
    // Bird height is 30, so birdY + birdHeight = 580 + 30 = 610
    // This should trigger a collision since 610 > 580
    groundBird = new Bird(); // Reset to initial state
    
    // Move the bird down until it hits the ground
    for (int i = 0; i < 100; i++) {
      groundBird.move();
    }
    
    // Create a pipe that doesn't interfere with ground collision
    Pipe testPipe = new Pipe();
    
    // Test that collision is detected when bird hits the ground
    Pipe[] testPipes = {testPipe};
    boolean collisionDetected = collisionDetector.detectCollision(groundBird, testPipes);
    assertTrue("Collision should be detected when bird hits the ground", collisionDetected);
  }

  /**
   * Tests that the score board correctly increments the score.
   */
  @Test
  public void testScoreUpdate() {
    // Initial score should be 0
    assertEquals(0, scoreBoard.getScore());

    // Update score
    scoreBoard.updateScore();

    // Score should now be 1
    assertEquals(1, scoreBoard.getScore());
  }

  /**
   * Tests that the bird's movement logic works correctly.
   */
  @Test
  public void testBirdMovement() {
    // Initial position and velocity
    double initialY = bird.getYPosition();
    double initialVelocity = bird.getVelocity();

    // Move the bird
    bird.move();

    // Velocity should increase due to gravity
    assertTrue("Velocity should increase after moving", bird.getVelocity() > initialVelocity);

    // Y position should change based on velocity
    assertTrue("Y position should change after moving", bird.getYPosition() > initialY);
  }

  /**
   * Tests that the pipe generation works correctly.
   */
  @Test
  public void testPipeGeneration() {
    // Create a new pipe
    Pipe testPipe = new Pipe();

    // Check that pipe is initialized properly
    assertNotNull(testPipe);
    assertTrue("Pipe X position should be set", testPipe.getXPosition() >= 0);
    assertTrue("Top pipe height should be valid", testPipe.getTopPipeHeight() > 0);
    assertTrue("Bottom pipe height should be valid", testPipe.getBottomPipeHeight() > 0);
    assertEquals("Pipe width should match", 60, testPipe.getPipeWidth());
    assertEquals("Pipe gap should match", 150, testPipe.getPipeGap());
  }

  /**
   * Helper method to check if object is not null.
   * @param obj the object to check
   */
  private void assertNotNull(Object obj) {
    if (obj == null) {
      throw new AssertionError("Object should not be null");
    }
  }

  /**
   * Helper method to fail a test.
   * @param message the error message
   */
  private void fail(String message) {
    throw new AssertionError(message);
  }
}