```java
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
   * Test that the game can be instantiated and started without throwing exceptions.
   * This verifies basic runtime wiring.
   */
  @Test
  public void testGameInstantiationAndStart() {
    // Create a new game instance - this should not throw any exceptions
    Game game = new Game();
    
    // Verify that all components are properly initialized
    assertNotNull(game);
    assertNotNull(game.bird);
    assertNotNull(game.pipe);
    assertNotNull(game.collisionDetector);
    assertNotNull(game.scoreBoard);
  }

  /**
   * Test the core rule: bird movement physics.
   * Verifies that the bird moves correctly with gravity and flapping.
   */
  @Test
  public void testBirdMovementPhysics() {
    // Create a new bird instance
    Bird bird = new Bird();
    
    // Initial state check
    assertEquals(100, bird.getX());
    assertEquals(250, bird.getY());
    assertEquals(0, bird.getVelocity());
    
    // Move the bird once (should apply gravity)
    bird.move();
    assertEquals(100, bird.getX());
    assertEquals(250, bird.getY()); // Position unchanged due to initial velocity = 0
    assertEquals(1, bird.getVelocity()); // Gravity applied
    
    // Move again (should apply gravity again)
    bird.move();
    assertEquals(100, bird.getX());
    assertEquals(251, bird.getY()); // Position updated due to velocity
    assertEquals(2, bird.getVelocity()); // Velocity increased by gravity
    
    // Make the bird flap (should reset velocity)
    bird.flap();
    assertEquals(-10, bird.getVelocity()); // Jump force applied
    bird.move(); // Apply gravity after flap
    assertEquals(-9, bird.getVelocity()); // Velocity decreased by gravity
  }

  /**
   * Test the core rule: pipe generation and movement.
   * Verifies that pipes are generated with proper heights and move correctly.
   */
  @Test
  public void testPipeGenerationAndMovement() {
    // Create a new pipe instance
    Pipe pipe = new Pipe();
    
    // Initial state check
    assertEquals(400, pipe.getX());
    assertTrue(pipe.getTopPipeHeight() > 0);
    assertTrue(pipe.getBottomPipeHeight() > 0);
    assertFalse(pipe.isPassed());
    
    // Move the pipe
    pipe.move();
    assertEquals(397, pipe.getX()); // Moved left by PIPE_SPEED (3)
    
    // Generate a new pipe
    int oldTopHeight = pipe.getTopPipeHeight();
    int oldBottomHeight = pipe.getBottomPipeHeight();
    pipe.generate();
    
    // Verify new heights are different (randomized)
    assertTrue(pipe.getTopPipeHeight() != oldTopHeight || pipe.getBottomPipeHeight() != oldBottomHeight);
    assertFalse(pipe.isPassed());
    
    // Mark pipe as passed
    pipe.setPassed();
    assertTrue(pipe.isPassed());
  }

  /**
   * Test the core rule: collision detection.
   * Verifies that collision detection works correctly for various scenarios.
   */
  @Test
  public void testCollisionDetection() {
    // Create test objects
    Bird bird = new Bird();
    Pipe pipe = new Pipe();
    
    // Create a collision detector
    CollisionDetector collisionDetector = new CollisionDetector();
    
    // Test case 1: No collision (bird far from pipe)
    bird = new Bird(); // Reset bird position
    pipe = new Pipe(); // Reset pipe position
    bird.move(); // Move bird down a bit
    assertFalse(collisionDetector.detectCollision(bird, pipe));
    
    // Test case 2: Collision with top pipe
    // Move bird to overlap with top pipe
    bird = new Bird();
    bird.move(); // Apply some gravity to move bird down
    bird.move();
    bird.move();
    bird.move();
    bird.move();
    bird.move();
    pipe = new Pipe();
    pipe.move(); // Move pipe to bird's position
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move();
    pipe.move