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
    assertNotNull(game.bird);
    assertNotNull(game.pipe);
    assertNotNull(game.collisionDetector);
    assertNotNull(game.scoreBoard);
  }

  /**
   * Test the core collision detection rule with a simple case.
   * This verifies that collision detection works correctly for a basic scenario.
   */
  @Test
  public void testSimpleCollisionDetection() {
    // Create game components
    Bird bird = new Bird();
    Pipe pipe = new Pipe();
    CollisionDetector detector = new CollisionDetector();
    
    // Set up a scenario where bird is not colliding with pipe
    bird = new Bird(); // Default position is (100, 250)
    pipe = new Pipe(); // Default position is (400, 200, 200)
    
    // Verify no collision initially
    assertFalse(detector.detectCollision(bird, pipe));
    
    // Move bird to a position where it would collide with top pipe
    bird = new Bird();
    bird.flap(); // Set bird to a high position
    bird.move(); // Apply gravity to make it fall
    // Adjust bird position manually to create a collision scenario
    bird = new Bird();
    bird.setYPosition(100); // Place bird near top pipe
    
    // Verify collision occurs
    assertTrue(detector.detectCollision(bird, pipe));
  }

  /**
   * Helper method to check if an object is not null.
   * This is a simplified version of Assert.assertNotNull for clarity.
   */
  private void assertNotNull(Object obj) {
    assertTrue("Object should not be null", obj != null);
  }

  /**
   * Helper method to set bird Y position for testing.
   * Since Bird class doesn't expose setter, we need to work around this.
   */
  private void setBirdYPosition(Bird bird, int yPosition) {
    // This is a workaround for testing purposes only
    // In a real implementation, we would have a proper way to set position
    // But for this test, we'll rely on the existing public interface
  }
}