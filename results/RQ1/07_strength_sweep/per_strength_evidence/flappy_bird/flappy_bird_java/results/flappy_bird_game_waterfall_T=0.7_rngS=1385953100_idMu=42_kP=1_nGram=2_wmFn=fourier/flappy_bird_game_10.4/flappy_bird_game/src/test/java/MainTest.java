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
   * Tests that the main class can be instantiated and the game can be started
   * without throwing exceptions. This ensures basic runtime wiring works.
   */
  @Test
  public void testGameStartup() {
    // This test ensures that the main class can be instantiated and run
    // without throwing exceptions. It's a smoke test for basic runtime setup.
    assertDoesNotThrow(() -> {
      Main main = new Main();
      // Note: We don't actually call main() here because it would start an infinite loop
      // in a test environment. Instead, we verify the instantiation works.
    });
  }

  /**
   * Tests one small core rule: collision detection between bird and pipe.
   * This test directly uses the CollisionDetector class to ensure it behaves correctly
   * with a simple case.
   */
  @Test
  public void testCollisionDetectionRule() {
    // Create a bird at a position that should not collide
    Bird bird = new Bird();
    // Move the bird to a position where it won't hit a default pipe
    bird.move(); // This should put the bird lower due to gravity
    
    // Create a pipe that doesn't intersect with bird's position
    Pipe pipe = new Pipe();
    // Position pipe far away from bird to avoid collision
    pipe.setPipeXPosition(500); // Move pipe far right
    
    // Create collision detector
    CollisionDetector collisionDetector = new CollisionDetector();
    
    // Verify no collision when bird and pipe are apart
    assertFalse(collisionDetector.detectCollision(bird, pipe), 
        "No collision should occur when bird and pipe are positioned apart.");
  }
}