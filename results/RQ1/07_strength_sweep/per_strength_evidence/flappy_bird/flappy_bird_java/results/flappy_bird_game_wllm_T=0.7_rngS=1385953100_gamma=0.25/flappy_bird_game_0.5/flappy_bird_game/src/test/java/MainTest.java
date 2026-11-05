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
   * Tests that the game can be instantiated and started without throwing exceptions.
   * This verifies basic runtime wiring.
   */
  @Test
  public void testGameInitializationAndStart() {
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
   * Tests a simple core rule: bird movement physics.
   * This verifies that the bird responds correctly to gravity and flapping.
   */
  @Test
  public void testBirdMovementPhysics() {
    // Create a new bird instance
    Bird bird = new Bird();
    
    // Verify initial position and velocity
    assertEquals(100, bird.getXPosition());
    assertEquals(250, bird.getYPosition());
    assertEquals(0, bird.getVelocity());
    
    // Move the bird once (should apply gravity)
    bird.move();
    assertEquals(100, bird.getXPosition());
    assertEquals(250, bird.getYPosition()); // Position unchanged yet due to initial velocity 0
    assertEquals(1, bird.getVelocity()); // Gravity applied
    
    // Move again (velocity increases)
    bird.move();
    assertEquals(100, bird.getXPosition());
    assertEquals(251, bird.getYPosition()); // Position updated with velocity
    assertEquals(2, bird.getVelocity()); // Gravity applied again
    
    // Make the bird flap (should reverse velocity)
    bird.flap();
    assertEquals(100, bird.getXPosition());
    assertEquals(251, bird.getYPosition()); // Position unchanged
    assertEquals(-10, bird.getVelocity()); // Jump force applied
  }

  /**
   * Helper method to verify non-null objects.
   * This is a simple utility to avoid importing additional libraries.
   */
  private void assertNotNull(Object obj) {
    assertTrue("Object should not be null", obj != null);
  }
}