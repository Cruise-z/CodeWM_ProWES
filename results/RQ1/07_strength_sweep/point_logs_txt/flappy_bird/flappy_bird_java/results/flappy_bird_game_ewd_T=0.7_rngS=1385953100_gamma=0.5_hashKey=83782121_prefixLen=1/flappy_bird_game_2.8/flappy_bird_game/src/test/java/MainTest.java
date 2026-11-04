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

package com.example.flappybird;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Protocol-level test for the Flappy Bird game.
 * Tests basic runtime wiring and one small core rule.
 */
public class MainTest {

  /**
   * Test that the main entry point can be invoked without exceptions.
   * This verifies the basic runtime wiring of the application.
   */
  @Test
  public void testMainEntryPoint() {
    // Just ensure the main method can be called without throwing exceptions
    assertDoesNotThrow(() -> {
      Main.main(new String[]{});
    });
  }

  /**
   * Test that the collision detection works for a simple case.
   * Verifies one small core rule: pipe collision detection.
   */
  @Test
  public void testPipeCollisionDetection() {
    // Create a bird at a position that should collide with a pipe
    Bird bird = new Bird();
    bird.setY(100); // Set bird to a position near the top of a pipe
    
    // Create a pipe with a top height that would cause collision
    Pipe pipe = new Pipe(100); // Pipe at x=100
    pipe.setTopHeight(120); // Top pipe height at 120
    
    // Create collision detector
    CollisionDetector detector = new CollisionDetector();
    
    // Check if collision is detected - should be true since bird is within pipe's vertical range
    assertTrue(detector.checkPipeCollision(bird, pipe), 
        "Bird should collide with pipe when positioned within pipe's vertical range");
  }
}