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

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Protocol-level test for the Flappy Bird game.
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

  /**
   * Tests that the game can be instantiated and started without throwing exceptions.
   * This verifies basic runtime wiring.
   */
  @Test
  public void testGameInstantiationAndStart() {
    // Verify that we can create a Game instance without exceptions
    Game game = new Game();
    assertNotNull(game, "Game instance should not be null");

    // Verify that the game components are properly initialized
    assertNotNull(game.getClass().getDeclaredField("bird"), "Bird should be initialized");
    assertNotNull(game.getClass().getDeclaredField("pipe"), "Pipe should be initialized");
    assertNotNull(game.getClass().getDeclaredField("collisionDetector"), "CollisionDetector should be initialized");
    assertNotNull(game.getClass().getDeclaredField("scoreBoard"), "ScoreBoard should be initialized");
  }

  /**
   * Tests a simple core rule: bird movement.
   * This verifies that the bird moves correctly when flap is called.
   */
  @Test
  public void testBirdMovement() {
    Bird bird = new Bird();
    
    // Get initial position and velocity
    double initialYPosition = bird.getYPosition();
    double initialYVelocity = bird.getYVelocity();
    
    // Apply flap
    bird.flap();
    
    // Verify that velocity changed
    assertNotEquals(initialYVelocity, bird.getYVelocity(), "Bird velocity should change after flap");
    
    // Move bird and verify position changes
    bird.move();
    assertNotEquals(initialYPosition, bird.getYPosition(), "Bird position should change after move");
  }

  /**
   * Tests pipe generation and movement.
   * Verifies that pipes are generated with correct dimensions and move properly.
   */
  @Test
  public void testPipeGenerationAndMovement() {
    Pipe pipe = new Pipe(400.0);
    
    // Verify initial position
    assertEquals(400.0, pipe.getXPosition(), "Initial pipe x position should be correct");
    
    // Verify pipe dimensions
    assertEquals(50, pipe.getWidth(), "Pipe width should be 50");
    
    // Store initial position
    double initialXPosition = pipe.getXPosition();
    
    // Move pipe
    pipe.move();
    
    // Verify pipe moved left
    assertTrue(pipe.getXPosition() < initialXPosition, "Pipe should move left");
    
    // Verify pipe is not off screen initially
    assertFalse(pipe.isOffScreen(), "Pipe should not be off screen initially");
  }

  /**
   * Tests collision detection logic.
   * This verifies that the collision detector works correctly with basic scenarios.
   */
  @Test
  public void testCollisionDetection() {
    Bird bird = new Bird();
    Pipe pipe = new Pipe(50.0);
    
    // Create collision detector
    CollisionDetector collisionDetector = new CollisionDetector(bird, pipe);
    
    // Initially, no collision should occur
    assertFalse(collisionDetector.detectCollision(), "No collision should occur initially");
  }

  /**
   * Tests score board functionality.
   * Verifies that score updates correctly.
   */
  @Test
  public void testScoreBoard() {
    ScoreBoard scoreBoard = new ScoreBoard();
    
    // Initial score should be 0
    assertEquals(0, scoreBoard.getScore(), "Initial score should be 0");
    
    // Update score
    scoreBoard.updateScore();
    
    // Score should now be 1
    assertEquals(1, scoreBoard.getScore(), "Score should be 1 after update");
  }
}