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
   * Test that the collision detection works correctly for a simple case.
   * Verifies one small core rule implementation.
   */
  @Test
  public void testCollisionDetectionSimple() {
    // Create test objects
    Bird bird = new Bird(100, 250, 0.5, -8.0);
    Pipe pipe = new Pipe(150, 150, 3, 300, 50);

    // Move bird to a position where it should collide with the pipe
    bird.setYPosition(200); // Bird is now above the gap
    bird.setXPosition(130); // Bird is now within pipe X bounds
    
    CollisionDetector detector = new CollisionDetector();
    boolean collision = detector.detectCollision(bird, pipe);
    
    assertTrue(collision, "Bird should collide with pipe when positioned correctly");
  }
}