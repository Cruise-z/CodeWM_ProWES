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
    
    // Verify that the game components were initialized correctly
    assertNotNull(game);
    
    // Test that we can call flap without issues
    game.flap();
    
    // Test that we can get the initial score
    int initialScore = game.getScore();
    assertEquals(0, initialScore);
  }

  /**
   * Test the core collision detection rule with a simple scenario.
   * This verifies one small core rule implementation.
   */
  @Test
  public void testCollisionDetectionBasic() {
    // Create game components
    Bird bird = new Bird();
    Pipe pipe = new Pipe();
    CollisionDetector collisionDetector = new CollisionDetector();
    
    // Set up a scenario where there's no collision
    bird = new Bird(); // Default position is (100, 300)
    pipe = new Pipe(); // Default position is (800, 300) with gap 150
    
    // Bird is far from pipe, no collision expected
    assertFalse(collisionDetector.detectCollision(bird, pipe, 600));
    
    // Move bird to a position where it might collide
    bird = new Bird();
    bird.flap(); // Make bird go up
    bird.move(); // Apply gravity
    bird.move();
    
    // Move pipe closer
    pipe = new Pipe();
    pipe.move(); // Move pipe left
    pipe.move();
    
    // Check collision - should still be false in this simple case
    assertFalse(collisionDetector.detectCollision(bird, pipe, 600));
  }

  /**
   * Test that the score board correctly updates.
   */
  @Test
  public void testScoreUpdate() {
    ScoreBoard scoreBoard = new ScoreBoard();
    
    // Initial score should be 0
    assertEquals(0, scoreBoard.getScore());
    
    // Update score
    scoreBoard.updateScore();
    
    // Score should now be 1
    assertEquals(1, scoreBoard.getScore());
    
    // Reset score
    scoreBoard.resetScore();
    
    // Score should be back to 0
    assertEquals(0, scoreBoard.getScore());
  }

  /**
   * Helper method to verify non-null objects.
   * This is a simple replacement for assertNotnull which might not be available
   * in older JUnit versions.
   */
  private void assertNotNull(Object obj) {
    assertTrue("Object should not be null", obj != null);
  }
}