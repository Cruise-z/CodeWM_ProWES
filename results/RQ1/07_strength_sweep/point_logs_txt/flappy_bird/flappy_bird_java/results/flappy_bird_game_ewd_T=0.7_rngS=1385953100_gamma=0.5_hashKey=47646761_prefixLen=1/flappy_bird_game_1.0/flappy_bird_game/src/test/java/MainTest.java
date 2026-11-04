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
    
    // Verify that all components are properly initialized
    assertNotNull(game);
    
    // Verify that bird component exists
    assertNotNull(game.getClass().getDeclaredField("bird"));
    
    // Verify that pipe component exists
    assertNotNull(game.getClass().getDeclaredField("pipe"));
    
    // Verify that collision detector component exists
    assertNotNull(game.getClass().getDeclaredField("collisionDetector"));
    
    // Verify that score board component exists
    assertNotNull(game.getClass().getDeclaredField("scoreBoard"));
  }

  /**
   * Test the core rule of collision detection with a simple case.
   * This verifies that the collision detection logic works correctly.
   */
  @Test
  public void testSimpleCollisionDetection() {
    // Create instances of game components
    Bird bird = new Bird();
    Pipe pipe = new Pipe();
    CollisionDetector collisionDetector = new CollisionDetector();
    
    // Set up a scenario where bird is not colliding with pipe
    bird = new Bird(); // Default position: x=100, y=250
    pipe = new Pipe(); // Default position: x=400, topHeight=varies, bottomHeight=varies
    
    // Move bird to a position where no collision occurs
    bird.move(); // y should be around 251
    bird.move(); // y should be around 253
    
    // Check that no collision occurs
    assertFalse(collisionDetector.detectCollision(bird, pipe));
    
    // Move bird to a position where collision should occur (near ceiling)
    bird = new Bird(); // Reset bird to default position
    bird.flap(); // Make bird jump up
    bird.move(); // Move up once
    bird.move(); // Move up again
    
    // Check that collision occurs with ceiling
    assertTrue(collisionDetector.detectCollision(bird, pipe));
  }

  /**
   * Helper method to check if an object is not null.
   * This is a simplified version of Assert.assertNotNull for testing purposes.
   */
  private void assertNotNull(Object obj) {
    assertTrue("Object should not be null", obj != null);
  }
}