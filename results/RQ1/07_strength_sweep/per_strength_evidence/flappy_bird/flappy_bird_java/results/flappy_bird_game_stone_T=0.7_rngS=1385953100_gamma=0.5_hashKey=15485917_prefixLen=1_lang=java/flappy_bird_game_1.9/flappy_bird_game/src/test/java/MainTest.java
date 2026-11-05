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
   * This is a smoke test to verify the core components are properly connected.
   */
  @Test
  public void testGameInstantiationAndStart() {
    // Verify that we can instantiate the game without exceptions
    Game game = new Game();
    
    // Verify that the game components are properly initialized
    assertNotNull(game);
    
    // Note: We cannot fully test the game loop here due to the use of Thread.sleep(),
    // but we can verify the initialization and basic state management.
  }

  /**
   * Tests a small core rule: collision detection between bird and pipe.
   * This verifies that the collision detection logic works correctly for a simple case.
   */
  @Test
  public void testCollisionDetection() {
    // Create instances of game components
    Bird bird = new Bird();
    Pipe pipe = new Pipe(100); // Position the pipe at x=100
    
    // Create collision detector
    CollisionDetector collisionDetector = new CollisionDetector();
    
    // Test case 1: No collision (bird is far from pipe)
    bird = new Bird(); // Reset bird to initial position
    assertFalse(collisionDetector.detectCollision(bird, pipe));
    
    // Test case 2: Collision occurs (bird is overlapping with pipe)
    // Move bird close to the pipe
    bird = new Bird();
    bird.move(); // Apply some movement to the bird
    
    // Adjust pipe position to create overlap
    pipe = new Pipe(50); // Place pipe closer to bird's starting position
    
    // Verify that collision is detected when bird overlaps with pipe
    assertTrue(collisionDetector.detectCollision(bird, pipe));
  }

  /**
   * Tests score update functionality.
   * Ensures that the score board correctly increments when a pipe is passed.
   */
  @Test
  public void testScoreUpdate() {
    // Create instances
    Pipe pipe = new Pipe(100);
    ScoreBoard scoreBoard = new ScoreBoard();
    
    // Initially score should be zero
    assertEquals(0, scoreBoard.getScore());
    
    // Update score when passing the pipe
    int newScore = scoreBoard.updateScore(pipe);
    
    // Score should now be 1
    assertEquals(1, newScore);
    assertEquals(1, scoreBoard.getScore());
    
    // Updating again should not increase score since pipe is already marked as passed
    int secondUpdateScore = scoreBoard.updateScore(pipe);
    assertEquals(1, secondUpdateScore);
    assertEquals(1, scoreBoard.getScore());
  }
  
  /**
   * Helper method to check if an object is not null.
   * This is a simplified replacement for Assert.assertNotNull
   * which might not be available in older JUnit versions.
   */
  private void assertNotNull(Object obj) {
    if (obj == null) {
      throw new AssertionError("Object should not be null");
    }
  }
}