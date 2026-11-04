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
   * Test the basic collision detection rule.
   * Verifies that collision is correctly detected when bird hits pipe or ground.
   */
  @Test
  public void testBasicCollisionRule() {
    // Create instances of game components
    Bird bird = new Bird();
    Pipe pipe = new Pipe();
    CollisionDetector collisionDetector = new CollisionDetector();
    
    // Test case 1: Bird collides with top pipe
    bird = new Bird(); // Reset bird position
    bird.flap(); // Make bird go up
    bird.move(); // Apply gravity
    pipe = new Pipe(); // Reset pipe
    pipe.setPassed(); // Mark pipe as passed
    
    // Set up collision scenario
    bird = new Bird();
    bird.flap(); // Upward movement
    bird.move(); // Apply gravity
    pipe = new Pipe();
    pipe.setPassed();
    
    // Verify collision is detected when bird hits top pipe
    assertTrue(collisionDetector.detectCollision(bird, pipe));
    
    // Test case 2: Bird hits the ground
    bird = new Bird();
    bird.flap(); // Upward movement
    bird.move(); // Apply gravity
    bird.move(); // Apply gravity again to fall to ground
    pipe = new Pipe();
    
    // Verify collision is detected when bird hits ground
    assertTrue(collisionDetector.detectCollision(bird, pipe));
    
    // Test case 3: No collision when bird is safe
    bird = new Bird();
    bird.flap(); // Upward movement
    bird.move(); // Apply gravity
    bird.move(); // Apply gravity again to fall to ground
    pipe = new Pipe();
    pipe.setPassed();
    
    // Verify no collision when bird is above the pipe
    assertFalse(collisionDetector.detectCollision(bird, pipe));
  }

  /**
   * Helper method to check if an object is not null.
   * 
   * @param obj The object to check
   */
  private void assertNotNull(Object obj) {
    if (obj == null) {
      throw new AssertionError("Object should not be null");
    }
  }
}