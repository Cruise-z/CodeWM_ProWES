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
    
    // Verify that game components are properly initialized
    assertNotNull(game.getBird());
    assertNotNull(game.getPipe());
    assertNotNull(game.getCollisionDetector());
    assertNotNull(game.getScoreBoard());
    
    // Verify initial state
    assertEquals(0, game.getScore());
  }

  /**
   * Test the core rule: bird movement physics.
   * This verifies the basic movement logic of the bird.
   */
  @Test
  public void testBirdMovementPhysics() {
    // Create a new bird instance
    Bird bird = new Bird();
    
    // Verify initial position and velocity
    assertEquals(100, bird.getXPosition());
    assertEquals(300, bird.getYPosition());
    assertEquals(0, bird.getVelocity());
    
    // Move the bird once
    bird.move();
    
    // After one move, velocity should increase due to gravity
    assertEquals(100, bird.getXPosition());
    assertEquals(300, bird.getYPosition()); // Position should change based on velocity
    assertEquals(1, bird.getVelocity()); // Velocity should be increased by gravity
    
    // Make the bird flap
    bird.flap();
    
    // After flapping, velocity should be negative (upward)
    assertEquals(-10, bird.getVelocity());
  }

  /**
   * Helper method to check if object is not null.
   * This avoids importing Assert.assertNotNull which might cause issues.
   */
  private void assertNotNull(Object obj) {
    assertTrue("Object should not be null", obj != null);
  }
}