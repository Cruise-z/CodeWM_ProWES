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
   * Tests the basic runtime wiring by ensuring the game can be instantiated and started.
   */
  @Test
  public void testGameInstantiationAndStart() {
    // Create a new game instance
    Game game = new Game();
    
    // Verify game starts in a non-running state
    assertFalse("Game should start as not running", game.isRunning());
    
    // Start the game
    game.startGame();
    
    // After starting, game should be running
    assertTrue("Game should be running after startGame() is called", game.isRunning());
  }

  /**
   * Tests one small core rule: collision detection between bird and pipe.
   * Specifically tests the scenario where bird collides with a pipe.
   */
  @Test
  public void testCollisionDetection() {
    // Create game components
    Bird bird = new Bird();
    Pipe pipe = new Pipe();
    CollisionDetector collisionDetector = new CollisionDetector();
    
    // Move bird to a position where it would collide with pipe
    // Place bird at the same x-position as pipe, but at a position that intersects with pipe
    bird = new Bird(); // Reset bird to default position
    bird.flap(); // Make bird move up
    bird.move(); // Apply gravity to get bird's position
    bird.move(); // Apply gravity again
    
    // Manually adjust pipe position to ensure collision
    pipe = new Pipe();
    pipe.move(); // Move pipe left to be in front of bird
    
    // Assert collision occurs
    assertTrue("Collision should occur when bird hits pipe",
        collisionDetector.detectCollision(bird, pipe));
  }

  /**
   * Tests score update functionality when bird passes a pipe.
   */
  @Test
  public void testScoreUpdate() {
    // Create game components
    Bird bird = new Bird();
    Pipe pipe = new Pipe();
    ScoreBoard scoreBoard = new ScoreBoard();
    
    // Initially score should be zero
    assertEquals("Initial score should be zero", 0, scoreBoard.getScore());
    
    // Simulate bird passing a pipe by marking pipe as passed
    scoreBoard.updateScore(pipe);
    
    // Score should increment by 1
    assertEquals("Score should increase by 1 after passing a pipe", 1, scoreBoard.getScore());
    
    // Calling updateScore again should not change score since pipe is already marked as passed
    scoreBoard.updateScore(pipe);
    assertEquals("Score should remain unchanged after passing same pipe", 1, scoreBoard.getScore());
  }
}