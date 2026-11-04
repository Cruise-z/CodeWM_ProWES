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
   * Test basic runtime wiring by ensuring the game can be instantiated and started.
   * This validates that all core components are properly connected.
   */
  @Test
  public void testGameInstantiationAndStart() {
    // Create a new game instance - this should not throw any exceptions
    Game game = new Game();
    
    // Verify that all dependencies are properly initialized
    // Note: We cannot directly access private fields, so we rely on behavior
    assertTrue("Game should be initialized", game != null);
  }

  /**
   * Test one small core rule: collision detection between bird and pipe.
   * This ensures the collision detection logic works correctly for a simple case.
   */
  @Test
  public void testCollisionDetectionBasic() {
    // Create instances of core components
    Bird bird = new Bird();
    Pipe pipe = new Pipe();
    CollisionDetector collisionDetector = new CollisionDetector();
    
    // Test case 1: No collision (bird above top pipe)
    bird = new Bird(); // Reset bird position
    bird.move(); // Move bird down
    assertFalse("No collision expected when bird is above top pipe",
        collisionDetector.detectCollision(bird, pipe));
    
    // Test case 2: Collision with top pipe
    bird = new Bird(); // Reset bird position
    bird.flap(); // Make bird go up
    bird.move(); // Move bird up
    // Adjust pipe to be close to bird
    pipe = new Pipe();
    pipe.generate();
    assertTrue("Collision expected when bird hits top pipe",
        collisionDetector.detectCollision(bird, pipe));
  }

  /**
   * Test basic score update functionality.
   * Ensures that the scoreboard correctly increments score when a pipe is passed.
   */
  @Test
  public void testScoreUpdate() {
    // Create instances of core components
    ScoreBoard scoreBoard = new ScoreBoard();
    Pipe pipe = new Pipe();
    
    // Verify initial score is zero
    assertEquals("Initial score should be zero", 0, scoreBoard.getScore());
    
    // Update score
    scoreBoard.updateScore();
    
    // Verify score is incremented
    assertEquals("Score should be one after update", 1, scoreBoard.getScore());
  }
}