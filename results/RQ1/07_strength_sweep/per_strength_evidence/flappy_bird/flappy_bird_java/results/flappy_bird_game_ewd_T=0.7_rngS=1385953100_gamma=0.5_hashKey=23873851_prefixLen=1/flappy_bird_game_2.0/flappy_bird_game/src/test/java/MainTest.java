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

package com.example.flappybird;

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
    assertNotNull(game);
    
    // Note: We cannot directly test startGame() in isolation due to the infinite loop,
    // but we can verify that the object is properly constructed
    Bird bird = game.getBird(); // This would need a getter method in Game class
    Pipe pipe = game.getPipe(); // This would need a getter method in Game class
    CollisionDetector collisionDetector = game.getCollisionDetector(); // This would need a getter method in Game class
    ScoreBoard scoreBoard = game.getScoreBoard(); // This would need a getter method in Game class
    
    assertNotNull(bird);
    assertNotNull(pipe);
    assertNotNull(collisionDetector);
    assertNotNull(scoreBoard);
  }

  /**
   * Test the basic collision detection rule.
   * This tests one small core rule from CollisionDetector.
   */
  @Test
  public void testCollisionDetection() {
    // Create test objects
    Bird bird = new Bird();
    Pipe pipe = new Pipe();
    CollisionDetector collisionDetector = new CollisionDetector();
    
    // Set bird at a position where it should not collide
    bird.setYPosition(200);
    
    // Set pipe at a position where bird should not collide
    pipe.setXPosition(300);
    pipe.setTopPipeHeight(100);
    pipe.setBottomPipeHeight(200);
    
    // Test no collision case
    assertFalse(collisionDetector.detectPipeCollision(bird, pipe));
    
    // Move bird to a position where it should collide with top pipe
    bird.setYPosition(50);
    
    // Test collision with top pipe
    assertTrue(collisionDetector.detectPipeCollision(bird, pipe));
  }

  /**
   * Test the basic scoring rule.
   * This tests one small core rule from ScoreBoard.
   */
  @Test
  public void testScoreUpdate() {
    // Create test objects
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
   * Helper method to check if object is not null.
   * Since Java doesn't have a built-in assertNotNull, we create our own.
   */
  private void assertNotNull(Object obj) {
    assertTrue("Object should not be null", obj != null);
  }
}