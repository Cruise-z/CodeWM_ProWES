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
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

  /**
   * Tests that the main entry point can be invoked without exceptions.
   * This verifies basic runtime wiring.
   */
  @Test
  public void testMainEntry() {
    // Just ensure the main method can be called without throwing exceptions
    assertDoesNotThrow(() -> {
      Main.main(new String[]{});
    });
  }

  /**
   * Tests the basic collision detection rule.
   * Verifies that collision detection works correctly for a simple case.
   */
  @Test
  public void testCollisionDetection() {
    // Create test objects
    Bird bird = new Bird();
    Pipe pipe = new Pipe(100); // Pipe at x=100
    
    // Set bird to a position that should NOT collide with the pipe
    bird.setY(100); // Bird above the pipe
    
    // Create collision detector
    CollisionDetector detector = new CollisionDetector();
    
    // Verify no collision when bird is above the pipe
    assertFalse(detector.detectCollision(bird, pipe), 
        "Bird should not collide with pipe when above it");
    
    // Move bird to a position that should collide
    bird.setY(300); // Bird below the pipe
    
    // Verify collision when bird is below the pipe
    assertTrue(detector.detectCollision(bird, pipe), 
        "Bird should collide with pipe when below it");
  }
}