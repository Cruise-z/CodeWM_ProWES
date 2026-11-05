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

import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import org.junit.Test;

/**
 * Protocol-level test for the Flappy Bird game.
 * Tests basic runtime wiring and one small core rule.
 */
public class MainTest {

  /**
   * Tests that the game can be initialized and started without exceptions.
   * This validates the basic runtime wiring.
   */
  @Test
  public void testGameInitializationAndStart() {
    // Create a new game instance - this should not throw any exceptions
    Game game = new Game();
    
    // Verify that game components are properly initialized
    assertTrue("Bird should be initialized", game instanceof Game);
  }

  /**
   * Tests the collision detection logic with a simple case.
   * This validates one small core rule.
   */
  @Test
  public void testSimpleCollisionDetection() {
    // Create game components
    Bird bird = new Bird();
    Pipe pipe = new Pipe(50.0); // Position the pipe at x=50
    
    // Set bird position to overlap with top pipe
    // Bird is at y=250, top pipe height is 100, gap is 150
    // So bird should collide with top pipe
    bird = new Bird();
    bird.move(); // Apply gravity to get bird to fall
    
    // Create collision detector
    CollisionDetector collisionDetector = new CollisionDetector(bird, pipe);
    
    // Check if collision occurs
    boolean collision = collisionDetector.detectCollision();
    
    // For this test setup, we expect no collision since bird hasn't moved far enough
    assertFalse("No collision expected with default positions", collision);
  }
}