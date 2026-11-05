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
    
    // Test case 1: No collision (bird is above the pipes)
    bird = new Bird(); // Reset bird position
    bird.setYPosition(100); // Place bird high up
    pipe = new Pipe(); // Reset pipe position
    pipe.setXPosition(200); // Place pipe in front of bird
    assertFalse("No collision expected when bird is above pipes",
        collisionDetector.detectCollision(bird, pipe));
    
    // Test case 2: Collision (bird hits top pipe)
    bird = new Bird(); // Reset bird position
    bird.setYPosition(200); // Place bird near top pipe
    pipe = new Pipe(); // Reset pipe position
    pipe.setXPosition(100); // Place pipe where bird can hit it
    pipe.setTopPipeHeight(250); // Make top pipe short enough to collide
    assertTrue("Collision expected when bird hits top pipe",
        collisionDetector.detectCollision(bird, pipe));
    
    // Test case 3: Collision (bird hits bottom pipe)
    bird = new Bird(); // Reset bird position
    bird.setYPosition(400); // Place bird near bottom pipe
    pipe = new Pipe(); // Reset pipe position
    pipe.setXPosition(100); // Place pipe where bird can hit it
    pipe.setTopPipeHeight(200); // Make top pipe tall enough to leave space
    assertTrue("Collision expected when bird hits bottom pipe",
        collisionDetector.detectCollision(bird, pipe));
  }

  /**
   * Helper method to check if an object is not null.
   * This is a simple utility to avoid importing additional libraries.
   */
  private void assertNotNull(Object obj) {
    assertTrue("Object should not be null", obj != null);
  }
}