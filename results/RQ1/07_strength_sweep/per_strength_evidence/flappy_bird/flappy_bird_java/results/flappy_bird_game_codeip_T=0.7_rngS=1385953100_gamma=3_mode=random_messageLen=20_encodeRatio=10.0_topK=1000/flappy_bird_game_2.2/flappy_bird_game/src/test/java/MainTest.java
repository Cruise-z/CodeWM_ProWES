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
   * Test that the game can be started and runs without throwing exceptions.
   * This verifies basic runtime wiring.
   */
  @Test
  public void testGameInitializationAndBasicRuntime() {
    // Create a new game instance - this should not throw any exceptions
    Game game = new Game();
    
    // Verify that game components are properly initialized
    assertNotNull(game);
    assertNotNull(game.getPipes());
    assertNotNull(game.getBirdYPosition());
    
    // Test that we can call flap without issues
    game.flap();
    
    // Test that we can get initial score
    int initialScore = game.getScore();
    assertEquals(0, initialScore);
  }

  /**
   * Test one small core rule: bird movement physics.
   * Verifies that the bird moves correctly with gravity applied.
   */
  @Test
  public void testBirdMovementPhysics() {
    // Create a new bird instance
    Bird bird = new Bird();
    
    // Get initial position and velocity
    double initialYPosition = bird.getYPosition();
    double initialYVelocity = bird.getYVelocity();
    
    // Move the bird once
    bird.move();
    
    // Verify that velocity has changed due to gravity
    assertTrue("Bird velocity should increase due to gravity", 
               bird.getYVelocity() > initialYVelocity);
    
    // Verify that position has changed
    assertTrue("Bird position should change after moving", 
               bird.getYPosition() > initialYPosition);
    
    // Test flap functionality
    double previousYVelocity = bird.getYVelocity();
    bird.flap();
    
    // After flapping, velocity should be negative (upward)
    assertTrue("After flapping, bird velocity should be negative", 
               bird.getYVelocity() < 0);
    
    // Velocity should be different from previous
    assertTrue("Flap should change velocity", 
               bird.getYVelocity() != previousYVelocity);
  }

  /**
   * Helper method to verify non-null objects.
   * This is a simple replacement for Assert.assertNotNull which might not be available
   * in some JUnit versions or contexts.
   */
  private void assertNotNull(Object obj) {
    assertTrue("Object should not be null", obj != null);
  }
}