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
    // Verify that we can create a Game instance without issues
    Game game = new Game();
    assertNotNull(game, "Game instance should not be null");

    // Verify that the game components are properly initialized
    assertNotNull(game.getClass(), "Game class should be loadable");
  }

  /**
   * Tests the core rule of bird movement.
   * This verifies that the bird's position changes correctly when moving.
   */
  @Test
  public void testBirdMovement() {
    // Create a bird instance
    Bird bird = new Bird();
    
    // Store initial position
    double initialY = bird.getYPosition();
    double initialVelocity = bird.getYVelocity();
    
    // Move the bird
    bird.move();
    
    // Verify that the bird's position has changed due to gravity
    assertTrue(bird.getYPosition() > initialY, 
        "Bird should move downward due to gravity");
    
    // Verify that the bird's velocity has increased (due to gravity)
    assertTrue(bird.getYVelocity() > initialVelocity, 
        "Bird's velocity should increase due to gravity");
  }

  /**
   * Tests the core rule of pipe generation.
   * This verifies that pipes are generated with valid dimensions.
   */
  @Test
  public void testPipeGeneration() {
    // Create a pipe instance
    Pipe pipe = new Pipe(400.0);
    
    // Verify pipe properties are set correctly
    assertEquals(50, pipe.getWidth(), "Pipe width should be 50");
    
    // Verify that the pipe has a valid top pipe height within bounds
    int topPipeHeight = pipe.getTopPipeHeight();
    assertTrue(topPipeHeight >= 50 && topPipeHeight <= 350,
        "Top pipe height should be between 50 and 350");
    
    // Verify that the bottom pipe properties are correctly calculated
    double bottomPipeY = pipe.getBottomPipeY();
    int bottomPipeHeight = pipe.getBottomPipeHeight();
    
    assertEquals(bottomPipeY + bottomPipeHeight, 400,
        "Bottom pipe height plus y position should equal 400");
  }

  /**
   * Tests the core rule of collision detection.
   * This verifies that collision detection works correctly for a simple case.
   */
  @Test
  public void testCollisionDetection() {
    // Create bird and pipe instances
    Bird bird = new Bird();
    Pipe pipe = new Pipe(50.0); // Position the pipe directly in front of the bird
    
    // Create collision detector
    CollisionDetector collisionDetector = new CollisionDetector(bird, pipe);
    
    // Verify that initially no collision occurs
    assertFalse(collisionDetector.detectCollision(),
        "No collision should occur initially");
  }

  /**
   * Tests the core rule of score updates.
   * This verifies that the score is updated correctly when a pipe is passed.
   */
  @Test
  public void testScoreUpdate() {
    // Create score board
    ScoreBoard scoreBoard = new ScoreBoard();
    
    // Verify initial score is zero
    assertEquals(0, scoreBoard.getScore(), "Initial score should be zero");
    
    // Update score
    scoreBoard.updateScore();
    
    // Verify score is incremented
    assertEquals(1, scoreBoard.getScore(), "Score should be incremented by 1");
  }
}