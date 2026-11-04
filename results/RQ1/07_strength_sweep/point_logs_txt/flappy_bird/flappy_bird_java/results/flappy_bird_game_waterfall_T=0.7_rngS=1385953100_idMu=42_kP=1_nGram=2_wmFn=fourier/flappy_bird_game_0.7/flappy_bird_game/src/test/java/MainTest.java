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
   * Tests that the game can be instantiated and started without throwing exceptions.
   * This verifies basic runtime wiring.
   */
  @Test
  public void testGameInitializationAndStart() {
    // Create a new game instance
    Game game = new Game();
    
    // Verify that game components are properly initialized
    assertNotNull(game);
    assertNotNull(game.bird);
    assertNotNull(game.pipe);
    assertNotNull(game.collisionDetector);
    assertNotNull(game.scoreBoard);
  }

  /**
   * Tests the core collision detection rule with a simple scenario.
   * Verifies that collision is correctly detected when bird hits pipe.
   */
  @Test
  public void testSimpleCollisionDetection() {
    // Create game components
    Bird bird = new Bird();
    Pipe pipe = new Pipe();
    CollisionDetector collisionDetector = new CollisionDetector();
    
    // Position bird to collide with top pipe
    bird = new Bird();
    bird.move(); // Apply gravity to set initial position
    
    // Set pipe position to cause collision
    pipe = new Pipe();
    pipe.move(); // Move pipe to x=397
    pipe.move(); // Move pipe to x=394
    
    // Verify collision occurs
    boolean collision = collisionDetector.detectCollision(bird, pipe);
    assertTrue("Collision should be detected", collision);
  }

  /**
   * Tests that the score updates correctly when bird passes a pipe.
   */
  @Test
  public void testScoreUpdate() {
    // Create game components
    Pipe pipe = new Pipe();
    ScoreBoard scoreBoard = new ScoreBoard();
    
    // Initially score should be 0
    assertEquals(0, scoreBoard.getScore());
    
    // Update score when passing pipe
    int newScore = scoreBoard.updateScore(pipe);
    
    // Score should now be 1
    assertEquals(1, newScore);
    assertEquals(1, scoreBoard.getScore());
    
    // Updating again should not change score since pipe is marked as passed
    int secondUpdate = scoreBoard.updateScore(pipe);
    assertEquals(1, secondUpdate);
    assertEquals(1, scoreBoard.getScore());
  }

  /**
   * Helper method to check if object is not null.
   * @param obj Object to check
   */
  private void assertNotNull(Object obj) {
    assertTrue("Object should not be null", obj != null);
  }
}