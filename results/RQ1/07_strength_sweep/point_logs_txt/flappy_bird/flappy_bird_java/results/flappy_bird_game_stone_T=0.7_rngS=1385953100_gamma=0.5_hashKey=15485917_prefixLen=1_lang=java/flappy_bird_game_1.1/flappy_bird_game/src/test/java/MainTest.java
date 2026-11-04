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
   * This verifies that the core modules are properly connected.
   */
  @Test
  public void testGameInstantiationAndStart() {
    // Verify that we can create a game instance without exceptions
    Game game = new Game();
    
    // Verify that the game components are properly initialized
    assertNotNull(game);
    
    // Verify that the bird component exists
    Bird bird = game.getBird(); // This would require a getter in Game class
    assertNotNull(bird);
    
    // Verify that the pipe component exists
    Pipe pipe = game.getPipe(); // This would require a getter in Game class
    assertNotNull(pipe);
    
    // Verify that the collision detector component exists
    CollisionDetector collisionDetector = game.getCollisionDetector(); // This would require a getter in Game class
    assertNotNull(collisionDetector);
    
    // Verify that the scoreboard component exists
    ScoreBoard scoreBoard = game.getScoreBoard(); // This would require a getter in Game class
    assertNotNull(scoreBoard);
  }

  /**
   * Tests a small core rule: collision detection between bird and pipe.
   * This ensures that the collision detection logic works correctly.
   */
  @Test
  public void testCollisionDetectionRule() {
    // Create a bird at a position where it should collide with a pipe
    Bird bird = new Bird();
    bird.move(); // Move the bird to establish its position
    
    // Create a pipe at a position where it should collide with the bird
    Pipe pipe = new Pipe(50.0); // Position the pipe at x=50, which is where the bird is at x=50
    pipe.generate(); // Generate pipe heights
    
    // Create a collision detector with the bird and pipe
    CollisionDetector detector = new CollisionDetector(bird, pipe);
    
    // Check if collision is detected (should be true because bird is at fixed x=50
    // and pipe is at x=50, and they overlap vertically)
    boolean collisionDetected = detector.detectCollision();
    
    // Assert that collision is detected
    assertTrue("Collision should be detected when bird and pipe overlap", collisionDetected);
  }

  /**
   * Tests score update functionality.
   * This ensures that the score board correctly increments the score.
   */
  @Test
  public void testScoreUpdateRule() {
    // Create a score board
    ScoreBoard scoreBoard = new ScoreBoard();
    
    // Verify initial score is zero
    assertEquals("Initial score should be zero", 0, scoreBoard.getScore());
    
    // Update the score
    scoreBoard.updateScore();
    
    // Verify score is incremented
    assertEquals("Score should be incremented by 1", 1, scoreBoard.getScore());
  }

  /**
   * Helper method to check if an object is not null.
   * This mimics the functionality of junit's assertNotNull.
   */
  private void assertNotNull(Object obj) {
    assertTrue("Object should not be null", obj != null);
  }
}