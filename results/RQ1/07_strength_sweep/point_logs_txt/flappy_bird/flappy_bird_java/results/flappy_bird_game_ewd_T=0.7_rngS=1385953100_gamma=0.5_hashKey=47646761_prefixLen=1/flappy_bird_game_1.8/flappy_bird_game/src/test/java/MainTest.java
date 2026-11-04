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
   * Test that the game can be initialized and started without exceptions.
   * This verifies the basic runtime wiring.
   */
  @Test
  public void testGameInitializationAndStart() {
    // Create a new game instance - this should not throw any exceptions
    Game game = new Game();
    
    // Verify initial state
    assertFalse("Game should not be running initially", game.isRunning());
    assertEquals("Initial score should be 0", 0, game.getScore());
    
    // Start the game - this should not throw any exceptions
    game.startGame();
    
    // After starting, game should still not be running in this simplified test
    // (since we're not implementing a full game loop here)
    assertFalse("Game should not be running after start in this test", game.isRunning());
  }

  /**
   * Test one small core rule: collision detection between bird and pipe.
   * This tests the CollisionDetector's pipe collision logic.
   */
  @Test
  public void testPipeCollisionDetection() {
    // Create game components
    Bird bird = new Bird();
    Pipe pipe = new Pipe(100); // Create pipe at x=100
    
    // Create collision detector
    CollisionDetector collisionDetector = new CollisionDetector();
    
    // Test case 1: Bird should not collide with pipe when not touching it
    // Move bird away from pipe
    bird = new Bird(); // Fresh bird at default position
    pipe = new Pipe(200); // Pipe far away from bird
    
    assertFalse("Bird should not collide with distant pipe",
        collisionDetector.checkPipeCollision(bird, pipe));
    
    // Test case 2: Bird should collide with pipe when overlapping
    // Create a scenario where bird overlaps with top pipe
    bird = new Bird(); // Bird at default position
    pipe = new Pipe(50); // Pipe close to bird's x position
    
    assertTrue("Bird should collide with overlapping pipe",
        collisionDetector.checkPipeCollision(bird, pipe));
  }

  /**
   * Test score update functionality.
   * Verifies that the score board correctly increments when a pipe is passed.
   */
  @Test
  public void testScoreUpdate() {
    // Create game components
    ScoreBoard scoreBoard = new ScoreBoard();
    Bird bird = new Bird();
    Pipe pipe = new Pipe(40); // Pipe positioned to trigger score pass
    
    // Create collision detector
    CollisionDetector collisionDetector = new CollisionDetector();
    
    // Initially score should be 0
    assertEquals("Initial score should be 0", 0, scoreBoard.getScore());
    
    // Simulate passing a pipe
    boolean passed = collisionDetector.checkScorePass(bird, pipe);
    scoreBoard.updateScore(passed);
    
    // Score should have incremented
    assertEquals("Score should be 1 after passing one pipe", 1, scoreBoard.getScore());
  }
}