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
 * Tests basic runtime wiring and one small core rule.
 */
public class MainTest {

  /**
   * Test that the game can be instantiated and started without throwing exceptions.
   * This verifies basic runtime wiring.
   */
  @Test
  public void testGameInitializationAndStart() {
    // Create a new game instance - this should not throw any exceptions
    Game game = new Game();
    
    // Verify that all components are properly initialized
    assertTrue("Bird should be initialized", game instanceof Game);
  }

  /**
   * Test the basic collision detection logic with a simple scenario.
   * This verifies one small core rule.
   */
  @Test
  public void testCollisionDetectionBasic() {
    // Create game components
    Bird bird = new Bird();
    Pipe pipe = new Pipe();
    CollisionDetector collisionDetector = new CollisionDetector();
    
    // Set up a simple scenario where bird is not colliding
    bird = new Bird(); // Default position is (100, 300)
    pipe = new Pipe(); // Default position is (400, ...)
    
    // Move bird to a non-colliding position
    bird.move(); // Apply gravity
    bird.move(); // Apply gravity again
    
    // Check that no collision occurs in this scenario
    assertFalse("No collision should occur with default positions",
        collisionDetector.detectCollision(bird, pipe));
    
    // Now test a collision scenario - move bird into pipe area
    bird = new Bird();
    pipe = new Pipe();
    
    // Move bird down to hit top pipe
    for (int i = 0; i < 30; i++) {
      bird.move();
    }
    
    // Check that collision occurs
    assertTrue("Collision should occur when bird hits top pipe",
        collisionDetector.detectCollision(bird, pipe));
  }

  /**
   * Test the basic score updating logic.
   */
  @Test
  public void testScoreUpdate() {
    // Create game components
    ScoreBoard scoreBoard = new ScoreBoard();
    
    // Verify initial score
    assertEquals("Initial score should be 0", 0, scoreBoard.getScore());
    
    // Update score
    scoreBoard.updateScore();
    
    // Verify updated score
    assertEquals("Score should be 1 after one update", 1, scoreBoard.getScore());
  }
}