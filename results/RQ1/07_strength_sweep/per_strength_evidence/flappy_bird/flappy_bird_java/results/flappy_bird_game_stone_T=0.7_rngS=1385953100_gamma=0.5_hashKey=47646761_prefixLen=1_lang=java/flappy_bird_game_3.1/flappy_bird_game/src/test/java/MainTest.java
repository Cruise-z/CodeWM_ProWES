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
   * Tests that the game can be instantiated and started without exceptions.
   * This verifies basic runtime wiring.
   */
  @Test
  public void testGameInitializationAndStart() {
    // Create a new game instance
    Game game = new Game();
    
    // Verify that the game initializes correctly
    assertNotNull(game);
    
    // Verify that the game is not running initially
    assertFalse(game.isRunning());
    
    // Verify that the game has a valid score
    assertEquals(0, game.getScore());
  }

  /**
   * Tests the core rule of bird movement.
   * Verifies that the bird's position changes correctly when moved.
   */
  @Test
  public void testBirdMovement() {
    // Create a new bird instance
    Bird bird = new Bird();
    
    // Verify initial position
    assertEquals(100, bird.getXPosition());
    assertEquals(300, bird.getYPosition());
    assertEquals(0, bird.getVelocity());
    
    // Move the bird
    bird.move();
    
    // Verify that the bird's position changed due to gravity
    assertEquals(100, bird.getXPosition()); // X position should remain unchanged
    assertTrue(bird.getYPosition() > 300);   // Y position should increase due to gravity
    assertTrue(bird.getVelocity() > 0);      // Velocity should be positive (falling)
  }

  /**
   * Tests the core rule of pipe generation.
   * Verifies that pipes are generated with appropriate heights.
   */
  @Test
  public void testPipeGeneration() {
    // Create a new pipe instance
    Pipe pipe = new Pipe();
    
    // Verify initial position
    assertEquals(400, pipe.getXPosition());
    
    // Verify that pipe heights are set correctly
    assertTrue(pipe.getTopPipeHeight() > 0);
    assertTrue(pipe.getBottomPipeHeight() > 0);
    
    // Verify that the gap size is maintained
    assertEquals(150, pipe.getGapSize());
  }

  /**
   * Tests the core rule of collision detection.
   * Verifies that collision detection works for boundary conditions.
   */
  @Test
  public void testBoundaryCollisionDetection() {
    // Create a collision detector
    CollisionDetector collisionDetector = new CollisionDetector();
    
    // Test collision with ceiling (bird above top boundary)
    assertTrue(collisionDetector.detectBoundaryCollision(-10, 600));
    
    // Test collision with ground (bird below bottom boundary)
    assertTrue(collisionDetector.detectBoundaryCollision(610, 600));
    
    // Test no collision (bird within boundaries)
    assertFalse(collisionDetector.detectBoundaryCollision(300, 600));
  }

  /**
   * Tests the core rule of scoring.
   * Verifies that score is updated correctly when bird passes a pipe.
   */
  @Test
  public void testScoreUpdate() {
    // Create a score board
    ScoreBoard scoreBoard = new ScoreBoard();
    
    // Verify initial score
    assertEquals(0, scoreBoard.getScore());
    
    // Update score
    int newScore = scoreBoard.updateScore();
    
    // Verify score was incremented
    assertEquals(1, newScore);
    assertEquals(1, scoreBoard.getScore());
  }
}