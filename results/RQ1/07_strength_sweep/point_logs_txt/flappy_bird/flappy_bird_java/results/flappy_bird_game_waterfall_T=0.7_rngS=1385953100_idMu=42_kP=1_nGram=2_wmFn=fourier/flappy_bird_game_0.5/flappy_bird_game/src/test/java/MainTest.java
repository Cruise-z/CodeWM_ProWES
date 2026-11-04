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
    
    // Verify that the game components are properly initialized
    assertNotNull(game);
    assertNotNull(game.bird);
    assertNotNull(game.pipe);
    assertNotNull(game.collisionDetector);
    assertNotNull(game.scoreBoard);
  }

  /**
   * Test the core rule: collision detection between bird and pipe.
   * This verifies one small core rule implementation.
   */
  @Test
  public void testCollisionDetection() {
    // Create a bird at a position that should collide with a pipe
    Bird bird = new Bird(100, 100);
    
    // Create a pipe with a gap that the bird will collide with
    Pipe pipe = new Pipe(100);
    
    // Set pipe heights to create a collision scenario
    // Top pipe height: 50, Bottom pipe height: 200 (gap: 150)
    pipe.topPipeHeight = 50;
    pipe.bottomPipeHeight = 200;
    
    // Create collision detector
    CollisionDetector collisionDetector = new CollisionDetector();
    
    // Verify that collision is detected when bird is in the pipe gap
    assertTrue(collisionDetector.detectCollision(bird, pipe));
  }

  /**
   * Test the core rule: score updating when bird passes a pipe.
   * This verifies one small core rule implementation.
   */
  @Test
  public void testScoreUpdate() {
    // Create a new scoreboard
    ScoreBoard scoreBoard = new ScoreBoard();
    
    // Verify initial score is 0
    assertEquals(0, scoreBoard.getScore());
    
    // Update score when bird passes a pipe
    scoreBoard.updateScore(true);
    
    // Verify score is incremented
    assertEquals(1, scoreBoard.getScore());
    
    // Reset score
    scoreBoard.resetScore();
    
    // Verify score is back to 0
    assertEquals(0, scoreBoard.getScore());
  }

  /**
   * Helper method to check if object is not null.
   * This is a simplified version of Assert.assertNotNull for clarity.
   */
  private void assertNotNull(Object obj) {
    assertTrue("Object should not be null", obj != null);
  }
}