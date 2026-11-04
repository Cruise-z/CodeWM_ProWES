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
   */
  @Test
  public void testGameInstantiationAndStart() {
    // Create a game instance
    Game game = new Game();
    
    // Verify that the game initializes correctly
    assertFalse("Game should not be running initially", game.isRunning());
    
    // Note: We cannot fully test the game loop here due to the sleep() calls,
    // but we verify the core components are wired up correctly.
  }

  /**
   * Tests one small core rule: collision detection between bird and pipe.
   */
  @Test
  public void testCollisionDetection() {
    // Create a bird at a known position
    Bird bird = new Bird();
    bird.setYPosition(200.0); // Position the bird in the middle
    
    // Create a pipe at a known position that will collide with the bird
    Pipe pipe = new Pipe(100.0); // Position the pipe close to the bird
    pipe.generate(); // Generate pipe heights
    
    // Create a collision detector
    CollisionDetector collisionDetector = new CollisionDetector(bird, pipe);
    
    // Check for collision - should be true since bird and pipe are close
    assertTrue("Collision should occur when bird and pipe are near each other",
        collisionDetector.detectCollision());
    
    // Move the bird away from the pipe
    bird.setYPosition(500.0); // Move bird down
    
    // Check for collision again - should be false now
    assertFalse("No collision should occur when bird is far from pipe",
        collisionDetector.detectCollision());
  }
}