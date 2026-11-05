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
  public void testGameInstantiationAndStart() {
    // Create a new game instance - this should not throw any exceptions
    Game game = new Game();
    
    // Verify that all components are properly initialized
    assertNotNull(game);
    assertNotNull(game.bird);
    assertNotNull(game.pipe);
    assertNotNull(game.collisionDetector);
    assertNotNull(game.scoreBoard);
  }

  /**
   * Test the core collision detection rule with a simple case.
   * This verifies that collision detection works correctly for a basic scenario.
   */
  @Test
  public void testSimpleCollisionDetection() {
    // Create game components
    Bird bird = new Bird();
    Pipe pipe = new Pipe();
    CollisionDetector collisionDetector = new CollisionDetector();
    
    // Set up a simple scenario where bird and pipe don't collide
    bird = new Bird(); // Default position: x=100, y=250
    pipe = new Pipe(); // Default position: x=400, topHeight=200, bottomHeight=200
    
    // Move bird to a position where no collision should occur
    bird.move(); // Should move bird down due to gravity
    
    // Check that no collision occurs initially
    assertFalse(collisionDetector.detectCollision(bird, pipe));
    
    // Move bird to a position where collision should occur
    // Set bird position to overlap with top pipe
    bird = new Bird();
    bird.flap(); // Reset velocity to jump up
    bird.move(); // Move up once
    bird.move(); // Move up again
    
    // Check that collision occurs when bird overlaps with top pipe
    assertTrue(collisionDetector.detectCollision(bird, pipe));
  }

  /**
   * Test the score update functionality.
   * Verifies that the score board correctly increments when a pipe is passed.
   */
  @Test
  public void testScoreUpdate() {
    // Create game components
    ScoreBoard scoreBoard = new ScoreBoard();
    Pipe pipe = new Pipe();
    
    // Verify initial score
    assertEquals(0, scoreBoard.getScore());
    
    // Update score
    scoreBoard.updateScore();
    
    // Check that score was incremented
    assertEquals(1, scoreBoard.getScore());
    
    // Reset score
    scoreBoard.resetScore();
    
    // Check that score was reset
    assertEquals(0, scoreBoard.getScore());
  }

  /**
   * Helper method to check if object is not null.
   * This is a simple utility to avoid importing additional libraries.
   */
  private void assertNotNull(Object obj) {
    assertTrue("Object should not be null", obj != null);
  }
}