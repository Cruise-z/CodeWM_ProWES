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
 * This test verifies the basic runtime wiring and one small core rule.
 */
public class MainTest {

  /**
   * Tests the basic runtime wiring by ensuring the game can be instantiated and started.
   */
  @Test
  public void testGameInstantiationAndStart() {
    // Verify that Game can be instantiated without throwing exceptions
    Game game = new Game();
    
    // Verify that the game initializes correctly
    assertNotNull(game);
    
    // Verify that the game components are properly initialized
    Bird bird = game.getBird(); // This method should exist according to the design
    assertNotNull(bird);
    
    ScoreBoard scoreBoard = game.getScoreBoard(); // This method should exist according to the design
    assertNotNull(scoreBoard);
    
    CollisionDetector collisionDetector = game.getCollisionDetector(); // This method should exist according to the design
    assertNotNull(collisionDetector);
  }

  /**
   * Tests a small core rule: collision detection with ground.
   * This test ensures that the collision detector correctly identifies when the bird hits the ground.
   */
  @Test
  public void testCollisionWithGround() {
    // Create a game instance
    Game game = new Game();
    
    // Get the collision detector
    CollisionDetector detector = game.getCollisionDetector();
    
    // Get the bird
    Bird bird = game.getBird();
    
    // Move the bird down until it hits the ground
    // Note: We're assuming a simple scenario where the bird starts at a certain height
    // and falls due to gravity, eventually hitting the ground
    
    // Simulate the bird falling and hitting the ground
    bird.setYPosition(580); // Near the bottom of the screen
    
    // Create a pipe array for the test
    Pipe[] pipes = new Pipe[1];
    pipes[0] = null; // No pipes for this test
    
    // Check collision - should be true because bird hits ground
    boolean collision = detector.detectCollision(bird, pipes);
    
    assertTrue("Bird should collide with ground", collision);
  }

  /**
   * Tests a small core rule: collision detection with ceiling.
   * This test ensures that the collision detector correctly identifies when the bird hits the ceiling.
   */
  @Test
  public void testCollisionWithCeiling() {
    // Create a game instance
    Game game = new Game();
    
    // Get the collision detector
    CollisionDetector detector = game.getCollisionDetector();
    
    // Get the bird
    Bird bird = game.getBird();
    
    // Position bird at the top of the screen
    bird.setYPosition(20); // Near the top of the screen
    
    // Create a pipe array for the test
    Pipe[] pipes = new Pipe[1];
    pipes[0] = null; // No pipes for this test
    
    // Check collision - should be true because bird hits ceiling
    boolean collision = detector.detectCollision(bird, pipes);
    
    assertTrue("Bird should collide with ceiling", collision);
  }

  /**
   * Tests a small core rule: score updates when bird passes pipes.
   * This test ensures that the score board correctly increments when bird passes pipes.
   */
  @Test
  public void testScoreUpdate() {
    // Create a game instance
    Game game = new Game();
    
    // Get the score board
    ScoreBoard scoreBoard = game.getScoreBoard();
    
    // Get initial score
    int initialScore = scoreBoard.getScore();
    
    // Call update score method
    scoreBoard.updateScore();
    
    // Check that score increased by one
    assertEquals("Score should increase by 1", initialScore + 1, scoreBoard.getScore());
  }

  /**
   * Helper method to check if an object is not null.
   * This is a simplified version to avoid using additional libraries.
   */
  private void assertNotNull(Object obj) {
    if (obj == null) {
      throw new AssertionError("Object should not be null");
    }
  }
}