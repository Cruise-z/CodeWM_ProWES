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
    // This test doesn't actually run the full game loop for simplicity
    assertDoesNotThrow(() -> {
      Main.main(new String[]{});
    });
  }

  /**
   * Tests a small core rule: bird movement physics.
   * Verifies that the bird's position and velocity change correctly after movement.
   */
  @Test
  public void testBirdMovementPhysics() {
    // Given: a new bird at initial position
    Bird bird = new Bird();
    
    // Initially, bird should be at y=250.0 with velocity 0.0
    assertEquals(250.0, bird.getY(), 0.001, "Initial bird Y position should be 250.0");
    assertEquals(0.0, bird.getVelocity(), 0.001, "Initial bird velocity should be 0.0");
    
    // When: bird moves (gravity applies)
    bird.move();
    
    // Then: bird should have moved down with increasing velocity
    assertTrue(bird.getY() > 250.0, "Bird should have moved downward after gravity");
    assertTrue(bird.getVelocity() > 0.0, "Bird velocity should be positive after gravity");
    
    // When: bird flaps (upward force)
    double initialVelocity = bird.getVelocity();
    bird.flap();
    
    // Then: bird should have negative velocity (upward motion)
    assertTrue(bird.getVelocity() < 0.0, "Bird velocity should be negative after flapping");
    assertTrue(bird.getVelocity() < initialVelocity, "Bird velocity should decrease after flapping");
  }

  /**
   * Tests a small core rule: pipe generation and movement.
   * Verifies that pipes are created with random heights and move correctly.
   */
  @Test
  public void testPipeGenerationAndMovement() {
    // Given: a pipe at x=300
    Pipe pipe = new Pipe(300.0);
    
    // Initially, pipe should be at x=300
    assertEquals(300.0, pipe.getX(), 0.001, "Initial pipe X position should be 300.0");
    
    // When: pipe moves
    pipe.move();
    
    // Then: pipe should have moved leftward
    assertEquals(297.0, pipe.getX(), 0.001, "Pipe should have moved 3 units leftward");
    
    // When: generating a new pipe at screen width 400
    Pipe newPipe = Pipe.generate(400);
    
    // Then: new pipe should be at x=400
    assertEquals(400.0, newPipe.getX(), 0.001, "Newly generated pipe should start at screen edge");
    
    // And: pipe height should be within valid range
    assertTrue(newPipe.getTopHeight() >= 50.0, "Top pipe height should be at least 50");
    assertTrue(newPipe.getTopHeight() <= 350.0, "Top pipe height should be at most 350");
  }

  /**
   * Tests a small core rule: collision detection.
   * Verifies that collisions are detected correctly between bird and pipes.
   */
  @Test
  public void testCollisionDetection() {
    // Given: a bird and a pipe that should not collide
    Bird bird = new Bird(); // Starts at y=250
    Pipe pipe = new Pipe(100); // Pipe at x=100 with random top height
    
    // Adjust pipe to avoid collision with bird
    pipe = new Pipe(100); // Reset to ensure consistent test
    pipe.topHeight = 150; // Set top height to create gap above bird
    
    CollisionDetector detector = new CollisionDetector();
    
    // When: checking collision between bird and pipe
    boolean collision = detector.checkPipeCollision(bird, pipe);
    
    // Then: no collision should occur
    assertFalse(collision, "Bird should not collide with pipe when in gap");
    
    // Given: a bird and a pipe that should collide
    Bird birdBelow = new Bird();
    birdBelow.setY(100); // Place bird low enough to hit bottom pipe
    
    // When: checking collision between bird and pipe
    collision = detector.checkPipeCollision(birdBelow, pipe);
    
    // Then: collision should occur
    assertTrue(collision, "Bird should collide with pipe when below top pipe");
  }
}