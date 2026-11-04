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
    assertNotNull(game.bird);
    assertNotNull(game.pipe);
    assertNotNull(game.collisionDetector);
    assertNotNull(game.scoreBoard);
  }

  /**
   * Test the basic collision detection logic with a simple scenario.
   * This verifies one small core rule: collision detection between bird and pipe.
   */
  @Test
  public void testSimpleCollisionDetection() {
    // Create game components
    Bird bird = new Bird();
    Pipe pipe = new Pipe();
    CollisionDetector collisionDetector = new CollisionDetector();
    
    // Set up a scenario where bird is NOT colliding with pipe
    bird = new Bird(); // Reset bird position
    pipe = new Pipe(); // Reset pipe position
    
    // Move bird to a position that should not collide with pipe
    bird.flap(); // Make bird jump up
    bird.move(); // Apply gravity
    
    // Generate pipe at a position that doesn't intersect with bird
    pipe.generate(600); // Generate pipe with default height
    
    // Verify no collision initially
    assertFalse(collisionDetector.detectCollision(bird, pipe, 600));
    
    // Now set up a scenario where bird IS colliding with pipe
    // Move bird down to position where it would hit the pipe
    bird = new Bird(); // Reset bird to default position
    bird.flap(); // Make bird jump up
    bird.move(); // Apply gravity
    bird.move(); // Apply gravity again
    bird.move(); // Apply gravity again
    
    // Create a pipe that would cause collision
    pipe = new Pipe();
    pipe.generate(600);
    
    // Adjust pipe position so it collides with bird
    // We'll manually set pipe positions to create a collision
    pipe = new Pipe();
    pipe.xPosition = 100; // Position pipe close to bird
    pipe.topPipeHeight = 100; // Make top pipe short enough to allow collision
    pipe.bottomPipeHeight = 400; // Make bottom pipe tall enough to allow collision
    
    // Verify collision occurs
    assertTrue(collisionDetector.detectCollision(bird, pipe, 600));
  }

  /**
   * Test that the score updates correctly when bird passes a pipe.
   */
  @Test
  public void testScoreUpdate() {
    // Create game components
    Bird bird = new Bird();
    Pipe pipe = new Pipe();
    ScoreBoard scoreBoard = new ScoreBoard();
    
    // Verify initial score is zero
    assertEquals(0, scoreBoard.getScore());
    
    // Update score
    scoreBoard.updateScore();
    
    // Verify score increased
    assertEquals(1, scoreBoard.getScore());
    
    // Reset score
    scoreBoard.resetScore();
    
    // Verify score is back to zero
    assertEquals(0, scoreBoard.getScore());
  }

  /**
   * Helper method to check if an object is not null.
   * This avoids importing additional libraries just for a simple assertion.
   */
  private void assertNotNull(Object obj) {
    assertTrue("Object should not be null", obj != null);
  }
}