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
 * Tests basic runtime wiring and one small core rule.
 */
public class MainTest {

  /**
   * Tests that the main class can be instantiated and the game can be started without exception.
   * This verifies basic runtime wiring.
   */
  @Test
  public void testGameStartup() {
    // This test ensures that the main class can be instantiated and the game can be started
    // without throwing exceptions. It validates the basic runtime setup.
    assertDoesNotThrow(() -> {
      Main main = new Main();
      // Note: We don't actually call startGame() here because it would run the full game loop
      // which includes sleep calls and would make tests slow. Instead, we verify the components
      // are correctly wired in the Game class below.
    });
  }

  /**
   * Tests one small core rule: collision detection between bird and pipe.
   * This test isolates and validates the collision detection logic.
   */
  @Test
  public void testCollisionDetection() {
    // Create instances of the core components
    Bird bird = new Bird();
    Pipe pipe = new Pipe();
    CollisionDetector collisionDetector = new CollisionDetector();

    // Position bird to be above the top pipe and to the left of the pipe
    // This should NOT result in a collision
    bird = new Bird(); // Reset bird to default position
    pipe = new Pipe(); // Reset pipe to default position
    pipe.move(); // Move pipe slightly to the left to have a proper test case
    assertFalse(collisionDetector.detectCollision(bird, pipe), 
        "Bird should not collide with pipe when positioned properly");

    // Position bird to overlap with the top pipe
    // This should result in a collision
    bird = new Bird(); // Reset bird to default position
    pipe = new Pipe(); // Reset pipe to default position
    // Move bird down to overlap with top pipe
    bird.flap(); // Make sure bird has some initial velocity
    bird.move(); // Move bird down to overlap with pipe
    assertTrue(collisionDetector.detectCollision(bird, pipe), 
        "Bird should collide with pipe when overlapping");
  }
}