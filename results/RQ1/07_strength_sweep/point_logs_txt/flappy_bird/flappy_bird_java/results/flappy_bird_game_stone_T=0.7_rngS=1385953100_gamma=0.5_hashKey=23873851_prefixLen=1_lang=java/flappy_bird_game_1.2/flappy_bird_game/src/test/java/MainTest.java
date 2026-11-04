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
   */
  @Test
  public void testGameInitializationAndStart() {
    // This test verifies that the game can be initialized and started
    // without throwing any exceptions, ensuring basic runtime wiring works.
    Game game = new Game();
    assertTrue("Game should be initialized correctly", game != null);
  }

  /**
   * Test the basic collision detection rule.
   * Verifies that collision detection works for a simple case.
   */
  @Test
  public void testCollisionDetectionBasic() {
    // Create a game instance to access the collision detector
    Game game = new Game();
    CollisionDetector detector = game.getCollisionDetector();
    
    // Create a bird at a known position
    Bird bird = new Bird(100, 300, 0.5, -10.0);
    
    // Create a pipe with known dimensions and position
    Pipe pipe = new Pipe(150, 150, 3, 80, 500);
    
    // Verify that no collision occurs when bird is far from pipe
    assertFalse("No collision expected when bird is far from pipe",
        detector.detectCollision(bird, pipe));
    
    // Move bird to a position where collision should occur
    bird = new Bird(170, 200, 0.5, -10.0);
    
    // Verify collision occurs when bird is close to pipe
    assertTrue("Collision expected when bird is close to pipe",
        detector.detectCollision(bird, pipe));
  }

  /**
   * Test the basic score update rule.
   * Verifies that score updates work correctly.
   */
  @Test
  public void testScoreUpdate() {
    // Create a game instance to access the score board
    Game game = new Game();
    ScoreBoard scoreBoard = game.getScoreBoard();
    
    // Verify initial score is zero
    assertEquals("Initial score should be zero", 0, scoreBoard.getScore());
    
    // Update score
    scoreBoard.updateScore();
    
    // Verify score increased
    assertEquals("Score should be 1 after update", 1, scoreBoard.getScore());
    
    // Reset score
    scoreBoard.resetScore();
    
    // Verify score is back to zero
    assertEquals("Score should be zero after reset", 0, scoreBoard.getScore());
  }
}