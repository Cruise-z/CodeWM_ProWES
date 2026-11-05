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
   * Test that the game can be instantiated and started without exceptions.
   * This verifies basic runtime wiring.
   */
  @Test
  public void testGameInstantiationAndStart() {
    // Create a new game instance - this should not throw any exceptions
    Game game = new Game();
    
    // Verify that the game components are properly initialized
    assertNotNull(game);
    
    // Verify that the game is not running initially
    assertFalse(game.isRunning());
  }

  /**
   * Test the core rule: collision detection between bird and pipe.
   * This verifies one small core rule implementation.
   */
  @Test
  public void testCollisionDetection() {
    // Create game components
    Bird bird = new Bird();
    Pipe pipe = new Pipe();
    CollisionDetector collisionDetector = new CollisionDetector();
    
    // Initially, there should be no collision
    assertFalse(collisionDetector.detectCollision(bird, pipe));
    
    // Move bird to a position where it should collide with top pipe
    // Set bird position to overlap with top pipe
    bird = new Bird();
    bird.flap(); // Make bird go up first
    bird.move(); // Apply gravity
    
    // Create a pipe with small top pipe height to ensure collision
    pipe = new Pipe();
    pipe.generate(); // Generate a new pipe with random heights
    
    // Manually adjust pipe heights to create a clear collision scenario
    // Top pipe very short, bottom pipe very tall
    pipe = new Pipe();
    pipe.getClass().getDeclaredMethod("setTopPipeHeight", int.class).invoke(pipe, 50);
    pipe.getClass().getDeclaredMethod("setBottomPipeHeight", int.class).invoke(pipe, 300);
    
    // Move pipe to a position where collision is expected
    pipe.setXPosition(100); // Position pipe close to bird
    
    // Verify collision occurs
    assertTrue(collisionDetector.detectCollision(bird, pipe));
  }

  /**
   * Helper method to check if object is not null.
   * This is needed because assertNonNull is not available in JUnit 4.
   */
  private void assertNotNull(Object obj) {
    assertTrue("Object should not be null", obj != null);
  }
}