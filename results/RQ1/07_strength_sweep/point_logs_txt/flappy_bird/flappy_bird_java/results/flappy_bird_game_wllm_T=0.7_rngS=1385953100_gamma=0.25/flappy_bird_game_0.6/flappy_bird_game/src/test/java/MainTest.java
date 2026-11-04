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
   * This verifies that all core components are properly connected.
   */
  @Test
  public void testGameInitializationAndBasicWiring() {
    // Create a new game instance - this tests the basic wiring of components
    Game game = new Game();
    
    // Verify that the game components were initialized correctly
    assertNotNull(game);
    
    // Test that we can call flap without errors (basic functionality)
    game.flap();
    
    // Test that we can get initial score (should be 0)
    int initialScore = game.getScore();
    assertEquals(0, initialScore);
  }

  /**
   * Tests one small core rule: collision detection between bird and pipe.
   * This verifies that the collision detection logic works as expected.
   */
  @Test
  public void testCollisionDetectionRule() {
    // Create instances of the core components
    Bird bird = new Bird();
    Pipe pipe = new Pipe();
    CollisionDetector collisionDetector = new CollisionDetector();
    
    // Test case 1: No collision (bird above pipe)
    bird = new Bird(); // Reset bird to default position
    pipe = new Pipe(); // Reset pipe to default position
    pipe.setPassed(); // Mark pipe as passed to avoid score update issues
    
    // Move bird up to ensure no collision
    bird.move(); // Move bird up
    bird.move(); // Move bird up further
    
    assertFalse(collisionDetector.detectCollision(bird, pipe));
    
    // Test case 2: Collision occurs (bird hits top pipe)
    bird = new Bird(); // Reset bird to default position
    pipe = new Pipe(); // Reset pipe to default position
    pipe.setPassed(); // Mark pipe as passed
    
    // Position bird to collide with top pipe
    bird = new Bird();
    bird.flap(); // Make bird go up
    bird.flap(); // Make bird go up more
    bird.flap(); // Make bird go up even more
    
    assertTrue(collisionDetector.detectCollision(bird, pipe));
  }
}