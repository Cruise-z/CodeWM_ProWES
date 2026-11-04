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
 * This test verifies the basic runtime wiring and one small core rule.
 */
public class MainTest {

  /**
   * Tests that the game can be instantiated and started without exceptions.
   * This validates the basic runtime wiring.
   */
  @Test
  public void testGameInitializationAndStart() {
    // Create a game instance - this should not throw any exceptions
    Game game = new Game();
    
    // Verify that all components are properly initialized
    assertNotNull(game.getBird(), "Bird should be initialized");
    assertNotNull(game.getPipes(), "Pipes list should be initialized");
    assertNotNull(game.getScoreBoard(), "ScoreBoard should be initialized");
    
    // Verify initial state
    assertEquals(0, game.getPipes().size(), "Initial pipes list should be empty");
    assertEquals(0, game.getScoreBoard().getScore(), "Initial score should be zero");
  }

  /**
   * Tests a simple core rule: bird movement physics.
   * This validates that the bird responds correctly to gravity.
   */
  @Test
  public void testBirdMovementPhysics() {
    // Create a bird at initial position
    Bird bird = new Bird();
    
    // Store initial position and velocity
    double initialY = bird.getY();
    double initialVelocity = bird.getVelocity();
    
    // Move the bird once
    bird.move();
    
    // After moving, velocity should increase due to gravity
    assertTrue(bird.getVelocity() > initialVelocity, 
        "Bird velocity should increase due to gravity");
    
    // Y position should change based on velocity
    assertTrue(bird.getY() > initialY, 
        "Bird Y position should increase after gravity");
  }

  /**
   * Tests that the collision detector can detect boundary collisions.
   * This validates one small core rule.
   */
  @Test
  public void testBoundaryCollisionDetection() {
    CollisionDetector detector = new CollisionDetector();
    
    // Create a bird that's hitting the ground
    Bird birdAtGround = new Bird();
    // Manually set bird to be at ground level
    birdAtGround = new Bird() {
      @Override
      public double getY() {
        return 370.0; // Close to ground level (400 - height = 370)
      }
      
      @Override
      public double getHeight() {
        return 30.0;
      }
    };
    
    // Create a bird that's hitting the ceiling
    Bird birdAtCeiling = new Bird() {
      @Override
      public double getY() {
        return -5.0; // Slightly above ceiling
      }
      
      @Override
      public double getHeight() {
        return 30.0;
      }
    };
    
    // Test collision with ground
    assertTrue(detector.detectBoundaryCollision(birdAtGround),
        "Bird at ground should detect collision");
    
    // Test collision with ceiling
    assertTrue(detector.detectBoundaryCollision(birdAtCeiling),
        "Bird at ceiling should detect collision");
  }
}