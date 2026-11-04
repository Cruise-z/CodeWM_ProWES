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
   * Test that the game can be instantiated and started without exceptions.
   * This verifies basic runtime wiring.
   */
  @Test
  public void testGameInstantiationAndStart() {
    // Create a new game instance - this should not throw any exceptions
    Game game = new Game();
    
    // Verify that the game components are properly initialized
    assertNotNull(game.getBird());
    assertNotNull(game.getPipe());
    assertNotNull(game.getScoreBoard());
    
    // Start the game - this should not throw any exceptions
    game.startGame();
    
    // Verify that the game state is updated correctly
    assertFalse("Game should stop after one iteration in this test", game.isRunning());
  }

  /**
   * Test the basic collision detection rule.
   * This verifies one small core rule implementation.
   */
  @Test
  public void testCollisionDetection() {
    // Create instances of the core components
    Bird bird = new Bird();
    Pipe pipe = new Pipe();
    CollisionDetector collisionDetector = new CollisionDetector();
    
    // Test case 1: No collision - bird above the pipes
    bird = new Bird(); // Reset bird position
    bird.move(); // Move bird down
    assertFalse("No collision expected when bird is above pipes",
        collisionDetector.detectCollision(bird, pipe));
    
    // Test case 2: Collision - bird collides with top pipe
    bird = new Bird(); // Reset bird position
    bird.flap(); // Make bird go up
    bird.move(); // Move bird to position where it might hit top pipe
    // Adjust pipe position for testing collision
    pipe = new Pipe();
    pipe.move(); // Move pipe to x=397
    assertTrue("Collision expected when bird hits top pipe",
        collisionDetector.detectCollision(bird, pipe));
  }

  /**
   * Helper method to check if an object is not null.
   * @param obj The object to check
   */
  private void assertNotNull(Object obj) {
    assertTrue("Object should not be null", obj != null);
  }
}