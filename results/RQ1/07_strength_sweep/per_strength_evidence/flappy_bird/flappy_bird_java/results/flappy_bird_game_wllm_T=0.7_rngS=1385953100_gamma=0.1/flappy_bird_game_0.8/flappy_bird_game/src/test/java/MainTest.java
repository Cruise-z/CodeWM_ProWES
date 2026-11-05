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
  public void testGameInstantiationAndStart() {
    // Create a new game instance - this tests the basic wiring
    Game game = new Game();
    
    // Verify that the game components were initialized correctly
    assertNotNull(game);
    assertNotNull(game.getBird());
    assertNotNull(game.getPipe());
    assertNotNull(game.getScoreBoard());
    assertNotNull(game.getCollisionDetector());
    
    // Test that we can access the game's bird and pipe
    Bird bird = game.getBird();
    Pipe pipe = game.getPipe();
    
    // Verify default positions
    assertEquals(100, bird.getXPosition());
    assertEquals(300, bird.getYPosition());
    assertEquals(800, pipe.getXPosition());
    
    // Verify default properties
    assertEquals(0, bird.getVelocity());
    assertEquals(300, pipe.getTopPipeHeight());
    assertEquals(300, pipe.getBottomPipeHeight());
    assertEquals(150, pipe.getGap());
  }

  /**
   * Tests one small core rule: collision detection with a simple scenario.
   * This ensures that the collision detection logic works correctly for a basic case.
   */
  @Test
  public void testSimpleCollisionDetection() {
    // Create game components
    Bird bird = new Bird();
    Pipe pipe = new Pipe();
    CollisionDetector collisionDetector = new CollisionDetector();
    
    // Set up a simple scenario where bird and pipe don't collide
    bird = new Bird(); // Reset bird to default position
    pipe = new Pipe(200, 200, 200, 150, 3); // Place pipe at x=200
    
    // Bird is at default position (x=100, y=300), pipe is at x=200
    // Bird should not collide with pipe in this setup
    assertFalse(collisionDetector.detectCollision(bird, pipe));
    
    // Now move bird to a position where it might collide
    bird = new Bird();
    bird.flap(); // Make bird go up
    bird.move(); // Apply physics
    
    // Move pipe closer
    pipe = new Pipe(120, 200, 200, 150, 3);
    
    // Bird at x=100, y=300, pipe at x=120, top height=200, gap=150
    // Bird should now be above top pipe but below gap, so no collision yet
    assertFalse(collisionDetector.detectCollision(bird, pipe));
    
    // Test collision with bottom pipe
    bird = new Bird();
    bird.flap(); // Make bird go up
    bird.move(); // Apply physics
    bird.move();
    bird.move();
    
    // Bird should now be near bottom of pipe area
    pipe = new Pipe(120, 100, 400, 150, 3);
    
    // Bird at x=100, y=250, pipe at x=120, top height=100, gap=150
    // Bird should now be below top pipe but above bottom pipe, so collision
    assertTrue(collisionDetector.detectCollision(bird, pipe));
  }
  
  /**
   * Helper method to verify non-null objects.
   * This is a simple utility to avoid importing additional libraries.
   */
  private void assertNotNull(Object obj) {
    assertTrue("Object should not be null", obj != null);
  }
}