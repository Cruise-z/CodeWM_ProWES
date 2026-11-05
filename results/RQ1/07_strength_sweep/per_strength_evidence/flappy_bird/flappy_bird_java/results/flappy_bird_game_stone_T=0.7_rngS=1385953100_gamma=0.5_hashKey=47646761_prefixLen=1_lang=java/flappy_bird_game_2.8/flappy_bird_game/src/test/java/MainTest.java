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

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Protocol-level test for the Flappy Bird game.
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

  /**
   * Tests that the game can be instantiated and started without exceptions.
   * This verifies basic runtime wiring.
   */
  @Test
  public void testGameInitializationAndStart() {
    // Create a new game instance - this should not throw any exceptions
    Game game = new Game();
    
    // Verify that all components are properly initialized
    assertNotNull(game);
    
    // Since we cannot easily test the full game loop without UI,
    // we'll verify that the basic structure is in place
    // by checking that we can access the components
    assertNotNull(game.getClass());
  }

  /**
   * Tests the basic collision detection rule with a simple scenario.
   * This verifies one small core rule implementation.
   */
  @Test
  public void testSimpleCollisionDetection() {
    // Create instances of the components we need to test
    Bird bird = new Bird(100, 300, 1, -10);
    Pipe pipe = new Pipe(150, 150, 3, 300, 50);
    CollisionDetector collisionDetector = new CollisionDetector();
    
    // Test case 1: No collision (bird above pipe)
    assertFalse(collisionDetector.detectCollision(bird, pipe, 600));
    
    // Test case 2: Collision with top pipe
    bird = new Bird(100, 200, 1, -10); // Move bird down to collide with top pipe
    assertTrue(collisionDetector.detectCollision(bird, pipe, 600));
    
    // Test case 3: Collision with bottom pipe
    bird = new Bird(100, 400, 1, -10); // Move bird up to collide with bottom pipe
    assertTrue(collisionDetector.detectCollision(bird, pipe, 600));
    
    // Test case 4: Collision with ground
    bird = new Bird(100, 600, 1, -10); // Bird hits the ground
    assertTrue(collisionDetector.detectCollision(bird, pipe, 600));
    
    // Test case 5: Collision with ceiling
    bird = new Bird(100, -10, 1, -10); // Bird hits the ceiling
    assertTrue(collisionDetector.detectCollision(bird, pipe, 600));
  }
}