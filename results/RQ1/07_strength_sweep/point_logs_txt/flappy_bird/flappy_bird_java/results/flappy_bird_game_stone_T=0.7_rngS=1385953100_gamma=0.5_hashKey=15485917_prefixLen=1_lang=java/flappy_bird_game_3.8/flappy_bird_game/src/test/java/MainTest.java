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
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

  /**
   * Tests the basic runtime wiring by ensuring the game can be instantiated and started.
   * This validates the core dependency injection and orchestration.
   */
  @Test
  public void testGameInstantiationAndStart() {
    // Verify that Game can be instantiated without exception
    Game game = new Game();
    
    // Verify that the game components are properly initialized
    assertNotNull(game.getBird());
    assertNotNull(game.getPipes());
    assertNotNull(game.getCollisionDetector());
    assertNotNull(game.getScoreBoard());
    
    // Verify initial game state
    assertEquals(0, game.getScore());
  }

  /**
   * Tests a small core rule: collision detection between bird and pipe.
   * This validates the pure rule implementation in CollisionDetector.
   */
  @Test
  public void testPipeCollisionDetection() {
    // Create a game instance
    Game game = new Game();
    
    // Create a bird at a position that should collide with a pipe
    Bird bird = game.getBird();
    
    // Move bird to a position near the top of the screen
    bird.move(); // Apply gravity
    bird.move(); // Apply gravity again
    
    // Create a pipe at a position that would collide with the bird
    Pipe pipe = new Pipe(50.0); // Position the pipe at x=50
    pipe.generate(); // Generate pipe heights
    
    // Check if collision occurs
    boolean collision = game.getCollisionDetector().checkPipeCollision(bird, pipe);
    
    // Since bird is at y ~250 and pipe starts at y=0, we expect a collision
    assertTrue("Bird should collide with pipe", collision);
  }

  /**
   * Tests a small core rule: ground collision detection.
   * This validates the pure rule implementation in CollisionDetector.
   */
  @Test
  public void testGroundCollisionDetection() {
    // Create a game instance
    Game game = new Game();
    
    // Get bird from game
    Bird bird = game.getBird();
    
    // Simulate bird hitting the ground
    // Move bird down until it reaches ground level (y = 400 - height)
    for (int i = 0; i < 100; i++) {
      bird.move();
    }
    
    // Check if ground collision occurs
    boolean collision = game.getCollisionDetector().checkGroundCollision(bird);
    
    // Verify that collision is detected when bird hits ground
    assertTrue("Bird should collide with ground", collision);
  }

  /**
   * Tests a small core rule: ceiling collision detection.
   * This validates the pure rule implementation in CollisionDetector.
   */
  @Test
  public void testCeilingCollisionDetection() {
    // Create a game instance
    Game game = new Game();
    
    // Get bird from game
    Bird bird = game.getBird();
    
    // Simulate bird going above ceiling by manually setting negative y position
    bird = new Bird();
    bird = game.getBird();
    
    // Apply enough upward force to make bird go above ceiling
    bird.flap(); // Apply flap force
    bird.flap(); // Apply flap force again
    
    // Check if ceiling collision occurs
    boolean collision = game.getCollisionDetector().checkCeilingCollision(bird);
    
    // Verify that collision is detected when bird hits ceiling
    assertTrue("Bird should collide with ceiling", collision);
  }

  /**
   * Tests score updates functionality.
   * This validates the pure rule implementation in ScoreBoard.
   */
  @Test
  public void testScoreUpdate() {
    // Create a game instance
    Game game = new Game();
    
    // Get score board from game
    ScoreBoard scoreBoard = game.getScoreBoard();
    
    // Verify initial score
    assertEquals(0, scoreBoard.getScore());
    
    // Update score
    scoreBoard.updateScore();
    
    // Verify score increased
    assertEquals(1, scoreBoard.getScore());
    
    // Update score again
    scoreBoard.updateScore();
    
    // Verify score increased again
    assertEquals(2, scoreBoard.getScore());
  }

  /**
   * Helper method to verify object is not null.
   * This is a simple utility to avoid repeated null checks.
   */
  private void assertNotNull(Object obj) {
    assertTrue("Object should not be null", obj != null);
  }
}