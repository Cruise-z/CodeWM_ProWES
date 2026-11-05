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
   * Test the core rule: collision detection between bird and pipe.
   * This verifies that the collision detection logic works correctly.
   */
  @Test
  public void testCollisionDetection() {
    // Create instances of game components
    Bird bird = new Bird();
    Pipe pipe = new Pipe();
    CollisionDetector collisionDetector = new CollisionDetector();
    
    // Test case 1: No collision (bird is far away from pipe)
    bird = new Bird(); // Reset bird position
    pipe = new Pipe(); // Reset pipe position
    assertFalse(collisionDetector.detectCollision(bird, pipe));
    
    // Test case 2: Collision with top pipe
    bird = new Bird(); // Reset bird position
    bird.move(); // Move bird down
    pipe = new Pipe(); // Reset pipe position
    pipe.setTopPipeY(100); // Place top pipe very high
    pipe.setBottomPipeY(300); // Place bottom pipe low
    assertTrue(collisionDetector.detectCollision(bird, pipe));
    
    // Test case 3: Collision with bottom pipe
    bird = new Bird(); // Reset bird position
    bird.move(); // Move bird down
    pipe = new Pipe(); // Reset pipe position
    pipe.setTopPipeY(300); // Place top pipe low
    pipe.setBottomPipeY(500); // Place bottom pipe very high
    assertTrue(collisionDetector.detectCollision(bird, pipe));
    
    // Test case 4: Collision with ground
    bird = new Bird(); // Reset bird position
    bird.setYPosition(600); // Place bird at ground level
    pipe = new Pipe(); // Reset pipe position
    assertFalse(collisionDetector.detectCollision(bird, pipe));
    
    // Test case 5: Collision with ceiling
    bird = new Bird(); // Reset bird position
    bird.setYPosition(-10); // Place bird above ceiling
    pipe = new Pipe(); // Reset pipe position
    assertFalse(collisionDetector.detectCollision(bird, pipe));
  }

  /**
   * Test the core rule: score update when bird passes a pipe.
   * This verifies that the scoring logic works correctly.
   */
  @Test
  public void testScoreUpdate() {
    // Create instances of game components
    Bird bird = new Bird();
    Pipe pipe = new Pipe();
    ScoreBoard scoreBoard = new ScoreBoard();
    
    // Initially score should be zero
    assertEquals(0, scoreBoard.getScore());
    
    // Pass the pipe
    pipe.markAsPassed();
    scoreBoard.updateScore();
    
    // Score should now be one
    assertEquals(1, scoreBoard.getScore());
    
    // Pass another pipe
    scoreBoard.updateScore();
    
    // Score should now be two
    assertEquals(2, scoreBoard.getScore());
  }

  /**
   * Helper method to check if an object is not null.
   * This is a simplified version of Assert.assertNotNull for demonstration purposes.
   */
  private void assertNotNull(Object obj) {
    assertTrue("Object should not be null", obj != null);
  }
}