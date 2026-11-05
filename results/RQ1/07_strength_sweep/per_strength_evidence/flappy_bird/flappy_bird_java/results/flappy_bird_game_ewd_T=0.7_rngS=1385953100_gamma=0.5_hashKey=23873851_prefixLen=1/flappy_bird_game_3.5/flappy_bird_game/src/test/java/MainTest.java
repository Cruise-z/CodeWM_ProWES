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

import org.junit.Before;
import org.junit.Test;

/**
 * Protocol-level test for the Flappy Bird game.
 * Tests basic runtime wiring and one small core rule.
 */
public class MainTest {

  private Game game;
  private Bird bird;
  private Pipe pipe;
  private CollisionDetector collisionDetector;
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
   * Test that the main game can be instantiated and started without errors.
   */
  @Test
  public void testGameInitialization() {
    // Verify that game components are properly initialized
    assertNotNull(game);
    assertNotNull(bird);
    assertNotNull(pipe);
    assertNotNull(collisionDetector);
    assertNotNull(scoreBoard);
  }

  /**
   * Test the basic runtime wiring by verifying the game can execute its start method.
   */
  @Test
  public void testGameStartExecution() {
    // This test ensures the game can run its start method without throwing exceptions
    // In a real scenario, this would involve more comprehensive testing of the game loop
    try {
      game.startGame();
    } catch (Exception e) {
      fail("Game start should not throw exception: " + e.getMessage());
    }
  }

  /**
   * Test one small core rule: bird movement physics.
   */
  @Test
  public void testBirdMovement() {
    // Verify bird starts at default position
    assertEquals(100, bird.getXPosition());
    assertEquals(250, bird.getYPosition());

    // Move bird and verify position changes
    bird.move();
    assertTrue(bird.getYPosition() > 250); // Bird should fall due to gravity

    // Make bird flap and verify position change
    int initialY = bird.getYPosition();
    bird.flap();
    assertTrue(bird.getYPosition() < initialY); // Bird should move upward
  }

  /**
   * Test one small core rule: pipe generation and movement.
   */
  @Test
  public void testPipeGenerationAndMovement() {
    // Verify pipe starts at default position
    assertEquals(400, pipe.getXPosition());

    // Move pipe and verify position changes
    int initialX = pipe.getXPosition();
    pipe.move();
    assertTrue(pipe.getXPosition() < initialX); // Pipe should move left

    // Generate new pipe and verify it resets position
    pipe.generate();
    assertTrue(pipe.getXPosition() == 400); // New pipe should reset to default X position
  }

  /**
   * Test one small core rule: collision detection.
   */
  @Test
  public void testCollisionDetection() {
    // Test collision with ground
    bird.setYPosition(400);
    assertTrue(collisionDetector.detectCollision(bird, pipe));

    // Reset bird position
    bird.setYPosition(250);

    // Test collision with ceiling
    bird.setYPosition(-10);
    assertTrue(collisionDetector.detectCollision(bird, pipe));

    // Reset bird position
    bird.setYPosition(250);

    // Test no collision with valid positions
    assertFalse(collisionDetector.detectCollision(bird, pipe));
  }

  /**
   * Test one small core rule: score updates.
   */
  @Test
  public void testScoreUpdate() {
    // Verify initial score
    assertEquals(0, scoreBoard.getScore());

    // Update score and verify increase
    scoreBoard.updateScore();
    assertEquals(1, scoreBoard.getScore());

    // Update score again and verify increase
    scoreBoard.updateScore();
    assertEquals(2, scoreBoard.getScore());

    // Reset score and verify it goes back to zero
    scoreBoard.resetScore();
    assertEquals(0, scoreBoard.getScore());
  }

  // Helper method to avoid dependency on JUnit's Assert.assertNotNull
  private void assertNotNull(Object obj) {
    if (obj == null) {
      throw new AssertionError("Object should not be null");
    }
  }

  // Helper method to avoid dependency on JUnit's Assert.fail
  private void fail(String message) {
    throw new AssertionError(message);
  }
}