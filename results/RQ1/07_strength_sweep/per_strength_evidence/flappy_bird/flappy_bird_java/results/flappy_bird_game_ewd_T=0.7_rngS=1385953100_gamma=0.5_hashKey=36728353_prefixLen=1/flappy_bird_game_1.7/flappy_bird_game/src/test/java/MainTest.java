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
 * Protocol test for the Flappy Bird game.
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

  /**
   * Tests that the game can be instantiated and started without exceptions.
   * This validates the basic runtime wiring.
   */
  @Test
  public void testGameInstantiationAndStart() {
    // Verify that we can create a Game instance without exceptions
    Game game = new Game();
    assertNotNull(game, "Game instance should not be null");
    
    // Verify that the game can be started without throwing exceptions
    // Note: This test doesn't actually run the full game loop,
    // just ensures the startGame method doesn't throw unexpected exceptions
    assertDoesNotThrow(() -> {
      game.startGame();
    }, "Starting the game should not throw exceptions");
  }

  /**
   * Tests a core rule: bird movement physics.
   * Verifies that the bird moves correctly under gravity.
   */
  @Test
  public void testBirdMovementPhysics() {
    // Create a bird at initial position
    Bird bird = new Bird();
    
    // Record initial position
    double initialY = bird.getY();
    double initialVelocity = 0.0;
    
    // Move the bird once
    bird.move();
    
    // After one move, velocity should increase due to gravity
    double newVelocity = initialVelocity + Bird.GRAVITY;
    assertEquals(newVelocity, bird.getVelocity(), 0.001, 
        "Bird velocity should increase by gravity each frame");
    
    // Y position should change based on velocity
    double expectedY = initialY + newVelocity;
    assertEquals(expectedY, bird.getY(), 0.001, 
        "Bird Y position should change based on velocity");
  }

  /**
   * Tests that the bird flapping works correctly.
   * Verifies that flapping applies the correct upward force.
   */
  @Test
  public void testBirdFlap() {
    Bird bird = new Bird();
    
    // Record initial state
    double initialVelocity = bird.getVelocity();
    
    // Apply flap
    bird.flap();
    
    // Velocity should be set to the lift value
    assertEquals(Bird.LIFT, bird.getVelocity(), 0.001,
        "Bird velocity should be set to lift when flapping");
  }

  /**
   * Tests that pipes are generated with proper height constraints.
   * Verifies that generated pipe heights respect min/max limits.
   */
  @Test
  public void testPipeGenerationConstraints() {
    Pipe pipe = new Pipe(100.0);
    
    // Generate multiple times to ensure constraints are met
    for (int i = 0; i < 10; i++) {
      pipe.generate();
      
      double topHeight = pipe.getTopHeight();
      double bottomHeight = pipe.getBottomHeight();
      
      // Check that heights are within valid ranges
      assertTrue(topHeight >= Pipe.MIN_HEIGHT && topHeight <= Pipe.MAX_HEIGHT,
          "Top pipe height should be within valid range");
      
      assertTrue(bottomHeight >= Pipe.MIN_HEIGHT && bottomHeight <= Pipe.MAX_HEIGHT,
          "Bottom pipe height should be within valid range");
      
      // Check that the gap is maintained
      double totalHeight = topHeight + bottomHeight + Pipe.GAP;
      assertEquals(600.0, totalHeight, 0.001,
          "Sum of top height, gap, and bottom height should equal window height");
    }
  }

  /**
   * Tests that the collision detector correctly identifies ground/ceiling collisions.
   */
  @Test
  public void testGroundCeilingCollisionDetection() {
    CollisionDetector detector = new CollisionDetector();
    
    // Create a bird near the ground
    Bird birdNearGround = new Bird();
    birdNearGround.setY(580); // Near ground level
    
    // Create a bird near the ceiling
    Bird birdNearCeiling = new Bird();
    birdNearCeiling.setY(-10); // Above ceiling
    
    // Test ground collision
    assertTrue(detector.detectGroundCeilingCollision(birdNearGround),
        "Bird near ground should trigger ground collision");
    
    // Test ceiling collision
    assertTrue(detector.detectGroundCeilingCollision(birdNearCeiling),
        "Bird near ceiling should trigger ceiling collision");
    
    // Create a bird in safe position
    Bird safeBird = new Bird();
    safeBird.setY(300); // Middle of screen
    
    // Should not collide
    assertFalse(detector.detectGroundCeilingCollision(safeBird),
        "Bird in middle should not collide with ground or ceiling");
  }
}