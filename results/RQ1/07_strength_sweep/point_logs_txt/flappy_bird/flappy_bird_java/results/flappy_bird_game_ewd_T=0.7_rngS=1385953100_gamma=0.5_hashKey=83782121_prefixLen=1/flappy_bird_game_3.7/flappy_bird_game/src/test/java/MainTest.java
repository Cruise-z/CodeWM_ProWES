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
  public void testMainEntryPoint() {
    // Just ensure the main method can be called without throwing exceptions
    // We don't actually run the game loop here to keep tests fast and focused
    assertDoesNotThrow(() -> Main.main(new String[]{}));
  }

  /**
   * Tests that the bird movement logic works correctly.
   * This verifies one small core rule.
   */
  @Test
  public void testBirdMovement() {
    Bird bird = new Bird();
    
    // Initial state
    assertEquals(250.0, bird.getY(), 0.001, "Initial Y position should be 250.0");
    assertEquals(0.0, bird.getVelocity(), 0.001, "Initial velocity should be 0.0");
    
    // After one move (gravity applies)
    bird.move();
    assertEquals(250.0 + 0.5, bird.getY(), 0.001, "After one move, Y should increase by gravity");
    assertEquals(0.5, bird.getVelocity(), 0.001, "After one move, velocity should be 0.5");
    
    // After flap (upward force)
    bird.flap();
    assertEquals(-8.0, bird.getVelocity(), 0.001, "After flap, velocity should be -8.0");
    
    // After another move (gravity applies again)
    bird.move();
    assertEquals(250.0 + 0.5 - 8.0 + 0.5, bird.getY(), 0.001, "After flap and move, Y should reflect gravity");
    assertEquals(-7.5, bird.getVelocity(), 0.001, "After flap and move, velocity should be -7.5");
  }

  /**
   * Tests that pipe generation and movement work correctly.
   * This verifies one small core rule.
   */
  @Test
  public void testPipeGenerationAndMovement() {
    Pipe pipe = new Pipe(400.0);
    
    // Initial state
    assertEquals(400.0, pipe.getX(), 0.001, "Initial X position should be 400.0");
    assertTrue(pipe.getTopHeight() >= 50.0 && pipe.getTopHeight() <= 350.0, 
               "Top height should be within valid range");
    
    // After moving
    pipe.move();
    assertEquals(400.0 - 3.0, pipe.getX(), 0.001, "After move, X should decrease by SPEED");
    
    // Check boundaries
    assertFalse(pipe.isOffScreen(), "Pipe should not be off screen initially");
    
    // Move pipe far enough to be off screen
    pipe = new Pipe(-50.0); // Create pipe that's already off screen
    pipe.move(); // Move it further left
    assertTrue(pipe.isOffScreen(), "Pipe should be off screen after moving left");
  }

  /**
   * Tests that collision detection works for boundary collisions.
   * This verifies one small core rule.
   */
  @Test
  public void testBoundaryCollisionDetection() {
    CollisionDetector detector = new CollisionDetector();
    Bird bird = new Bird();
    
    // Bird at ground level (should collide)
    bird = new Bird();
    bird.move(); // Apply gravity to make bird go down
    assertTrue(detector.detectBoundaryCollision(bird), "Bird at ground should collide");
    
    // Bird above ground (should not collide)
    bird = new Bird();
    bird.move();
    bird.move();
    bird.move();
    assertFalse(detector.detectBoundaryCollision(bird), "Bird above ground should not collide");
    
    // Bird above ceiling (should collide)
    bird = new Bird();
    bird.flap(); // Make bird go up
    bird.flap(); // Make bird go up more
    assertTrue(detector.detectBoundaryCollision(bird), "Bird at ceiling should collide");
  }
}