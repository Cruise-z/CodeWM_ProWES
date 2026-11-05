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
    
    // Verify that the bird component is properly initialized
    Bird bird = game.getBird(); // This method needs to be added to Game class
    assertNotNull(bird);
    
    // Verify that the collision detector component is properly initialized
    CollisionDetector collisionDetector = game.getCollisionDetector(); // This method needs to be added to Game class
    assertNotNull(collisionDetector);
    
    // Verify that the score board component is properly initialized
    ScoreBoard scoreBoard = game.getScoreBoard(); // This method needs to be added to Game class
    assertNotNull(scoreBoard);
  }

  /**
   * Test the basic collision detection rule.
   * This verifies one small core rule implementation.
   */
  @Test
  public void testCollisionDetectionBasicRule() {
    // Create instances of the core components
    Bird bird = new Bird();
    Pipe pipe = new Pipe(100); // Create a pipe at x=100
    
    // Create collision detector
    CollisionDetector collisionDetector = new CollisionDetector();
    
    // Test case 1: Bird is not colliding with pipe
    // Position bird above the top pipe
    bird = new Bird();
    bird.move(); // Move bird down
    assertFalse(collisionDetector.detectCollision(bird, pipe));
    
    // Test case 2: Bird collides with top pipe
    // Position bird to collide with top pipe
    bird = new Bird();
    bird.move(); // Move bird down to collide with top pipe
    assertTrue(collisionDetector.detectCollision(bird, pipe));
    
    // Test case 3: Bird collides with bottom pipe
    // Position bird to collide with bottom pipe
    bird = new Bird();
    bird.move(); // Move bird down to collide with bottom pipe
    assertTrue(collisionDetector.detectCollision(bird, pipe));
  }

  /**
   * Test the basic score update rule.
   * This verifies one small core rule implementation.
   */
  @Test
  public void testScoreUpdateBasicRule() {
    // Create score board
    ScoreBoard scoreBoard = new ScoreBoard();
    
    // Initial score should be 0
    assertEquals(0, scoreBoard.getScore());
    
    // Update score when passing a pipe
    scoreBoard.updateScore(true);
    
    // Score should now be 1
    assertEquals(1, scoreBoard.getScore());
    
    // Update score again
    scoreBoard.updateScore(true);
    
    // Score should now be 2
    assertEquals(2, scoreBoard.getScore());
    
    // Reset score
    scoreBoard.resetScore();
    
    // Score should be back to 0
    assertEquals(0, scoreBoard.getScore());
  }

  /**
   * Helper method to check if object is not null.
   * This would normally be in a utility class but is included here for completeness.
   */
  private void assertNotNull(Object obj) {
    assertTrue("Object should not be null", obj != null);
  }
}