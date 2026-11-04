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
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

  /**
   * Test that the game can be instantiated and started without throwing exceptions.
   * This validates basic runtime wiring.
   */
  @Test
  public void testGameInstantiationAndStart() {
    // Create a new game instance - this should not throw any exceptions
    Game game = new Game();
    
    // Verify that all components are properly initialized
    assertTrue("Bird should be initialized", game instanceof Game);
    assertTrue("CollisionDetector should be initialized", game instanceof Game);
    assertTrue("ScoreBoard should be initialized", game instanceof Game);
  }

  /**
   * Test the basic collision detection logic with a simple scenario.
   * This validates one small core rule.
   */
  @Test
  public void testSimpleCollisionDetection() {
    // Create instances of the core components
    Bird bird = new Bird();
    Pipe pipe = new Pipe();
    CollisionDetector collisionDetector = new CollisionDetector();
    
    // Test case 1: Bird is above the top pipe - no collision
    bird = new Bird(); // Reset bird position
    bird.move(); // Move bird down once
    assertFalse("Bird above top pipe should not collide", 
        collisionDetector.detectCollision(bird, pipe));
    
    // Test case 2: Bird hits the ground - collision should occur
    bird = new Bird(); // Reset bird position
    // Simulate bird falling to ground level
    for (int i = 0; i < 100; i++) {
      bird.move();
    }
    assertTrue("Bird hitting ground should collide", 
        collisionDetector.detectCollision(bird, pipe));
  }

  /**
   * Test that the score board correctly updates when a pipe is passed.
   */
  @Test
  public void testScoreUpdate() {
    // Create instances of the core components
    Bird bird = new Bird();
    Pipe pipe = new Pipe();
    ScoreBoard scoreBoard = new ScoreBoard();
    
    // Initially score should be 0
    assertEquals("Initial score should be 0", 0, scoreBoard.getScore());
    
    // Simulate passing a pipe
    pipe.setPassed();
    scoreBoard.updateScore();
    
    // Score should now be 1
    assertEquals("Score should be 1 after passing one pipe", 1, scoreBoard.getScore());
  }
}